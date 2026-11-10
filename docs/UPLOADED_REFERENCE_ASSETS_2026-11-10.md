# Uploaded reference assets — 2026-11-10 (reconciled 20:35 +03:00)

These are persistent user project inputs. Keep their exact originals and distinguish source assets from derived resources.

## 1. Exact launcher-icon selection

- Grid image: `1000053938(2).png`.
- Library file ID: `file_0000000069b481f4bb756531402eb2fc`.
- Dimensions: 1536 × 1536; size: 257,112 bytes.
- User's explicit selection: **second row, third column**.
- The selected cell is the black rounded tile with the pale thorn-like eye emblem. Preserve this exact selection; do not substitute a similar icon.
- A separate image, `Готический глаз в треснувшем обсидиане.png`, is also in the Library (ID `file_0000000062908212a06eb3fb4c1919cb`, 1229 × 1280, 1,704,385 bytes, SHA-256 `222b5d95a7fe0df7d836d5b07d33e2abb41582df2f7ae8cdeb8550b8e1490368`). It is a different obsidian-eye design, visually closest to another tile in the grid; treat it as a separate reference, not as proof that it is the chosen second-row/third-column image.
- Corrected derivative `custom/overlay/TMessagesProj/src/main/res/drawable-nodpi/abysside_obsidian_eye.webp` now comes from the exact selected grid tile (crop x=630..935, y=330..615, padded to 512×512). SHA-256 `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`, commit `36b77bad6a90f66ba9748dc7bd7438e301397683`. Adaptive foreground XML references this resource. The current combined build is run `42868731335`; inspect its APK after success.
- The original grid and separate PNG remain preserved in the user's Library. The exact selected derivative is committed to GitHub; the original full-resolution source binaries are not.

## 2. CompactNavPlus bottom-navigation reference

- Original upload: `CompactNavPlus_Standalone_1.0.7 (1).plugin`.
- Library/attachment ID: `file_00000000b4ac824384646f0840bd22fb`.
- Size: 82,583 bytes; 822 lines; Python source.
- Metadata: plugin ID `CompactNavPlus`, version `1.0.7`, author `@nazevk`, minimum app version `12.5.1`, app version `>=12.6.4`, SDK `>=1.4.3.3`.
- Main class: `CompactNavPlusPlugin`.
- Exact source is now committed at `assets/references/CompactNavPlus_Standalone_1.0.7.plugin` (commit `7190fb757de7a90c6f00f8068cb623fd930a8084`).
- SHA-256: `8d33b5c953d614ff5809d69c36d0942b3c531f80dab23b4952dfd543e184c82c`.
- It embeds a DEX and uses `InMemoryDexClassLoader`, reflection/tab discovery, pre-draw synchronization, pearl/rainbow palettes and shimmer. Use only as a behavioral reference; do not ship the Python plugin or its DEX as an Abysside runtime dependency.
- Useful destinations: Saved Messages, Archive, Plugins. Preserve native Telegram account/folder semantics.

## 3. Previous panel-source archives

All these archives remain in the user's Library; exact sizes, IDs and hashes are catalogued in `assets/references/LEGACY_PANEL_ARCHIVES.md`.
- `abysside_glass_panel_source.zip`
- `abysside_exteragram_integration.zip`
- `abysside_exteragram_panel_refined.zip`
- `abysside_exteragram_panel_refined_v2.zip`
- `abysside_exteragram_panel_v3.zip`

They contain earlier seven-action native panel experiments and proposed integration patches. They are not production-verified. The current product requirement is six configurable icon-only buttons; do not copy the seven-action design unchanged.

## 4. Previous APK binaries

Two previous APKs were found in the Library and their hashes/certificates are recorded in `assets/references/PRIOR_APK_ARTIFACTS.md`:
- `Abysside-13.1.1.apk` — 130,863,626 bytes.
- `Abysside-13.1.1-Arabic.apk` — 127,660,554 bytes.

Both contain the package string `com.abysside.messenger` in DEX; their signing certificates differ. The binaries remain in the user's Library and have not been committed to GitHub.

## 5. Screenshots and visual references

- `1000053891.jpg` (1536 × 844) and `1000053888.jpg` (1536 × 960) are phone mockup images showing the earlier black-glass chat composer, not verified live screenshots of the current app.
- `1000053928.jpg` is a screenshot of a prior assistant message describing the earlier 125 MB APK, not an app screenshot.
- `1000053938(2).png` is the selected-eye grid, not a live app screenshot.
- Other `1000053943–1000053951` images are Android launcher/home-screen folder captures, not the current Abysside UI.
- Do not treat older concept renders as the current app screenshot. If the latest live screenshot is not available in a future session, ask for it only when required to make a visual decision.

## User's standing instruction

All user-visible product copy (app name, settings, dialogs, navigation, accessibility descriptions and notifications) must be Arabic. Internal identifiers may remain English. Preserve every project asset and decision, do not restart, and record all meaningful changes in GitHub.

## 6. Built APK artifact inspected — 2026-11-10

- GitHub Actions run: `42868731335`; artifact ID: `13789790888`; source commit: `36b77bad6a90f66ba9748dc7bd7438e301397683`.
- Downloaded ZIP: `abysside-debug-arm64-v8a-13789790888.zip`; temporary file ID `file_000000003460820c902673c52d176fab`; 105,031,694 bytes; SHA-256 `5fc4ec57ca1b9b0cc01cbbda2684bf0499c0a090e5fb0c6c3e43e8b8438c474b`.
- APK inside: `exteraless-v13.1.1(1261)-debug.apk`; 112,911,794 bytes; SHA-256 `7a77c8669556e3c5d4ee3824e732274442076b07af591736f6ea61c2c5126975`.
- ABI: only `arm64-v8a` native library directory found.
- Extracted selected icon resource SHA-256 matches the committed derivative exactly: `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`.
- Artifact ZIP is retained in GitHub Actions until 2026-11-24 17:59:02 UTC; it is not committed to the repository due to binary size. The downloaded working copy was temporary and is not a permanent Library/GitHub asset.
- Full inspection report: `assets/references/BUILD_ARTIFACT_13789790888.md`.
- Device/runtime status: not tested.
