# Legacy Abysside glass-panel source archives

These are historical source experiments preserved in the user's Library. None is a production-ready drop-in. The active repository currently has no Java/Kotlin navigation panel implementation; custom/overlay contains only a README, .gitkeep and the Abysside icon asset. The current product requirement is six configurable icon-only buttons.

| Archive | Library file ID | Bytes | SHA-256 | Contents |
|---|---|---:|---|---|
| `abysside_glass_panel_source.zip` | `file_00000000694881f6ae2462dffed031b2` | 4,102 | `ef1903dbb18e311dcd5834f53b0f3c42fd347aaef0fdadba2d50df34b47882f4` | Original 9,168-byte `AbyssideGlassNavigationView.java` and README; seven actions |
| `abysside_exteragram_integration.zip` | `file_00000000315c820aa6327f5acc604999` | 7,476 | `e365cd2fcd562a49f0c7de1ea7ded2ee1d30c3222fb66c3ecc6a0efc6b9d8767` | Proposed MainTabsActivity patch and seven-action View; uncompiled |
| `abysside_exteragram_panel_refined.zip` | `file_000000005efc820a93bf59643c55f5d4` | 10,470 | `b34567dbb41f8540a1885bf4ab24167b136dddd430e8bdb2df93dfcb03338137` | Refined panel source (10,600 bytes), integration status |
| `abysside_exteragram_panel_refined_v2.zip` | `file_000000006a20820aa196bf9e09a35a43` | 5,365 | `c66ab756c300a5b2c84084d7190ab08f10e2b87e72ad61498087a27e7a538ca6` | Refined 12,187-byte source; selected-state lens, hit-testing and detach cleanup |
| `abysside_exteragram_panel_v3.zip` | `file_0000000089bc820ab174b9841d8d4960` | 13,461 | `ffe4bf28156c6b01465c398b759dcd1c5a683eca44bfec51a27bd2261572bdd4` | 12,502-byte refined source, patch, integration fix notes and status |

## Archive locations and preservation

The five original ZIP archives remain unchanged in the user's Library. The extracted contents were inspected; all original ZIP bytes were preserved. Their Library file IDs, byte sizes and SHA-256 values are recorded below so they can be recovered and verified. They have not been copied into Git because the Library originals are the authoritative preserved copies; do not silently replace or rewrite them.

## Technical findings

- The historical design uses a single continuous silver-blue glass capsule with seven icon-only controls. Four outer controls sit higher; three central controls form a lower arc.
- The integration drafts route Contacts/Calls/Settings/Profile through the existing tab callback, Saved Messages through the active account's client user ID, Archive through `folderId=1`, and Plugins through `PluginsActivity`.
- The v3 notes warn that host visibility/alpha/clickability, blur target, wrapper geometry, touch dispatch, selected state, FAB offsets and bottom insets must all be synchronized. Do not apply the old patch blindly.
- The base cited by the old archive was ExteraGram commit `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480`, not the current pinned build base and previously found damaged. Never use that source as the current build base.
- The v3 Java source references Path without importing android.graphics.Path; this is a compile blocker until corrected in a working copy.
- MainTabsActivity.patch uses invalid bare @@ hunk markers; git apply --check reports a malformed patch. Recreate it against a clean checkout before use.
- The code is historical reference material only; it has not been integrated or verified on-device. The current product requirement is six configurable actions, so the seven-action design needs adaptation, not direct adoption.
- The separate CompactNavPlus Python plugin is stored in `CompactNavPlus_Standalone_1.0.7.plugin` and is a static behavioral reference only. It embeds base64 DEX and uses reflection/dynamic proxies; do not execute or port that loader. Reimplement only the required navigation actions natively.
