package app.autocorrect.engine

internal data class WordSpan(val start: Int, val end: Int, val value: String)

/**
 * Rebuilds text from model predictions. Existing punctuation is replaced by
 * the model's context-aware decision, while spaces, quotes, brackets and emoji
 * remain in their original positions.
 */
internal object PunctuationRenderer {
    private const val EXISTING_MARKS = ".,!?;:—–-…"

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
            val preservedGap = gap.filterNot { it in EXISTING_MARKS }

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

    private fun normalizeSpaces(value: String): String {
        val compact = value.replace(Regex("[ \\t]{2,}"), " ")
        val noSpaceBefore = compact.replace(Regex(" +([,.;:!?])")) { it.groupValues[1] }
        val out = StringBuilder(noSpaceBefore.length + 8)
        for (index in noSpaceBefore.indices) {
            val ch = noSpaceBefore[index]
            out.append(ch)
            if (ch in ",.;:!?" && index + 1 < noSpaceBefore.length) {
                val next = noSpaceBefore[index + 1]
                if (!next.isWhitespace() && next !in ".,;:!?—–-\\\"'»”’)}]") {
                    out.append(' ')
                }
            }
        }
        return out.toString()
    }
}
