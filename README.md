# Abysside — عيون الهاوية

> Новый диалог или очищенная история: **сначала прочитай [`docs/START_HERE.md`](docs/START_HERE.md)**. Это обязательная инструкция восстановления проекта.

> **Identity rule:** This project is based exclusively on ExteraGram. The product name is exclusively **Abysside (عيون الهاوية)**. Historical internal identifiers are technical debt only and must not be reused for new user-facing text, source filenames, classes, settings, or documentation.


A standalone Telegram-derived Android client. The product identity selected by the user is **Abysside (عيون الهاوية)**.

> **Required before every new work session:** first read [docs/START_HERE.md](docs/START_HERE.md), then [docs/PROJECT.md](docs/PROJECT.md), [docs/STATUS.md](docs/STATUS.md), and [docs/CHANGELOG.md](docs/CHANGELOG.md); verify the active branch HEAD and Actions status. The repository is the persistent project memory, including when chat history is cleared.

## Repository and working branch
- Repository: https://github.com/fanatzrya-hash/stoppedtg
- Active development branch: `abysside/exteragram-base`
- Full project history, approved requirements, previous branches, build facts, outstanding tasks and the mandatory handoff protocol: [PROJECT_STATE.md](PROJECT_STATE.md).

## Product requirements
- All user-visible app text, including app name, settings, dialogs, navigation and notifications, must be Arabic.
- Keep three distinct settings areas: AyuGram, Extera and Abysside.
- Preserve the existing Telegram-derived structure and the user's established visual style; do not redesign from scratch.
- Build a native floating glass navigation bar based on existing project code and the supplied CompactNavPlus reference. Do not ship the reference plugin as a runtime dependency.
- Preserve/reconcile the earlier black-glass chat composer work from historical branches.
- Implement selected-account hiding, per-account locks, global lock and a real authenticated Hidden Vault.
- Preserve the full 10-account capacity from the pinned upstream unless explicitly changed by the user.
- Keep Abysside separate from the original client and its app data.
- Use the exact user-selected **second-row, third-column thorn-eye tile** from `1000053938(2).png`; its corrected Android WebP derivative is in the launcher resources. Do not substitute the separate cracked-obsidian reference.

## Source base and build status
**Build-base mismatch / blocker:** the current `build-android.yml` still checks out `exteraless/exteraless` commit `c83765c4151d50ba514325ddf0a3262769729dc6`; this is not the required ExteraGram base. Do not treat its APK as a valid ExteraGram build. See [docs/IDENTITY_AUDIT.md](docs/IDENTITY_AUDIT.md) and [docs/STATUS.md](docs/STATUS.md). The latest successful localization build is run [42865984996](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42865984996), which verified package `com.abysside.messenger`, versionCode 1261, versionName 13.1.1 and Arabic launcher labels across all locales. The combined build for the exact selected icon and six-tab reorder [run 42868731335](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335) completed successfully. Artifact ID `13789790888`; physical-device verification is still pending.

**Current identity configuration:** the build workflow now sets `APP_PACKAGE=com.abysside.messenger`, migrates package-scoped account/contacts/shortcut resources, sets the app label to `عيون الهاوية`, and preserves the separate ExteraGram media-bridge companion package. The successful CI APK identity check confirmed `com.abysside.messenger` and the Arabic app label. Physical-device installation, account migration and runtime behavior remain separate unverified tests. The inherited Firebase config is still based on the upstream ExteraGram app registration; push notifications for `com.abysside.messenger` remain unverified and may require a Firebase registration/config for the Abysside package.

## Build and distribution safety
- Never commit API credentials, Firebase configuration secrets, keystores or passwords.
- A new signing key and clean install are acceptable if the old signing key is unavailable; explain that Android will not treat a differently signed APK as an in-place update.
- Respect upstream and dependency licenses, including GPL-3.0 obligations where applicable.
- Compilation alone does not prove installation, login, notifications, plugin compatibility or feature correctness.

## Persistent development protocol
1. Save every meaningful implementation, decision, test, failure, fix, build result and artifact detail in GitHub.
2. Update PROJECT_STATE.md and add a dated entry under docs/ in the same milestone whenever practical.
3. Record exact commit SHA, branch, workflow run, artifact ID and test outcome; clearly mark unverified items.
4. Preserve all branches and previous work; inspect diffs before porting or replacing anything.
5. Every user-facing progress message ends with one of: **Можно продолжать работу** or **Пока нельзя продолжать изменения** with the exact blocker. A running build does not prevent independent safe work.

## Canonical project documents
- [Start here — mandatory new-chat handoff](docs/START_HERE.md)
- [Identity / legacy-name audit](docs/IDENTITY_AUDIT.md)
- [Current status and next actions](docs/STATUS.md)
- [Full project specification and user-approved requirements](docs/PROJECT.md)
- [Feature roadmap](docs/features/FEATURES_AND_ROADMAP_2026-11-10.md)
- [Security and Hidden Vault audit](docs/SECURITY_AND_VAULT_AUDIT.md)
- [Plugin startup/performance audit](docs/PLUGIN_STARTUP_AUDIT.md)
- [Uploaded asset inventory](docs/UPLOADED_REFERENCE_ASSETS_2026-11-10.md)
- [Navigation and branding audit](docs/NAVIGATION_AND_BRANDING_AUDIT_2026-11-10.md)
- [Inspected current CI APK artifact, hashes and verification limits](assets/references/BUILD_ARTIFACT_13789790888.md)
- [Previous APK metadata and signing fingerprints](assets/references/PRIOR_APK_ARTIFACTS.md)
- [Legacy glass-panel archive inventory](assets/references/LEGACY_PANEL_ARCHIVES.md)
- [Original CompactNavPlus source reference](assets/references/CompactNavPlus_Standalone_1.0.7.plugin)
- [Selected launcher icon source and derivative](assets/branding/README.md)
