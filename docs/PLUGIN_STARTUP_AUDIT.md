# Abysside plugin startup — source audit

Date: 2026-11-10
Pinned upstream: `exteraless/exteraless` commit `c83765c4151d50ba514325ddf0a3262769729dc6`.

## Verified startup path

1. `PluginsController.init(Context)` is called from `ApplicationLoader.onCreate`.
2. It initializes preferences/watchdog, optionally warms native Xposed hooks, then calls `PythonPluginsEngine.ensureStarted(appContext, callback)`.
3. The callback calls `PluginGrantStore.warmUp()`, `rescanAndLoadEnabled()`, then dispatches `EVENT_APP_START`.
4. `PythonPluginsEngine` owns a single-thread executor named `plugins-engine`; Python interpreter startup and all module/loader calls are serialized on this thread.
5. `rescanAndLoadEnabled()` rescans plugin files, orders enabled plugins and iterates them one-by-one. `loadPluginInternal()` synchronously calls `PythonPluginsEngine.loadPlugin()`, which invokes Python `plugin_loader.load_plugin(path, id)`.
6. Each plugin's import/instance/on-plugin-load work therefore happens sequentially. The UI can already be visible while this background queue is still applying plugin behavior.

## Current Abysside patch

`custom/apply_aurelia_patches.py` replaces the upstream loader loop with:
- a dependency-aware order;
- higher priority for plugins declaring `ui` or `native` permissions and names/descriptions suggesting theme/appearance/navigation/bottom/tabs/glass/style/animation/UI;
- per-plugin elapsed-time logs and scan/load/total summaries.

This is a real prioritization/diagnostic improvement, but **not parallel loading** and not a demonstrated reduction of total plugin load time. Current run history and logs should be consulted before claiming a performance fix.

## Why not load all plugins concurrently

The Python interpreter, plugin loader and hook registry are serialized through a single engine executor. Calling plugin import/load concurrently could corrupt interpreter state, race hook registration, or violate plugin dependency order. Do not replace the single-thread executor with a thread pool without a dedicated thread-safety audit.

## Likely explanation for the reported ~5-second visual delay

The user reported that the standard UI appears first and plugin modifications apply over roughly five seconds. The source path confirms that plugin initialization continues asynchronously after app startup and applies plugin effects sequentially. This is consistent with the symptom, but the exact slow plugins and timings are not yet known because no device startup log from the user's installation has been collected.

## Next safe optimization steps

1. Collect the new `PluginsController: startup plugin <id> loaded in ... ms` and summary logs on a cold launch with the user's normal plugin set.
2. Identify the slowest plugins and separate UI-critical plugins from behavior/background plugins using actual metadata/behavior, not just name heuristics.
3. Keep dependency-first ordering. Load only UI-critical plugins in the first stage, then schedule non-UI plugins after the first stable frame if their contracts allow it. Do not disable or silently skip any plugin.
4. Make sure late-loaded UI plugins request a safe UI refresh/rebuild and do not mutate views off the main thread.
5. Consider a cached UI configuration only for settings the plugin API explicitly exposes; do not attempt to serialize arbitrary plugin state.
6. Re-measure cold start, first styled frame and full plugin-ready time. Report all three separately.

## Status

- Source architecture audited: yes.
- Sequential startup and single-thread Python executor confirmed: yes.
- Dependency-aware UI/native-first ordering and timing logs in Abysside patch: yes.
- Device timing data: not yet available.
- Proven five-second reduction: no.
