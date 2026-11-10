# CompactNavPlus reference

## Original plugin file
- Name: `CompactNavPlus_Standalone_1.0.7 (1).plugin`
- Library file ID: `file_00000000b4ac824384646f0840bd22fb`
- Size: 82,583 bytes
- SHA-256: `8d33b5c953d614ff5809d69c36d0942b3c531f80dab23b4952dfd543e184c82c`
- Type: UTF-8 Python plugin source; the original remains in the user's ChatGPT Library.

## Relevant behavior inspected
- Adds Saved, Archive and Plugins buttons to the existing floating bottom navigation.
- Optional search button and hide-label / hide-search settings.
- Uses an embedded DEX module via `InMemoryDexClassLoader`, then hooks `GlassTabView` / `MainTabsActivity` and uses a pre-draw listener to keep the added controls aligned.
- Includes pearl and rainbow palettes, animated shimmer, plugin-state reporting and cleanup on unload.

## Abysside implementation decision
Do not load this plugin or its embedded DEX in the production app. It is a runtime Python plugin tied to a specific ExteraGram plugin API and class names. Use it as a behavior/layout reference only. Implement the desired buttons, state, animations and glass styling natively in Abysside's existing Java/Kotlin navigation system. This avoids an extra plugin dependency and another delayed plugin-startup stage.

The native implementation must preserve the existing tab order and navigation semantics, avoid per-frame view-tree walks where possible, and respect reduced-motion/performance settings. Measure cold-start and frame cost before enabling any continuous shimmer by default.
