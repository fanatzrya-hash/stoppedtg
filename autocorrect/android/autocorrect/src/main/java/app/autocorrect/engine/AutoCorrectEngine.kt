package app.autocorrect.engine

import ai.onnxruntime.OnnxTensor
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import android.content.Context
import org.json.JSONObject
import java.io.File
import java.nio.LongBuffer
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Local-only RUPunct inference. No network APIs are used by this class.
 *
 * Public contract:
 *   val engine = AutoCorrectEngine.load(context)
 *   val corrected = engine.correct(draft)
 *
 * Call correct() from a worker thread, never from Telegram's UI thread.
 */
class AutoCorrectEngine private constructor(
    private val environment: OrtEnvironment,
    private val session: OrtSession,
    private val tokenizer: WordPieceTokenizer,
    private val labels: List<String>
) : AutoCloseable {

    private val closed = AtomicBoolean(false)

    data class WordSpan(val start: Int, val end: Int, val value: String)

    fun correct(text: String): String {
        check(!closed.get()) { "AutoCorrect engine is closed" }
        if (text.isBlank()) return text
        val spans = findWords(text)
        if (spans.isEmpty()) return text

        val predictions = inferInWindows(spans.map { it.value })
        if (predictions.size != spans.size) return text

        val out = StringBuilder(text.length + 16)
        var cursor = 0
        spans.forEachIndexed { index, span ->
            out.append(text, cursor, span.start)
            val rendered = PunctuationDecoder.decodeLabel(predictions[index], span.value)
            out.append(rendered.word)

            val gapEnd = if (index + 1 < spans.size) spans[index + 1].start else text.length
            val gap = text.substring(span.end, gapEnd)

            // Let the model replace existing punctuation instead of only adding
            // marks to punctuation-free drafts. Keep quotes, brackets, spaces,
            // emoji and other non-punctuation content from the original gap.
            val preservedGap = gap.filterNot { it in ".,!?;:—–-…" }
            out.append(rendered.mark)
            if (rendered.mark == "-") {
                out.append(preservedGap.trimStart())
            } else {
                out.append(preservedGap)
            }
            cursor = span.end
        }
        out.append(text.substring(cursor))
        return normalizeSpaces(out.toString())
    }

    private fun inferInWindows(words: List<String>): List<String> {
        // Reserve [CLS]/[SEP]. Overlap windows to retain context on long drafts.
        val maxPieces = 510
        val overlapWords = 48
        val result = arrayOfNulls<String>(words.size)
        var start = 0
        while (start < words.size) {
            val encoded = ArrayList<WordPieceTokenizer.EncodedWord>()
            var pieces = 0
            var end = start
            while (end < words.size) {
                val item = tokenizer.encodeWord(words[end])
                if (pieces + item.pieces.size > maxPieces) break
                encoded.add(item)
                pieces += item.pieces.size
                end++
            }
            if (end == start) return words.map { "" }
            val labelsForWindow = inferWindow(encoded)
            val leftTrim = if (start == 0) 0 else overlapWords / 2
            val rightTrim = if (end == words.size) 0 else overlapWords / 2
            for (local in encoded.indices) {
                val global = start + local
                if (local >= leftTrim && local < encoded.size - rightTrim) {
                    result[global] = labelsForWindow.getOrNull(local)
                }
            }
            if (end == words.size) break
            val next = (end - overlapWords).coerceAtLeast(start + 1)
            start = next
        }
        return result.map { it ?: "" }
    }

    private fun inferWindow(words: List<WordPieceTokenizer.EncodedWord>): List<String> {
        val ids = ArrayList<Long>()
        val firstPositions = ArrayList<Int>()
        ids.add(tokenizer.clsId.toLong())
        words.forEach { word ->
            word.pieces.forEach { piece ->
                if (piece.firstForWord) firstPositions.add(ids.size)
                ids.add(piece.id.toLong())
            }
        }
        ids.add(tokenizer.sepId.toLong())
        val length = ids.size
        val mask = LongArray(length) { 1L }
        val types = LongArray(length)
        val inputIds = LongArray(length) { ids[it] }

        OnnxTensor.createTensor(environment, LongBuffer.wrap(inputIds), longArrayOf(1, length.toLong())).use { input ->
            OnnxTensor.createTensor(environment, LongBuffer.wrap(mask), longArrayOf(1, length.toLong())).use { attention ->
                OnnxTensor.createTensor(environment, LongBuffer.wrap(types), longArrayOf(1, length.toLong())).use { tokenTypes ->
                    session.run(
                        mapOf(
                            "input_ids" to input,
                            "attention_mask" to attention,
                            "token_type_ids" to tokenTypes
                        )
                    ).use { output ->
                        @Suppress("UNCHECKED_CAST")
                        val logits = output[0].value as Array<Array<FloatArray>>
                        val sequence = logits[0]
                        return firstPositions.map { position ->
                            val row = sequence[position]
                            val best = row.indices.maxByOrNull { row[it] } ?: 0
                            labels.getOrElse(best) { "LOWER_O" }
                        }
                    }
                }
            }
        }
    }

    override fun close() {
        if (closed.compareAndSet(false, true)) {
            session.close()
            // OrtEnvironment is process-wide; do not close the shared singleton.
        }
    }

    companion object {
        @JvmStatic
        fun load(context: Context): AutoCorrectEngine {
            val files = ModelFiles.inAppFiles(context)
            files.ensureAvailable()
            OnnxNativeLibraries.load(context)
            val tokenizerJson = files.tokenizer.readText(Charsets.UTF_8)
            val configJson = files.config.readText(Charsets.UTF_8)
            val tokenizer = WordPieceTokenizer(tokenizerJson)
            val labels = PunctuationDecoder.readLabels(configJson)
            require(labels.size == 33) { "Expected 33 labels, found ${labels.size}" }

            val env = OrtEnvironment.getEnvironment()
            val options = OrtSession.SessionOptions().apply {
                setIntraOpNumThreads(2)
                setInterOpNumThreads(1)
                setOptimizationLevel(OrtSession.SessionOptions.OptLevel.ALL_OPT)
            }
            val session = env.createSession(files.model.absolutePath, options)
            options.close()
            return AutoCorrectEngine(env, session, tokenizer, labels)
        }

        private fun findWords(text: String): List<WordSpan> {
            // Keep links, mentions, hashtags and non-word symbols intact in the source text.
            val regex = Regex("""https?://\S+|www\.\S+|@[\p{L}\p{N}_]+|#[\p{L}\p{N}_]+|[\p{L}\p{M}\p{N}]+""")
            return regex.findAll(text)
                .filterNot {
                    val token = it.value
                    token.startsWith("http://", true) ||
                        token.startsWith("https://", true) ||
                        token.startsWith("www.", true) ||
                        token.startsWith("@") ||
                        token.startsWith("#")
                }
                .map { WordSpan(it.range.first, it.range.last + 1, it.value) }
                .toList()
        }

        private fun normalizeSpaces(value: String): String {
            return value
                .replace(Regex("[ \\t]{2,}"), " ")
                .replace(Regex(" +([,.;:!?])")) { it.groupValues[1] }
                .replace(Regex("([,.;:!?])([^ \\n])")) {
                    it.groupValues[1] + " " + it.groupValues[2]
                }
        }
    }
}
