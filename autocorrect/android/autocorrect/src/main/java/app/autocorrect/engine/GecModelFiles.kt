package app.autocorrect.engine

import android.content.Context
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

/**
 * Download and verify the actual Russian GEC model.
 *
 * This is deliberately separate from ModelFiles: RUPunct is an ONNX
 * punctuation classifier, while this model is a generative GGUF model and
 * must be executed by a llama.cpp-compatible native backend.
 */
internal object GecModelFiles {
    const val MODEL_BYTES = 563_035_616L
    const val MODEL_SHA256 = "893f573db88f587e823b66847e06049cdb3029eff6177d92f6577179f7178871"
    const val MODEL_URL =
        "https://huggingface.co/loqira/Qwen3.5-0.8B-GEC-KAZ-RUS-ENG/resolve/f84cd432b7bf9e9ead5496416cb1eeac8273b314/Qwen3.5-0.8B-GEC-KAZ-RUS-ENG.Q4_0.gguf"

    const val SYSTEM_PROMPT =
        "Отформатируй текст голосового ввода: расставь пунктуацию и заглавные буквы, " +
        "разбей на абзацы, исправь опечатки и орфографические ошибки. " +
        "Сохрани язык, слова и смысл, ничего не добавляй от себя. " +
        "Фрагменты-маркеры вида [[W0]], [[W1]] и далее неприкосновенны: " +
        "не исправляй, не удаляй, не переставляй их и верни каждый ровно один раз."

    const val CONTEXT_TOKENS = 2048

    fun inAppFile(context: Context): File {
        val directory = File(context.filesDir, "autocorrect/gec")
        require(directory.exists() || directory.mkdirs()) {
            "Cannot create local GEC model directory"
        }
        return File(directory, "qwen35-08b-gec-q4_0.gguf")
    }

    fun isValid(file: File): Boolean =
        file.isFile && file.length() == MODEL_BYTES && sha256(file) == MODEL_SHA256

    /**
     * Resumable, bounded download. A partial file is never treated as a model;
     * it is promoted atomically only after exact size and SHA-256 verification.
     */
    fun ensureAvailable(context: Context): File {
        val target = inAppFile(context)
        if (isValid(target)) return target
        if (target.exists()) target.delete()

        val partial = File(target.parentFile, target.name + ".part")
        if (partial.length() >= MODEL_BYTES) partial.delete()
        var offset = partial.length()

        val connection = (URL(MODEL_URL).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = CONNECT_TIMEOUT_MS
            readTimeout = READ_TIMEOUT_MS
            instanceFollowRedirects = true
            setRequestProperty("User-Agent", "AutoCorrect-Android/7.0")
            if (offset > 0L) setRequestProperty("Range", "bytes=$offset-")
        }

        try {
            connection.connect()
            val status = connection.responseCode
            if (offset > 0L && status == HttpURLConnection.HTTP_OK) {
                // Server ignored Range: restart safely instead of appending a full file.
                partial.delete()
                offset = 0L
            } else if (offset > 0L && status != HttpURLConnection.HTTP_PARTIAL) {
                throw IllegalStateException("GEC model resume failed: HTTP $status")
            } else if (offset == 0L && status != HttpURLConnection.HTTP_OK) {
                throw IllegalStateException("GEC model download failed: HTTP $status")
            }

            if (status == HttpURLConnection.HTTP_PARTIAL) {
                val range = connection.getHeaderField("Content-Range") ?: ""
                require(range.startsWith("bytes $offset-")) {
                    "Unexpected GEC model Content-Range: $range"
                }
            }

            val append = status == HttpURLConnection.HTTP_PARTIAL && offset > 0L
            connection.inputStream.buffered().use { input ->
                FileOutputStream(partial, append).buffered().use { output ->
                    val buffer = ByteArray(256 * 1024)
                    var total = offset
                    while (true) {
                        val count = input.read(buffer)
                        if (count < 0) break
                        total += count
                        require(total <= MODEL_BYTES) {
                            "GEC model download exceeded expected size"
                        }
                        output.write(buffer, 0, count)
                    }
                    output.flush()
                }
            }

            require(partial.length() == MODEL_BYTES) {
                "Incomplete GEC model: expected $MODEL_BYTES bytes, got ${partial.length()}"
            }
            require(sha256(partial) == MODEL_SHA256) {
                "GEC model SHA-256 mismatch; refusing to load unverified weights"
            }
            if (target.exists()) target.delete()
            require(partial.renameTo(target)) { "Cannot finalize GEC model file" }
            return target
        } catch (error: Exception) {
            // Keep a valid partial file so the next attempt can resume.
            throw error
        } finally {
            connection.disconnect()
        }
    }

    private fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().buffered().use { input ->
            val buffer = ByteArray(256 * 1024)
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                digest.update(buffer, 0, count)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    private const val CONNECT_TIMEOUT_MS = 20_000
    private const val READ_TIMEOUT_MS = 120_000
}
