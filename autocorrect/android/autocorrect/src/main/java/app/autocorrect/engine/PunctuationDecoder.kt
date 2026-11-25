package app.autocorrect.engine

import org.json.JSONObject

internal object PunctuationDecoder {
    data class Rendered(val word: String, val mark: String)

    fun decodeLabel(label: String, original: String): Rendered {
        val (casing, punctuation) = when {
            label.startsWith("UPPER_TOTAL_") -> "UPPER_TOTAL" to label.removePrefix("UPPER_TOTAL_")
            label.startsWith("UPPER_") -> "UPPER" to label.removePrefix("UPPER_")
            label.startsWith("LOWER_") -> "LOWER" to label.removePrefix("LOWER_")
            else -> return Rendered(original, "")
        }
        val cased = when (casing) {
            "LOWER" -> original
            "UPPER" -> original.replaceFirstChar {
                if (it.isLowerCase()) it.titlecase() else it.toString()
            }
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
