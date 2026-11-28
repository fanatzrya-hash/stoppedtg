package app.autocorrect.engine

import android.content.Context
import com.tensai.llamakt.ChatMessage
import com.tensai.llamakt.LlamaEngine
import com.tensai.llamakt.SamplingParams
import com.tensai.llamakt.TokenCallback
import java.util.concurrent.atomic.AtomicLong

/**
 * Local generative Russian grammar-error-correction runtime.
 *
 * The GGUF is executed by llama.kt/llama.cpp, not by ONNX Runtime. Native
 * libraries must be extracted and loaded by the host plugin before warmUp().
 */
object GecRuntime {
    @Volatile private var engine: LlamaEngine? = null
    private val inferenceCalls = AtomicLong(0)
    private val changedResults = AtomicLong(0)
    private val failedCalls = AtomicLong(0)

    @Volatile private var lastDurationMs: Long = 0
    @Volatile private var lastInputTokens: Int = 0
    @Volatile private var lastOutputTokens: Int = 0
    @Volatile private var lastError: String = "none"

    @JvmStatic
    fun warmUp(context: Context) {
        if (engine != null) return
        synchronized(this) {
            if (engine != null) return
            val model = GecModelFiles.ensureAvailable(context.applicationContext)
            val candidate = LlamaEngine()
            try {
                candidate.load(
                    path = model.absolutePath,
                    nGpuLayers = 0,
                    nCtx = GecModelFiles.CONTEXT_TOKENS,
                    nThreads = 2,
                )
                val metadata = LlamaEngine.readMetadata(model.absolutePath)
                    ?: throw IllegalStateException("Cannot read GEC GGUF metadata")
                require(metadata.architecture == "qwen35") {
                    "Unexpected GEC model architecture: ${metadata.architecture}"
                }
                engine = candidate
                lastError = "none"
            } catch (error: Throwable) {
                try { candidate.free() } catch (_: Throwable) { }
                lastError = error.javaClass.simpleName + ": " + (error.message ?: "no message")
                throw error
            }
        }
    }

    @JvmStatic
    fun isReady(): Boolean = engine != null

    /**
     * One independent correction request, matching the model's single-turn
     * training setup. Thinking is disabled and greedy decoding is used.
     */
    @JvmStatic
    fun correct(context: Context, text: String): String {
        require(text.isNotBlank()) { "Input text is blank" }
        val current = engine ?: throw IllegalStateException("Local GEC model is not loaded")
        val started = System.nanoTime()
        try {
            val messages = listOf(
                ChatMessage("system", GecModelFiles.SYSTEM_PROMPT),
                ChatMessage("user", text),
            )
            val prompt = current.formatChat(messages, enableThinking = false)
            val inputTokens = current.tokenize(prompt).size
            lastInputTokens = inputTokens
            require(inputTokens <= MAX_INPUT_TOKENS) {
                "Message is too long for the 2048-token GEC context ($inputTokens prompt tokens)"
            }

            val output = StringBuilder()
            val generated = current.completion(
                prompt = prompt,
                params = SamplingParams(
                    nPredict = MAX_OUTPUT_TOKENS,
                    temperature = 0.0f,
                    topK = 0,
                    topP = 1.0f,
                    minP = 0.0f,
                ),
                callback = TokenCallback { token -> output.append(token) },
            )
            require(generated >= 0) { "llama.cpp inference failed (code $generated)" }
            val corrected = output.toString().trim()
            require(corrected.isNotEmpty()) { "GEC model returned an empty correction" }

            inferenceCalls.incrementAndGet()
            if (corrected != text.trim()) changedResults.incrementAndGet()
            lastOutputTokens = generated
            lastError = "none"
            return corrected
        } catch (error: Throwable) {
            failedCalls.incrementAndGet()
            lastError = error.javaClass.simpleName + ": " + (error.message ?: "no message")
            throw error
        } finally {
            lastDurationMs = (System.nanoTime() - started) / 1_000_000L
        }
    }

    @JvmStatic
    fun diagnostics(): String =
        "gec_inference_calls=${inferenceCalls.get()}, changed_results=${changedResults.get()}, " +
        "failed_calls=${failedCalls.get()}, last_duration_ms=$lastDurationMs, " +
        "last_input_tokens=$lastInputTokens, last_output_tokens=$lastOutputTokens, last_error=$lastError"

    @JvmStatic
    fun release() {
        synchronized(this) {
            engine?.free()
            engine = null
        }
    }

    private const val MAX_INPUT_TOKENS = 1536
    private const val MAX_OUTPUT_TOKENS = 384
}
