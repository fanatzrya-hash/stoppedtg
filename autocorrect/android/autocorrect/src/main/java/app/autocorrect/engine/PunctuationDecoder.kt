package app.autocorrect.engine

import org.json.JSONObject

internal object PunctuationDecoder {
    data class Rendered(val word: String, val mark: String)

    fun decodeLabel(label: String, original: String): Rendered {
        val separator = label.indexOf('_')
        if (separator <= 0) return Rendered(original, "")
        val casing = label.substring(0, separator)
        val punctuation = label.substring(separator + 1)
        val cased = when (casing) {
            "LOWER" -> original
            "UPPER" -> original.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
            "UPPER_TOTAL" -> original.uppercase()
            else -> original
        }
        val mark = when (punctuation) {
            "O" -> ""
            "PERIOD" -> "."
            "COMMA" -> ","
            "QUESTION" -> "?"
            "TIRE" -> " —"
            "VOSKL" -> "!"
            "DVOETOCHIE" -> ":"
            "PERIODCOMMA" -> ";"
            "DEFIS" -> "-"
            "MNOGOTOCHIE" -> "..."
            "QUESTIONVOSKL" -> "?!"
            else -> ""
        }
        return Rendered(cased, mark)
    }

    fun readLabels(configJson: String): List<String> {
        val root = JSONObject(configJson)
        val map = root.getJSONObject("id2label")
        return (0 until map.length()).map { index -> map.getString(index.toString()) }
    }
}
