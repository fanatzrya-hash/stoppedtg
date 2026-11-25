package app.autocorrect.engine

import org.junit.Assert.assertEquals
import org.junit.Test

class PunctuationDecoderTest {
    @Test fun decodesAllPunctuationFamilies() {
        assertEquals(".", PunctuationDecoder.decodeLabel("LOWER_PERIOD", "слово").mark)
        assertEquals(",", PunctuationDecoder.decodeLabel("LOWER_COMMA", "слово").mark)
        assertEquals("?", PunctuationDecoder.decodeLabel("LOWER_QUESTION", "слово").mark)
        assertEquals("!", PunctuationDecoder.decodeLabel("LOWER_VOSKL", "слово").mark)
        assertEquals(" —", PunctuationDecoder.decodeLabel("UPPER_TIRE", "слово").mark)
        assertEquals("...", PunctuationDecoder.decodeLabel("LOWER_MNOGOTOCHIE", "слово").mark)
    }

    @Test fun restoresCaseWithoutRewritingTheWholeWord() {
        assertEquals("Привет", PunctuationDecoder.decodeLabel("UPPER_O", "привет").word)
        assertEquals("LOL", PunctuationDecoder.decodeLabel("UPPER_TOTAL_O", "lol").word)
        assertEquals("бля", PunctuationDecoder.decodeLabel("LOWER_O", "бля").word)
    }

    @Test fun unknownLabelsAreNonDestructive() {
        assertEquals("слово", PunctuationDecoder.decodeLabel("UNKNOWN", "слово").word)
        assertEquals("", PunctuationDecoder.decodeLabel("UNKNOWN", "слово").mark)
    }
}
