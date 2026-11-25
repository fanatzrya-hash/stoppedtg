package app.autocorrect.engine

import org.json.JSONObject
import java.util.Locale

/**
 * Small WordPiece implementation for the model's BERT tokenizer.
 * The vocabulary and special-token IDs are read from the model's tokenizer.json.
 * Text offsets always point into the original user text, so rendering does not
 * depend on decoding token IDs back into text.
 */
internal class WordPieceTokenizer(tokenizerJson: String) {
    private val vocab: Map<String, Int>
    private val unkId: Int
    val clsId: Int
    val sepId: Int
    val padId: Int

    init {
        val root = JSONObject(tokenizerJson)
        val model = root.getJSONObject("model")
        val vocabJson = model.getJSONObject("vocab")
        val map = HashMap<String, Int>(vocabJson.length())
        val keys = vocabJson.keys()
        while (keys.hasNext()) {
            val token = keys.next()
            map[token] = vocabJson.getInt(token)
        }
        vocab = map
        val added = root.optJSONArray("added_tokens")
        val special = HashMap<String, Int>()
        if (added != null) {
            for (i in 0 until added.length()) {
                val item = added.optJSONObject(i) ?: continue
                special[item.optString("content")] = item.optInt("id", -1)
            }
        }
        clsId = special["[CLS]"]?.takeIf { it >= 0 } ?: vocab["[CLS]"] ?: error("Tokenizer has no [CLS]")
        sepId = special["[SEP]"]?.takeIf { it >= 0 } ?: vocab["[SEP]"] ?: error("Tokenizer has no [SEP]")
        padId = special["[PAD]"]?.takeIf { it >= 0 } ?: vocab["[PAD]"] ?: 0
        unkId = special["[UNK]"]?.takeIf { it >= 0 } ?: vocab["[UNK]"] ?: error("Tokenizer has no [UNK]")
    }

    data class Piece(val id: Int, val firstForWord: Boolean)
    data class EncodedWord(val pieces: List<Piece>)

    fun encodeWord(original: String): EncodedWord {
        val normalized = original.lowercase(Locale.ROOT)
        if (normalized.isEmpty()) return EncodedWord(listOf(Piece(unkId, true)))
        val pieces = ArrayList<Piece>()
        var start = 0
        while (start < normalized.length) {
            var end = normalized.length
            var found: Pair<Int, Int>? = null
            while (end > start) {
                val raw = normalized.substring(start, end)
                val candidate = if (start == 0) raw else "##$raw"
                val id = vocab[candidate]
                if (id != null) {
                    found = id to end
                    break
                }
                end--
            }
            if (found == null) return EncodedWord(listOf(Piece(unkId, true)))
            pieces.add(Piece(found.first, pieces.isEmpty()))
            start = found.second
        }
        return EncodedWord(pieces)
    }

    fun encodeWords(words: List<String>, maxWordPieces: Int = 510): List<EncodedWord> {
        val result = ArrayList<EncodedWord>(words.size)
        var count = 0
        for (word in words) {
            val encoded = encodeWord(word)
            if (count + encoded.pieces.size > maxWordPieces) break
            result.add(encoded)
            count += encoded.pieces.size
        }
        return result
    }
}
