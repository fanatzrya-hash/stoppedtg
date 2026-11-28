package app.autocorrect.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class GecModelFilesTest {
    @Test
    fun modelArtifactIsPinnedAndHasExpectedIntegrityMetadata() {
        assertTrue(GecModelFiles.MODEL_URL.contains("f84cd432b7bf9e9ead5496416cb1eeac8273b314"))
        assertEquals(563_035_616L, GecModelFiles.MODEL_BYTES)
        assertEquals(64, GecModelFiles.MODEL_SHA256.length)
        assertTrue(GecModelFiles.MODEL_SHA256.matches(Regex("[0-9a-f]{64}")))
    }

    @Test
    fun incompleteModelFileIsNeverAccepted() {
        val file = File.createTempFile("autocorrect-gec", ".part")
        try {
            file.writeText("not a GGUF model")
            assertFalse(GecModelFiles.isValid(file))
        } finally {
            file.delete()
        }
    }

    @Test
    fun usesTheModelCardRequiredRussianSystemPromptAndContextLimit() {
        assertTrue(GecModelFiles.SYSTEM_PROMPT.startsWith("Отформатируй текст голосового ввода"))
        assertTrue(GecModelFiles.SYSTEM_PROMPT.contains("Сохрани язык, слова и смысл"))
        assertEquals(2048, GecModelFiles.CONTEXT_TOKENS)
    }
}
