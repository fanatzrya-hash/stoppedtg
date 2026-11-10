# Uploaded reference assets — 2026-11-10

These files were supplied by the user in the 2026-11-10 Abysside development conversation. They are project inputs, not disposable chat context.

## 1. Visual identity / eye artwork

- Original upload name: `Готический глаз в треснувшем обсидиане.png`
- Conversation attachment ID: `file_0000000062908212a06eb3fb4c1919cb`
- Dimensions verified from the mounted upload: 1229 × 1280 pixels, RGB.
- File size: 1,704,385 bytes.
- Visual description: dark obsidian rounded-square tile; central black eye; fractured silver/white crystalline radial frame and fine cracks; near-black smoky background.
- Intended role: Abysside branding / launcher icon artwork reference, subject to crop/adaptive-icon preparation. Preserve this exact source; do not replace it with a generated approximation.
- Current limitation: source image is present in the originating conversation attachment. The binary has NOT yet been committed to this repository. A future session must recover the attachment or request a re-upload if the binary is not accessible, then add it under `assets/branding/` and record its blob SHA.

## 2. Bottom navigation reference plugin

- Original upload name: `CompactNavPlus_Standalone_1.0.7 (1).plugin`
- Conversation attachment ID: `file_00000000b4ac824384646f0840bd22fb`
- Size: 82,583 bytes; 822 lines; Python plugin source (not a ZIP archive).
- Metadata: ID `CompactNavPlus`, version `1.0.7`, author `@nazevk`, minimum app version `12.5.1`, app version constraint `>=12.6.4`, SDK constraint `>=1.4.3.3`.
- Main plugin class: `CompactNavPlusPlugin`.
- It loads a Java module through `InMemoryDexClassLoader`, hooks Telegram UI frames, finds the bottom tab host, creates/synchronizes custom buttons, resizes controls, applies bar styling, and restores the original bar background on unload.
- It includes a cached visibility check, generation-based update/tick logic, pre-draw listener, and a shimmer animation loop.
- Button destinations include Saved Messages, Archive, and Plugins.
- Color palettes include pearl/silver and rainbow variants.
- Key source sections: settings 253–324; bar style 337–376; host/tab discovery 405–518; update/frame hooks 519–592; button creation/rebuild 593–715; shimmer 716–741; destination actions 752–792.
- Intended use: study its lower navigation layout, button placement, tab discovery, animation lifecycle, and restoration behavior. Do not copy blindly or ship as a plugin dependency. Reimplement a native Abysside version that matches our existing app structure, Arabic labels, and visual language.
- Performance caution: avoid per-frame reflection/search or multiple competing pre-draw hooks; use cached host references, lifecycle-bound animation, and restore cleanly when views detach.
- Current limitation: the original plugin source remains in the originating conversation attachment and has NOT yet been committed as a repository binary/source file. Preserve/recover the exact upload before porting; do not silently rewrite or replace it.

## User's explicit instruction

All user-facing app names, settings labels, navigation labels, dialogs, and other visible product copy must be Arabic. Internal source identifiers may remain English. Keep all existing Abysside work; do not restart or redesign from scratch.
