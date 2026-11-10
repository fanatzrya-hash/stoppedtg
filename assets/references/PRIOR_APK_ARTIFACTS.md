# Previous Abysside APK artifacts recovered from Library

These are prior binaries from the earlier project session, not the current GitHub Actions build.

| File | Library file ID | Bytes | SHA-256 | Signing certificate SHA-256 fingerprint |
|---|---|---:|---|---|
| `Abysside-13.1.1.apk` | `file_00000000ec3c81f48369b20bcfe4b9a7` | 130,863,626 | `f3514277c39931e7939ed2a1473afac38c4a40569979e7947f937d2f8a996f7f` | `38:69:F7:A0:A7:65:98:87:14:12:57:14:8C:CD:BE:D8:4A:5F:C5:53:0B:A2:F0:9A:80:A7:EC:DB:7B:95:59:C2` |
| `Abysside-13.1.1-Arabic.apk` | `file_000000006a288210a021d6cb6a546274` | 127,660,554 | `fe5c398870005fb98ca97e3f24b7f633235096f9381bc1a9a68ee1f902761b8a` | `92:27:0B:72:F4:E6:01:0D:C5:7C:25:B5:FC:E6:73:09:36:32:36:9B:C1:57:1C:00:72:2F:4B:28:4F:FC:ED:8E` |

## Inspection facts

- Both APKs contain the DEX string `com.abysside.messenger`.
- The first APK resource table contains `Abysside`; the Arabic APK resource table contains `عيون الهاوية`.
- The first certificate subject was `C=DE, O=Abysside, OU=Android, CN=Abysside`; the Arabic APK certificate subject was `C=NL, O=Abysside, OU=Android, CN=Abysside`.
- The certificates are different. Android will not install one as an in-place update over the other; uninstall/reinstall is required when switching between those two signed binaries, unless app data is backed up/migrated separately.
- The earlier assistant screenshot `1000053928.jpg` described an APK as 125 MB, universal ARM64 + ARMv7, package `com.abysside.messenger`, version 13.1.1, versionCode 72379. That screenshot is historical evidence only; the exact binary associated with that message is not conclusively matched to either Library APK.
- The APKs' binary AndroidManifest.xml was not decoded in this environment. Do not overstate package identity beyond the DEX string and prior screenshot metadata.

## Newer GitHub Actions artifact (separate build)

- Run: [42862500897](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42862500897), commit `2ceb3c5018cfd748b1d1358e282975917f91b8ca`.
- Artifact: `abysside-debug-arm64-v8a`, ID `13785758507`, 105,025,182 bytes; expires 2026-11-24.
- APK SHA-256: `09653697ad1efc34eb500c34a184f283dfa4d3ec3d3cc62d8e2f48ab5bb83821`.
- Build log verified package `com.abysside.messenger`, versionCode 1261, versionName 13.1.1 and default label `عيون الهاوية`; all build, identity assertion and upload steps passed.
- This is an ARM64 Debug artifact, not a release APK. Device installation/runtime was not tested. Its signing certificate has not been compared with the older APKs.
- Current follow-up locale-label fix is in workflow commit `42dedce4848bfe3d95fe54c1365fc10d0cd2f4fd`, CI run `42865984996` pending at last check.
