# Build artifact inspection — run 42868731335

## Provenance
- Repository: `fanatzrya-hash/stoppedtg`
- Branch: `abysside/exteragram-base`
- Workflow run: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335
- Source commit built: `36b77bad6a90f66ba9748dc7bd7438e301397683`
- Workflow result: SUCCESS (Gradle Debug build, APK identity verification and artifact upload passed).
- GitHub artifact: `abysside-debug-arm64-v8a`, ID `13789790888`.
- GitHub-reported artifact size: 105,031,694 bytes.
- GitHub artifact SHA-256 digest: `5fc4ec57ca1b9b0cc01cbbda2684bf0499c0a090e5fb0c6c3e43e8b8438c474b`.
- Expiry reported by GitHub: 2026-11-24 17:59:02 UTC.
- Downloaded archive filename: `abysside-debug-arm64-v8a-13789790888.zip`.
- Downloaded archive file ID: `file_000000003460820c902673c52d176fab`.
- Temporary working-container path: `/mnt/data/abysside-debug-arm64-v8a-13789790888.zip` (not a permanent project path).
- Independently calculated archive SHA-256 matched the GitHub digest.

## APK contents inspected
- APK filename: `exteraless-v13.1.1(1261)-debug.apk`.
- APK size: 112,911,794 bytes.
- APK SHA-256: `7a77c8669556e3c5d4ee3824e732274442076b07af591736f6ea61c2c5126975`.
- Only native library directory found: `lib/arm64-v8a/`; this artifact is ARM64-only.
- `AndroidManifest.xml`, `resources.arsc` and multiple DEX files are present.
- The workflow APK identity assertion passed. Binary manifest was not independently decoded in this environment.
- Earlier successful locale verification run `42865984996` recorded package `com.abysside.messenger`, versionCode 1261, versionName 13.1.1 and Arabic launcher labels.

## Exact launcher asset verification
- APK resource: `res/drawable-nodpi-v4/abysside_obsidian_eye.webp`.
- Extracted resource SHA-256: `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`.
- This exactly matches the committed selected-tile derivative in `assets/branding/README.md`.
- Result: the selected launcher-eye image is packaged byte-for-byte. This does not prove physical launcher rendering or adaptive-icon masking.

## Remaining verification / cautions
- No physical-device installation or runtime test has been performed.
- Launcher rendering, adaptive icon masking, navigation reorder persistence and actual navigation actions still require a device test.
- This is a Debug ARM64 build, not a Release build.
- A raw APK string scan still found legacy `Nagram X` text in some embedded localized/channel-related strings. This does not establish that the launcher label is wrong; a targeted resource/visibility audit is still required.
- The APK binary is retained as a GitHub Actions artifact until expiry; it was not committed to Git because it is a 112.9 MB build output.
- The downloaded ZIP was inspected in a temporary working container and is not a permanent project file.

## Next action
Perform a targeted resource/string audit, then continue from the current navigation helper. Do not mark device/runtime checks complete until an actual device test is recorded.
