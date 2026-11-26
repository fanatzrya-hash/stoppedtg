package app.autocorrect.engine

import android.content.Context

/**
 * Process-wide cached entry point for a host integration.
 * The host must invoke correct() on a worker thread.
 */
object AutoCorrectRuntime {
    @Volatile
    private var engine: AutoCorrectEngine? = null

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
        return current.correct(text)
    }

    @JvmStatic
    fun release() {
        synchronized(this) {
            engine?.close()
            engine = null
        }
    }
}
