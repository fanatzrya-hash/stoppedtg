# Navigation and branding source audit — 2026-11-10 (reconciled 20:35 UTC)

## Existing implementation (continue, do not rebuild)

The active branch already contains:
- `custom/overlay/TMessagesProj/src/main/java/app/exteraless/appearance/MainTabsUiHelper.java`
- `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaChatSurface.java`
- `custom/overlay/TMessagesProj/src/main/java/app/exteraless/settings/AureliaSettingsActivity.java`
- `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/LauncherIconController.java`

The native bottom navigation helper provides a floating capsule path with 60dp height, bounded width, side insets, internal padding, radius, blur/stroke hooks and FAB offset. It currently adds three optional quick actions (Saved / Archive / Plugins) above the capsule. The user-approved roadmap asks for six configurable icon-only buttons, order, size and hide-on-scroll; that editor is not yet implemented.

The native composer and header surface already exist in `AureliaChatSurface.java`. The historical composer branch is an ancestor of the current branch, so inspect the present implementation and test it rather than blindly cherry-picking.

The control center is Arabic-branded (`عيون الهاوية`) with Arabic search prefix; AyuGram and Extera custom sections are named `أيوغرام` and `إكستيرا`. The previous claim that this screen still has an English title is stale. Continue auditing all remaining app strings and localized launcher labels.

## Exact icon-selection reconciliation

- The explicit selection is the **second row, third column** of `1000053938(2).png` (Library ID `file_0000000069b481f4bb756531402eb2fc`).
- That selected tile is the black rounded square with a pale thorn-eye emblem.
- `Готический глаз в треснувшем обсидиане.png` is a different image. Existing `abysside_obsidian_eye.webp` was derived from that separate image, so it is not yet proven to be the exact selected tile.
- Do not overwrite the source or silently treat the two images as identical. Prepare a derivative from the exact selected grid tile, then verify adaptive foreground/background/monochrome resources.

## CompactNavPlus reference

- Exact 822-line Python source is committed at `assets/references/CompactNavPlus_Standalone_1.0.7.plugin`, commit `7190fb757de7a90c6f00f8068cb623fd930a8084`.
- It uses embedded DEX via `InMemoryDexClassLoader`, reflection/tab discovery and a pre-draw synchronization loop. Do not ship this as a runtime dependency.
- Port only button behavior, destination mapping, sizing, pearl/silver palette, shimmer timing and cleanup patterns into native Java. Keep animation lifecycle-bound and respect reduced motion/low-RAM.

## Legacy panel source archives

Five historical ZIPs are preserved in Library and catalogued in `assets/references/LEGACY_PANEL_ARCHIVES.md`. They contain seven-action panel prototypes and proposed MainTabsActivity patches. The v3 integration notes correctly warn about synchronizing visibility, blur target, wrapper geometry, touch dispatch, selected state and bottom insets. Their base was a damaged old ExteraGram commit; do not apply the patch blindly.

The old seven-action design is a visual/behavior reference only. The current requirement is six configurable buttons and Arabic accessibility text. Keep the current native tab model and account/folder semantics.

## Next implementation sequence

1. Verify the pending locale-label workflow run; ensure `Nagram X` no longer appears in any launcher label.
2. Correct the launcher icon derivative to use the exact second-row/third-column grid tile.
3. Implement the six-slot native bottom-navigation editor (actions, order, size, hide-on-scroll) on the existing `MainTabsUiHelper`/native tab system.
4. Preserve/reconcile the existing composer and test it on the current pinned upstream.
5. Complete the separate settings areas and Hidden Vault, including real authentication/recovery tests.
6. Test cold start/plugin timings and full app runtime on device.
