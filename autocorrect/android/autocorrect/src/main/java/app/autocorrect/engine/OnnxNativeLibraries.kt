package app.autocorrect.engine

import android.content.Context
import android.os.Build
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import java.util.zip.ZipInputStream

/**
 * Loads the ONNX Runtime JNI libraries from the official Maven Central AAR.
 *
 * A normal Android APK packages AAR native libraries automatically. A DEX plugin
 * does not, so this extracts the two ABI-matched .so files into app-private storage
 * and loads them by absolute path before the ONNX Java classes are initialized.
 */
internal object OnnxNativeLibraries {
    @Volatile private var loaded = false

    @Synchronized
    fun load(context: Context) {
        if (loaded) return
        val abi = Build.SUPPORTED_ABIS.firstOrNull {
            it == "arm64-v8a" || it == "x86_64" || it == "armeabi-v7a" || it == "x86"
        } ?: throw IllegalStateException("Unsupported Android CPU architecture")

        val directory = File(context.filesDir, "autocorrect/onnxruntime/$abi")
        require(directory.exists() || directory.mkdirs()) { "Cannot create ONNX native directory" }
        val core = File(directory, "libonnxruntime.so")
        val jni = File(directory, "libonnxruntime4j_jni.so")

        if (!validElf(core) || !validElf(jni)) {
            val aar = File(directory, "onnxruntime-android-$VERSION.aar")
            downloadVerifiedAar(aar)
            extractLibrary(aar, "jni/$abi/libonnxruntime.so", core)
            extractLibrary(aar, "jni/$abi/libonnxruntime4j_jni.so", jni)
            aar.delete()
        }

        // The JNI wrapper links against libonnxruntime.so, so load the dependency first.
        System.load(core.absolutePath)
        System.load(jni.absolutePath)
        loaded = true
    }

    private fun downloadVerifiedAar(target: File) {
        val base = "https://repo.maven.apache.org/maven2/com/microsoft/onnxruntime/onnxruntime-android/$VERSION/onnxruntime-android-$VERSION.aar"
        val expected = URL("$base.sha256").openConnection().apply {
            connectTimeout = 15000
            readTimeout = 30000
        }.getInputStream().bufferedReader(Charsets.UTF_8).use { it.readText().trim().take(64).lowercase() }
        require(expected.matches(Regex("[0-9a-f]{64}"))) { "Invalid ONNX Runtime AAR checksum" }

        val temporary = File(target.parentFile, target.name + ".part")
        temporary.delete()
        val connection = (URL(base).openConnection() as HttpURLConnection).apply {
            connectTimeout = 15000
            readTimeout = 60000
            instanceFollowRedirects = true
        }
        try {
            connection.connect()
            require(connection.responseCode == HttpURLConnection.HTTP_OK) {
                "ONNX Runtime download failed: HTTP ${connection.responseCode}"
            }
            connection.inputStream.buffered().use { input ->
                temporary.outputStream().buffered().use { output ->
                    val buffer = ByteArray(64 * 1024)
                    var total = 0L
                    while (true) {
                        val count = input.read(buffer)
                        if (count < 0) break
                        total += count
                        require(total <= MAX_AAR_BYTES) { "ONNX Runtime archive exceeds size limit" }
                        output.write(buffer, 0, count)
                    }
                }
            }
            require(sha256(temporary) == expected) { "ONNX Runtime AAR checksum mismatch" }
            if (target.exists()) target.delete()
            require(temporary.renameTo(target)) { "Cannot finalize ONNX Runtime archive" }
        } catch (error: Exception) {
            temporary.delete()
            throw error
        } finally {
            connection.disconnect()
        }
    }

    private fun extractLibrary(aar: File, entryName: String, target: File) {
        val temporary = File(target.parentFile, target.name + ".part")
        temporary.delete()
        var found = false
        ZipInputStream(aar.inputStream().buffered()).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                if (entry.name == entryName && !entry.isDirectory) {
                    temporary.outputStream().buffered().use { output ->
                        val buffer = ByteArray(64 * 1024)
                        var total = 0L
                        while (true) {
                            val count = zip.read(buffer)
                            if (count < 0) break
                            total += count
                            require(total <= MAX_NATIVE_BYTES) { "ONNX native library exceeds size limit" }
                            output.write(buffer, 0, count)
                        }
                    }
                    found = true
                    break
                }
                zip.closeEntry()
            }
        }
        require(found && validElf(temporary)) { "Missing or invalid ONNX library: $entryName" }
        if (target.exists()) target.delete()
        require(temporary.renameTo(target)) { "Cannot finalize ONNX native library" }
    }

    private fun validElf(file: File): Boolean {
        if (!file.isFile || file.length() < 1024L || file.length() > MAX_NATIVE_BYTES) return false
        return file.inputStream().use { input ->
            input.read() == 0x7f && input.read() == 0x45 &&
                input.read() == 0x4c && input.read() == 0x46
        }
    }

    private fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().buffered().use { input ->
            val buffer = ByteArray(64 * 1024)
            while (true) {
                val count = input.read(buffer)
                if (count < 0) break
                digest.update(buffer, 0, count)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    private const val VERSION = "1.32.0"
    private const val MAX_AAR_BYTES = 80L * 1024L * 1024L
    private const val MAX_NATIVE_BYTES = 50L * 1024L * 1024L
}
