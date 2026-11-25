package app.autocorrect.engine

import android.content.Context
import java.io.File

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
    }

    companion object {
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
