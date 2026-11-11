# CompactNavPlus reference

## Original plugin file
- Name: `CompactNavPlus_Standalone_1.0.7 (1).plugin`
- Original Library file ID: `file_00000000b4ac824384646f0840bd22fb`
- Size: 82,583 bytes; 822 lines.
- SHA-256: `8d33b5c953d614ff5809d69c36d0942b3c531f80dab23b4952dfd543e184c82c`.
- Exact UTF-8 source is now committed at [`assets/references/CompactNavPlus_Standalone_1.0.7.plugin`](CompactNavPlus_Standalone_1.0.7.plugin), commit `7190fb757de7a90c6f00f8068cb623fd930a8084`.

## Relevant behavior inspected
- Adds Saved, Archive and Plugins buttons to the existing floating bottom navigation.
- Settings cover hide labels/search, button visibility, pearl/silver vs rainbow palette, bar border width/color/background, shimmer, speed and border shimmer.
- Loads an embedded DEX module through `InMemoryDexClassLoader`, hooks tab/activity classes and uses a pre-draw listener to synchronize custom buttons.
- Includes cleanup/restoration on plugin unload.

## Abysside implementation decision
Do not load this plugin or its embedded DEX in production. It is a Python runtime plugin tied to ExteraGram plugin APIs and class names. Use it only as a behavior/layout reference. Implement the required six configurable actions, state, animations and glass styling natively in Abysside's existing Java/Android navigation system.

Preserve native account/folder semantics, avoid repeated view-tree scans and per-frame reflection, pause animation when detached/reduced-motion/low-RAM, and measure cold-start/frame cost.


## Separate reference: Light Dialog Cards

`LightDialogCards_v1_5_1.plugin` is a different plugin for dialog-row cards, not bottom navigation. Its source/audit are archived at `assets/references/LightDialogCards_v1_5_1.plugin.bz2` and `assets/references/LightDialogCards_AUDIT.md`. Do not conflate it with this CompactNavPlus navigation reference.


## Source integrity correction — 2026-11-11

The file currently stored at assets/references/CompactNavPlus_Standalone_1.0.7.plugin is NOT byte-identical to the user's Library upload. Verified values:
- User upload: Library ID file_00000000b4ac824384646f0840bd22fb; 82,583 bytes; SHA-256 8d33b5c953d614ff5809d69c36d0942b3c531f80dab23b4952dfd543e184c82c; local Git blob hash-object f1033a...
- Existing repository copy: 81,107 text characters; Git blob SHA e7ae9d7f5fb01d0b6019382600b0e213da480992.
- The existing repository copy is retained as an older/alternate reference and must not be treated as the exact uploaded source. The authoritative original remains preserved in Library under the ID above. A byte-for-byte repository archive is still pending; do not claim it has been archived.
