# Abysside launcher artwork

## Explicitly selected icon

The user's confirmed selection is the **second row, third column** in the 5×5 grid:
- Source image: `1000053938(2).png`
- Library file ID: `file_0000000069b481f4bb756531402eb2fc`
- Dimensions: 1536 × 1536; 257,112 bytes.
- Selected design: black rounded-square tile with a pale thorn-like eye emblem.
- Crop used for Android derivative: source pixels `x=630..935, y=330..615`; the complete rounded tile is preserved and padded to square (no replacement artwork generated).

## Android launcher derivative (now corrected)

- Resource: `custom/overlay/TMessagesProj/src/main/res/drawable-nodpi/abysside_obsidian_eye.webp`
- 512 × 512 WebP; 10,286 bytes.
- SHA-256: `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`.
- Source: exact second-row/third-column grid tile above.
- Commit: `36b77bad6a90f66ba9748dc7bd7438e301397683`.
- Adaptive foreground `drawable/aurelia_eye_foreground.xml` references `@drawable/abysside_obsidian_eye`.
- CI run for this icon and the six-tab order changes: [42868731335](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335), SUCCESS. Downloaded artifact inspection confirmed that the APK contains this exact WebP byte-for-byte (SHA-256 match). Physical-device launcher rendering is still pending.

## Separate obsidian-eye reference (not the selected grid tile)

- File: `Готический глаз в треснувшем обсидиане.png`
- Library file ID: `file_0000000062908212a06eb3fb4c1919cb`
- Dimensions: 1229 × 1280; 1,704,385 bytes.
- SHA-256: `222b5d95a7fe0df7d836d5b07d33e2abb41582df2f7ae8cdeb8550b8e1490368`.
- Preserve as an additional user-provided reference. It is not the exact chosen grid tile and must not replace it without explicit approval.

The original grid and separate PNG remain preserved in the user's Library. The corrected 512×512 derivative is committed in GitHub.

## Built APK verification

- Run `42868731335`, artifact `13789790888`, source commit `36b77bad6a90f66ba9748dc7bd7438e301397683`.
- Extracted APK resource: `res/drawable-nodpi-v4/abysside_obsidian_eye.webp`.
- Extracted resource SHA-256: `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953` — exact match with the selected derivative above.
- This proves the correct image file is packaged. It does not prove Android launcher masking, cropping or appearance on a physical device.
- Full archive/APK hashes and limitations: [BUILD_ARTIFACT_13789790888.md](../references/BUILD_ARTIFACT_13789790888.md).
