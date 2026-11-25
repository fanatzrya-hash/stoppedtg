package app.autocorrect.engine

import android.content.Context
import java.io.File
import java.security.MessageDigest

/**
 * Resolves the three local model files. This class never downloads anything.
 * The host app is responsible for provisioning model files before load().
 */
data class ModelFiles(
    val model: File,
    val tokenizer: File,
    val config: File
) {
    fun validate() {
        listOf(model, tokenizer, config).forEach {
            require(it.isFile && it.length() > 0L) { "Missing or empty AutoCorrect model file: ${it.name}" }
        }
        val actual = sha256(model)
        require(actual.equals(MODEL_SHA256, ignoreCase = true)) {
            "RUPunct ONNX checksum mismatch; refusing to load unverified model"
        }
    }

    private fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().buffered().use { input ->
            val buffer = ByteArray(64 * 1024)
            while (true) {
                val read = input.read(buffer)
                if (read < 0) break
                digest.update(buffer, 0, read)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    companion object {
        // Published checksum for ekhodzitsky/rupunct-small-onnx INT8 export.
        private const val MODEL_SHA256 = "b105da023474d98aa13ba18953ae67b04b17bd0595034bc06030c17536893933"

        fun inAppFiles(context: Context): ModelFiles {
            val dir = File(context.filesDir, "autocorrect")
            return ModelFiles(
                File(dir, "rupunct_small_int8.onnx"),
                File(dir, "tokenizer.json"),
                File(dir, "config.json")
            )
        }
    }
}
