# Plugin and visual reference audits

This file consolidates the recovered audits of the user's supplied plugin references. The original reference files are already catalogued in `assets/references/`; this folder preserves the implementation findings and portability warnings.

## Compact Nav Plus — bottom navigation reference

Correctly identified as the requested bottom-navigation reference, distinct from the dialog-card reference.

Observed behavior:
- Three circular shortcut buttons above the native bottom bar: Saved Messages, Archive and Plugins.
- Defaults recorded: Saved Messages on, Plugins on, Archive off.
- Approximate defaults: 42dp button diameter, 8dp gap, 10dp vertical lift.
- Plugins shortcut is positioned around the horizontal center of the separate search affordance.
- Native bottom bar is preserved; shortcut views are overlaid in a parent FrameLayout.
- Translucent rounded panel with configurable border.
- Pearl-white/blue or rainbow animated outlines on shortcut circles and panel border.
- Settings include labels, search affordance, shortcut visibility, shimmer palette/speed, button size/gap/offset, panel border width/color/fill and diagnostics.
- Saved Messages and Archive should use native navigation; Plugins must use an Abysside-owned destination.

Portability warnings:
- The plugin contains an embedded DEX payload loaded dynamically. Do not ship the opaque payload or copy it as an app module.
- Host plugin APIs, dynamic resource lookup and plugin-manager activity probing are not portable. Reimplement the behavior natively in the app.
- The audit observed periodic work around every 500ms, shimmer scheduling around every 40ms, a pre-draw listener and repeated view-tree discovery. These can create unnecessary CPU/UI work.
- Ensure listeners are unregistered and original backgrounds restored on detach, reparent, activity recreation, theme changes and shutdown.
- Avoid polling and perpetual animation. Use lifecycle-bound native animation and profile before optimizing.

## Light Dialog Cards — dialog list/card reference

This is a separate reference for dialog-list/card appearance, not the bottom-navigation source. Keep the two references distinct.

The recovered notes say its palette and pearl/rainbow treatment may inform shared visual tokens, but no exact code or settings should be copied without a separate source audit. Preserve native list interactions, selection, unread counters, swipe actions and accessibility when adapting card styling.

## Original source handling

- The exact Compact Nav Plus plugin file is already in `assets/references/CompactNavPlus_Standalone_1.0.7.plugin`.
- The Light Dialog Cards compressed reference is already in `assets/references/LightDialogCards_v1_5_1.plugin.bz2`.
- Existing reference catalogue and audits remain the source of truth for checksums and file provenance.
- Do not confuse the two plugin references or treat either one as implemented app functionality.


## Light Dialog Cards — recovered technical details

The separate dialog-card reference was audited as a Python plugin, not as native Android source. Its observed behavior:
- hooks dialog screen resume and theme rebuild paths;
- hooks dialog-cell drawing, updates and online-state checks;
- draws rounded translucent chat-card surfaces with animated gradient/pearl borders;
- supports online-state border, muted-chat dimming, blur/lighten/darken, stroke width/opacity, presets and animation toggles;
- caches reflected fields, class profiles, geometry, shaders, paints, bitmaps and online status;
- uses a bounded two-worker executor, bounded queues/caches and rate-limited exception logging;
- centralizes animation through a parent/list drawing hook rather than invalidating every cell independently.

Native-port constraints:
- do not carry over Python host hooks, reflection assumptions or plugin lifecycle;
- map the exact current DialogCell and theme lifecycle in pinned ExteraGram source;
- avoid reflection, allocations, bitmap blur and Python callbacks in hot drawing paths;
- preserve selection, pinned, unread, folder, archive, swipe, ripple, mute and accessibility states;
- test multiple accounts and cache invalidation;
- measure frame time, allocations, cache hit rate, blur work and memory on long dialog lists.

The source metadata did not declare a license. Keep it as private research input; do not redistribute or incorporate a derivative until permission/license terms are verified. This audit is not evidence that the effect has been ported or device-tested.
