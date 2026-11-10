# Abysside — عيون الهاوية

A standalone Telegram-derived Android client. The product identity selected by the user is **Abysside (عيون الهاوية)**.

> **Required before every new work session:** read [docs/PROJECT.md](docs/PROJECT.md), [docs/STATUS.md](docs/STATUS.md), and [docs/CHANGELOG.md](docs/CHANGELOG.md) first; then read [PROJECT_STATE.md](PROJECT_STATE.md), referenced docs/assets, current branch head and GitHub Actions status. Continue from the latest committed state; never recreate prior work because chat memory changed. After every milestone update STATUS and CHANGELOG; provide the user the full updated files and paths.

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
- Use the exact user-selected obsidian-eye artwork for branding; do not substitute a generated approximation.

## Source base and build status
The current build workflow checks out pinned exteraless source commit `c83765c4151d50ba514325ddf0a3262769729dc6`, applies `custom/overlay/` and the guarded patch script, then builds an Android debug APK. The last confirmed successful baseline build is documented in PROJECT_STATE.md. A later localization build run is tracked there separately.

**Current identity configuration:** the build workflow now sets `APP_PACKAGE=com.abysside.messenger`, migrates package-scoped account/contacts/shortcut resources, sets the app label to `عيون الهاوية`, and preserves the separate ExteraGram media-bridge companion package. This is source/build configuration, not yet artifact verification: inspect the APK manifest and install it before claiming the package identity is confirmed. The inherited Firebase config is still based on the upstream ExteraGram app registration; push notifications for `com.abysside.messenger` remain unverified and may require a Firebase registration/config for the Abysside package.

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
