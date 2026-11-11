# Light Dialog Cards — source audit for Abysside

Date: 2026-11-11

## Original source record
- Library file: `LightDialogCards_v1_5_1.plugin`
- Library file ID: `file_00000000366c8243a6ce8b61ea7661fd`
- Plugin ID: `LightDialogCards`
- Version: 1.5.1
- Size: 94,791 bytes; 2,620 lines.
- SHA-256 of original source: `0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5`.
- Python AST parse: SUCCESS (source parses as Python).
- Repository archive: `assets/references/LightDialogCards_v1_5_1.plugin.bz2`; lossless bzip2 copy, 16,104 bytes; Git blob SHA `1d93cb6baa43c6598c4e8fdcc384db62fc3812d1` (matches local git hash-object); bzip2 integrity test: OK. Restore with `bzip2 -dc LightDialogCards_v1_5_1.plugin.bz2 > LightDialogCards_v1_5_1.plugin`.
- Archive commit: `82f993fb281e1a6c43231fd0da6ec8557288c35b`.
- Compressed source is not an app runtime dependency. The original uncompressed source remains in the user's Library as well.

## Correct role — distinct from navigation
This is a dialog-list/card appearance plugin. It is not the bottom navigation panel and must not be confused with CompactNavPlus. CompactNavPlus remains the only supplied reference for the bottom navigation.

## Visual and functional behavior
- Replaces the standard dialog-row background with a rounded card-like background while preserving the row's existing content.
- Uses a small avatar-derived bitmap snapshot (90×90) as a background source, stack-blurs it, and applies theme-dependent tint/lighten/darken.
- Uses pearl-white/silver or rainbow animated border shaders, optional glow and pulse, soft fade-in and configurable stroke.
- Adds a special treatment for Saved Messages, Archive and Replies rows.
- Can replace the online dot with a full-card online highlight; muted dialogs can be dimmed and optionally receive their own border.
- Scales the avatar image receiver to 75% and restores original image coordinates during teardown.
- Settings include enable, presets, online border, animation on/off, pearl/rainbow palette, gradient, pulse, glow, blur radius, light/dark tint amount, stroke width/alpha, muted dim amount and muted stroke.

## Hook map
- `DialogsActivity.onResume`: refreshes dialog-cell state.
- `Theme.createDialogsResources`, `Theme.refreshThemeColors`, `Theme.applyDialogsTheme`: theme invalidation.
- `DialogCell.onDraw`: custom card background and border.
- `DialogCell.update`: cache invalidation when row/dialog/avatar/status changes.
- `DialogCell.isOnline`: optional online-state override.
- Parent draw hooks: invalidate parent rendering when card appearance requires it.
- Reflection is used to discover dialog IDs, avatar receivers, separator/background flags and online/mute state; successful lookups are cached by class/field.

## Performance characteristics and risks
- Two-worker executor performs `Utilities.stackBlurBitmap` off the UI thread.
- Bounded structures: blur cache 64, shader cache 64, in-flight blur queue 12, cell-state cache 96, geometry cache 32, solid paint cache 64.
- Snapshot throttling: up to 6 snapshots per 16ms window; blur size 90×90.
- Avatar probing retries at 33ms while pending and 150ms when idle, up to a bounded pending count.
- Animated borders request vsync-aligned invalidation for each animated visible cell. This can become expensive with many visible rows or multiple simultaneously animated effects.
- Reflection, bitmap snapshots, per-row blur and repeated draw hooks are not suitable for direct copy into the native app without profiling.
- The plugin has a careful teardown path: unhooks methods, stops executor, restores backgrounds/avatar coordinates, clears caches and invalidates rows. A native port must retain equivalent restoration/lifecycle guarantees.
- Reduced-motion integration is not proven against Android system animation settings. A native Abysside port must use the centralized reduced-motion gate and pause animations when rows are detached/not visible.
- Do not run this plugin inside the app, embed its Python runtime, or carry over plugin hook/reflection APIs.

## Abysside native port plan
1. Inspect the exact ExteraGram 12.10.6 dialog-cell draw/layout lifecycle and current theme APIs.
2. Preserve DialogCell measurement, hit targets, swipe gestures, unread counters, selection, separators, avatars and accessibility.
3. Introduce a native card-background renderer that decorates the existing row without mutating the row's internal layout or suppressing native behavior unless explicitly required.
4. Cache geometry/paints/shaders by size/theme; avoid bitmap snapshots on the critical draw path. Prefer native blur only where the supported Android API and performance budget allow it.
5. Use bounded asynchronous work with cancellation, generation tokens and explicit bitmap ownership; never recycle upstream-owned avatar bitmaps.
6. Add subtle silver-blue/pearl palette first; rainbow, glow and pulse remain optional. Respect reduced motion and battery saver.
7. Add online/muted states only after verifying native APIs and account switching behavior; never infer presence from stale cached data.
8. Acceptance: dark/light themes, long chat lists, scrolling/fling, avatar recycling, theme switching, account switching, muted/online changes, Saved/Archive/Replies, font scale, accessibility, reduced motion, low-RAM, leak checks and frame-time profiling.

## Current status
- Source received, parsed, hashed, audited and losslessly archived in the repository as bzip2.
- No native dialog-card code has been implemented yet.
- No runtime behavior or performance claim is made.
