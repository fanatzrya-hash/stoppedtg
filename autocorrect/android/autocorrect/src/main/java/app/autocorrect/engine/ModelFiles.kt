package app.autocorrect.engine

import android.content.Context
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

/**
 * Keeps the RUPunct model in app-private storage.
 *
 * The first call downloads the public MIT model over HTTPS; subsequent calls use
 * the verified local copy and work without a network connection. Call from a
 * worker thread: the ONNX file is about 29 MB.
 */
data class ModelFiles(
    val model: File,
    val tokenizer: File,
    val config: File
) {
    fun validate() {
        require(model.isFile && model.length() in 1..MAX_MODEL_BYTES) {
            "Missing or invalid AutoCorrect ONNX model"
        }
        require(sha256(model) == MODEL_SHA256) {
            "RUPunct ONNX checksum mismatch; refusing to load unverified model"
        }
        validateTokenizer(tokenizer)
        validateConfig(config)
    }

    /**
     * Downloads missing/corrupt files to temporary files and atomically renames
     * them only after validation. A failed download never replaces a good copy.
     */
    fun ensureAvailable() {
        model.parentFile?.let { require(it.exists() || it.mkdirs()) { "Cannot create model directory" } }
        downloadIfNeeded(model, MODEL_URL, MAX_MODEL_BYTES) { file ->
            require(sha256(file) == MODEL_SHA256) { "Downloaded RUPunct model checksum mismatch" }
        }
        downloadIfNeeded(tokenizer, TOKENIZER_URL, MAX_TOKENIZER_BYTES) { file ->
            validateTokenizer(file)
        }
        downloadIfNeeded(config, CONFIG_URL, MAX_CONFIG_BYTES) { file ->
            validateConfig(file)
        }
        validate()
    }

    private fun downloadIfNeeded(target: File, source: String, maxBytes: Long, check: (File) -> Unit) {
        if (target.isFile && target.length() > 0L) {
            try {
                check(target)
                return
            } catch (_: Exception) {
                // Remove only the invalid local copy; the verified .part is never used.
                target.delete()
            }
        }

        val temporary = File(target.parentFile, target.name + ".part")
        temporary.delete()
        val connection = (URL(source).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = CONNECT_TIMEOUT_MS
            readTimeout = READ_TIMEOUT_MS
            instanceFollowRedirects = true
            setRequestProperty("User-Agent", "AutoCorrect-Android/1.0")
        }
        try {
            connection.connect()
            require(connection.responseCode == HttpURLConnection.HTTP_OK) {
                "Model download failed: HTTP ${connection.responseCode}"
            }
            val declared = connection.contentLength.toLong()
            require(declared <= maxBytes) { "Model file exceeds size limit" }
            connection.inputStream.buffered().use { input ->
                temporary.outputStream().buffered().use { output ->
                    val buffer = ByteArray(64 * 1024)
                    var total = 0L
                    while (true) {
                        val count = input.read(buffer)
                        if (count < 0) break
                        total += count
                        require(total <= maxBytes) { "Model file exceeds size limit" }
                        output.write(buffer, 0, count)
                    }
                    output.flush()
                }
            }
            require(temporary.isFile && temporary.length() > 0L) { "Downloaded model file is empty" }
            check(temporary)
            if (target.exists()) target.delete()
            require(temporary.renameTo(target)) { "Could not finalize downloaded model file" }
        } catch (error: Exception) {
            temporary.delete()
            throw error
        } finally {
            connection.disconnect()
        }
    }

    companion object {
        private const val MODEL_SHA256 = "b105da023474d98aa13ba18953ae67b04b17bd0595034bc06030c17536893933"
        private const val BASE_URL = "https://huggingface.co/ekhodzitsky/rupunct-small-onnx/resolve/main/"
        private const val MODEL_URL = BASE_URL + "rupunct_small_int8.onnx"
        private const val TOKENIZER_URL = BASE_URL + "tokenizer.json"
        private const val CONFIG_URL = BASE_URL + "config.json"
        private const val MAX_MODEL_BYTES = 40L * 1024L * 1024L
        private const val MAX_TOKENIZER_BYTES = 12L * 1024L * 1024L
        private const val MAX_CONFIG_BYTES = 1024L * 1024L
        private const val CONNECT_TIMEOUT_MS = 15_000
        private const val READ_TIMEOUT_MS = 45_000

        fun inAppFiles(context: Context): ModelFiles {
            val dir = File(context.filesDir, "autocorrect")
            return ModelFiles(
                File(dir, "rupunct_small_int8.onnx"),
                File(dir, "tokenizer.json"),
                File(dir, "config.json")
            )
        }

        private fun requireJson(file: File, label: String, maxBytes: Long) {
            require(file.isFile && file.length() in 1..maxBytes) { "Missing or invalid $label file" }
            require(JSONObject(file.readText(Charsets.UTF_8)).length() > 0) { "Empty $label JSON" }
        }

        private fun validateTokenizer(file: File) {
            requireJson(file, "tokenizer", MAX_TOKENIZER_BYTES)
            val root = JSONObject(file.readText(Charsets.UTF_8))
            val model = root.optJSONObject("model")
                ?: throw IllegalArgumentException("Tokenizer JSON has no model section")
            require(model.optJSONObject("vocab") != null) {
                "Tokenizer JSON has no WordPiece vocabulary"
            }
        }

        private fun validateConfig(file: File) {
            requireJson(file, "config", MAX_CONFIG_BYTES)
            val labels = JSONObject(file.readText(Charsets.UTF_8)).optJSONObject("id2label")
                ?: throw IllegalArgumentException("RUPunct config has no id2label map")
            require(labels.length() == 33) {
                "RUPunct config must contain 33 labels, found " + labels.length()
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
    }
}
