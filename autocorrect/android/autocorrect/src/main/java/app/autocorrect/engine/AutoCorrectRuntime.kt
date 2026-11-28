package app.autocorrect.engine

import android.content.Context
import java.util.concurrent.atomic.AtomicLong

/**
 * Process-wide cached entry point for the ExteraGram host integration.
 * The host must invoke correct() on a worker thread.
 *
 * Diagnostics intentionally distinguish a successful model invocation from
 * a model merely being loaded. They are exposed to the plugin log.
 */
object AutoCorrectRuntime {
    @Volatile
    private var engine: AutoCorrectEngine? = null

    private val inferenceCalls = AtomicLong(0)
    private val changedResults = AtomicLong(0)
    private val failedCalls = AtomicLong(0)

    @Volatile private var lastDurationMs: Long = 0
    @Volatile private var lastInputLength: Int = 0
    @Volatile private var lastOutputLength: Int = 0
    @Volatile private var lastChanged: Boolean = false
    @Volatile private var lastError: String = "none"

    @JvmStatic
    fun warmUp(context: Context) {
        engine ?: synchronized(this) {
            engine ?: AutoCorrectEngine.load(context.applicationContext).also { engine = it }
        }
    }

    @JvmStatic
    fun isReady(): Boolean = engine != null

    @JvmStatic
    fun correct(context: Context, text: String): String {
        val current = engine ?: synchronized(this) {
            engine ?: AutoCorrectEngine.load(context.applicationContext).also { engine = it }
        }
        val started = System.nanoTime()
        lastInputLength = text.length
        try {
            val result = current.correct(text)
            inferenceCalls.incrementAndGet()
            if (result != text) changedResults.incrementAndGet()
            lastOutputLength = result.length
            lastChanged = result != text
            lastError = "none"
            return result
        } catch (error: Throwable) {
            failedCalls.incrementAndGet()
            lastError = error.javaClass.simpleName + ": " + (error.message ?: "no message")
            throw error
        } finally {
            lastDurationMs = (System.nanoTime() - started) / 1_000_000L
        }
    }

    /** Human-readable proof that correct() was invoked, not just that the model loaded. */
    @JvmStatic
    fun diagnostics(): String =
        "inference_calls=${inferenceCalls.get()}, changed_results=${changedResults.get()}, " +
            "failed_calls=${failedCalls.get()}, last_duration_ms=$lastDurationMs, " +
            "last_input_chars=$lastInputLength, last_output_chars=$lastOutputLength, " +
            "last_changed=$lastChanged, last_error=$lastError"

    @JvmStatic
    fun release() {
        synchronized(this) {
            engine?.close()
            engine = null
        }
    }
}
