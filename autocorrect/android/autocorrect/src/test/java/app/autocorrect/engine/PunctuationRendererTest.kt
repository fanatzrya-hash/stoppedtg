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
    fun punctuationPassDoesNotRewriteUrlsOrInlineCode() {
        val urlText = "смотри https://example.com/a?b=1:2"
        val urlSpans = listOf(WordSpan(0, 6, "смотри"))
        val urlResult = PunctuationRenderer.render(urlText, urlSpans, listOf("LOWER_COMMA"))
        assertEquals("смотри, https://example.com/a?b=1:2", urlResult)

        val codeText = "смотри `a:b` дальше"
        val codeSpans = listOf(
            WordSpan(0, 6, "смотри"),
            WordSpan(13, 19, "дальше"),
        )
        val codeResult = PunctuationRenderer.render(
            codeText, codeSpans, listOf("LOWER_COMMA", "LOWER_PERIOD")
        )
        assertEquals("смотри, `a:b` дальше.", codeResult)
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
