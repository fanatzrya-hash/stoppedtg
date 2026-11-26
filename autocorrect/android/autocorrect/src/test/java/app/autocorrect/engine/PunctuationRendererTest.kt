package app.autocorrect.engine

import org.junit.Assert.assertEquals
import org.junit.Test

class PunctuationRendererTest {
    @Test
    fun modelCanInsertCommasBetweenWords() {
        val text = "слово другое"
        val spans = listOf(
            WordSpan(0, 5, "слово"),
            WordSpan(6, 12, "другое"),
        )
        assertEquals(
            "слово, другое.",
            PunctuationRenderer.render(text, spans, listOf("LOWER_COMMA", "LOWER_PERIOD")),
        )
    }

    @Test
    fun modelReplacesAnIncorrectExistingComma() {
        val text = "слово, другое."
        val spans = listOf(
            WordSpan(0, 5, "слово"),
            WordSpan(7, 13, "другое"),
        )
        assertEquals(
            "слово другое.",
            PunctuationRenderer.render(text, spans, listOf("LOWER_O", "LOWER_PERIOD")),
        )
    }

    @Test
    fun modelKeepsQuotesAndPlacesPunctuationBeforeClosingQuote() {
        val text = "«слово другое»"
        val spans = listOf(
            WordSpan(1, 6, "слово"),
            WordSpan(7, 13, "другое"),
        )
        assertEquals(
            "«слово, другое.»",
            PunctuationRenderer.render(text, spans, listOf("LOWER_COMMA", "LOWER_PERIOD")),
        )
    }
}
