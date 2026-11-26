package app.autocorrect.engine

internal data class WordSpan(val start: Int, val end: Int, val value: String)

/**
 * Rebuilds text from model predictions. Existing punctuation is replaced by
 * the model's context-aware decision, while spaces, quotes, brackets and emoji
 * remain in their original positions.
 */
internal object PunctuationRenderer {
    private const val EXISTING_MARKS = ".,!?;:—–-…"
    private val PROTECTED = Regex("""\x60\x60\x60[\s\S]*?\x60\x60\x60|\x60[^\x60\n]+\x60|https?://\S+|www\.\S+|@[\p{L}\p{N}_]+|#[\p{L}\p{N}_]+|\d+(?:[.,:/-]\d+)+""")

    fun render(text: String, spans: List<WordSpan>, predictions: List<String>): String {
        if (spans.isEmpty() || spans.size != predictions.size) return text

        val out = StringBuilder(text.length + 16)
        var cursor = 0

        spans.forEachIndexed { index, span ->
            out.append(text, cursor, span.start)
            val rendered = PunctuationDecoder.decodeLabel(predictions[index], span.value)
            out.append(rendered.word)

            val gapEnd = if (index + 1 < spans.size) spans[index + 1].start else text.length
            val gap = text.substring(span.end, gapEnd)
            val preservedGap = stripMarksOutsideProtected(gap)

            out.append(rendered.mark)
            if (rendered.mark == "-") {
                out.append(preservedGap.trimStart())
            } else {
                out.append(preservedGap)
            }
            cursor = gapEnd
        }

        out.append(text.substring(cursor))
        return normalizeSpaces(out.toString())
    }

    private fun stripMarksOutsideProtected(value: String): String {
        val out = StringBuilder(value.length)
        var cursor = 0
        PROTECTED.findAll(value).forEach { match ->
            out.append(stripMarks(value.substring(cursor, match.range.first)))
            out.append(match.value)
            cursor = match.range.last + 1
        }
        out.append(stripMarks(value.substring(cursor)))
        return out.toString()
    }

    private fun stripMarks(value: String): String =
        value.filterNot { it in EXISTING_MARKS }

    private fun normalizeSpaces(value: String): String {
        // Normalize only ordinary text. Protected fragments (URLs, code,
        // mentions, hashtags and numeric expressions) must remain byte-for-byte
        // unchanged, including punctuation inside URL query strings.
        val out = StringBuilder(value.length + 8)
        var cursor = 0
        PROTECTED.findAll(value).forEach { match ->
            out.append(normalizeOrdinarySpaces(value.substring(cursor, match.range.first)))
            out.append(match.value)
            cursor = match.range.last + 1
        }
        out.append(normalizeOrdinarySpaces(value.substring(cursor)))
        return out.toString()
    }

    private fun normalizeOrdinarySpaces(value: String): String {
        val compact = value.replace(Regex("[ \\t]{2,}"), " ")
        val noSpaceBefore = compact.replace(Regex(" +([,.;:!?])")) { it.groupValues[1] }
        val out = StringBuilder(noSpaceBefore.length + 8)
        for (index in noSpaceBefore.indices) {
            val ch = noSpaceBefore[index]
            out.append(ch)
            if (ch in ",.;:!?" && index + 1 < noSpaceBefore.length) {
                val next = noSpaceBefore[index + 1]
                if (!next.isWhitespace() && next !in ".,;:!?—–-»”’)}]" && next != '"' && next != '\\' && next != '\'') {
                    out.append(' ')
                }
            }
        }
        return out.toString()
    }
}
