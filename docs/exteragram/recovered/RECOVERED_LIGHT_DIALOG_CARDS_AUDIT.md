> Historical snapshot recovered 2026-11-12. Preserved for completeness; not current status or approved source code. Verify against the active branch before acting. Legacy identity labels are neutralized.

---

# Light Dialog Cards 1.5.1 — technical audit

Date: 2026-11-11
Input: user-supplied LightDialogCards_v1_5_1.plugin
Original file size: 94,791 bytes
SHA-256: 0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5
Plugin metadata: id LightDialogCards, display name Light Dialog Cards, version 1.5.1, minimum host version 12.5.1, author field @Nazevk.

## What it does

- Hooks Telegram's DialogsActivity.onResume.
- Hooks theme rebuild methods to refresh cached dialog styling.
- Hooks DialogCell.onDraw, DialogCell.update, and DialogCell.isOnline.
- Draws rounded translucent chat-card surfaces and animated gradient / pearl borders.
- Supports online-state border, muted-chat dimming, blur/lighten/darken controls, stroke width/opacity, presets and animation toggles.
- Uses reflection to tolerate class/field variants; caches reflected fields, class profiles, geometry, shaders, paints, bitmaps and user online status.
- Uses a two-worker ThreadPoolExecutor for background work; has bounded queues/caches and rate-limited exception logging.
- Animation is centralized through a parent/list drawing hook rather than invalidating every chat cell independently.

## Integration constraints

This is a Python plugin for a plugin host, not an Android Java source file. Its BasePlugin, MethodHook, settings widgets and hook lifecycle cannot be copied directly into the Abysside Android app. The visual algorithms and behavior can be ported to native Android components, but hook targets and lifecycle must be mapped to the exact pinned client source.

## Porting risks to resolve before implementation

1. It reflects private DialogCell fields and methods; these can change between client versions.
2. It hooks hot drawing paths; avoid per-frame reflection, allocations, bitmap blur or Python callbacks.
3. It uses Python worker threads and plugin lifecycle cleanup; native implementation needs bounded executors, cancellation and view-detach cleanup.
4. It modifies dialog-cell backgrounds and mute/online indicators; preserve selection, pinned, unread, folder, archived, swipe, ripple and accessibility states.
5. It reads account-specific user status and mute state; test multiple accounts and cache invalidation.
6. Blur and animated strokes need battery-saver, low-RAM and system reduced-motion fallbacks.
7. The file contains no explicit license declaration in its metadata header. Keep the original private research copy and attribution; do not redistribute a derivative until permission/license terms are verified.

## Abysside implementation direction

- Port only the visual behavior and bounded cache strategy, not the Python plugin runtime.
- First implement a native custom drawable / drawing helper behind a feature flag.
- Keep native DialogCell event and state handling intact; render as a background layer only.
- Make the default subtle graphite/pearl treatment fit Abysside's dark-glass visual language; retain optional bright presets without forcing a light theme.
- Add a measured performance test: frame time, allocations, cache hit rate, blur work and memory under a long dialog list.
- Add acceptance coverage for light/dark themes, online/muted, pinned/unread, folders, multiple accounts, reduced motion and low-RAM.

## Status

Audited from the supplied source; not ported and not device-tested. Preserve the original file separately from any future native port.
