# ОБЯЗАТЕЛЬНАЯ ИНСТРУКЦИЯ ДЛЯ НОВОГО ЧАТА

При любом новом диалоге или после очистки истории первым открыть и полностью прочитать `docs/START_HERE.md`. Это handoff проекта Abysside на ExteraGram, а не случайные документы. Затем сверить `docs/PROJECT.md`, `docs/STATUS.md`, `docs/CHANGELOG.md`, текущий HEAD и GitHub Actions. Не начинать проект заново и не использовать память чата вместо репозитория.

---

# Abysside — persistent project state

Last updated: 2026-11-10 21:05 UTC

This file is the handoff record for future ChatGPT sessions. Read it before making changes. Continue from the existing project; do not restart source discovery, recreate the app, or overwrite previous work without checking this record and Git history.

## Canonical repository

- GitHub repository: https://github.com/fanatzrya-hash/stoppedtg
- Main active development branch: `abysside/exteragram-base`
- Successful build commit: `d0b79fb5846cbaad049000a315098cf7dc21b33c`
- Successful build workflow: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42844693913
- Workflow result: SUCCESS, 2026-11-10; ARM64 Android Debug APK compiled and uploaded.
- Artifact name: `aurelia-debug-arm64-v8a`; artifact ID `13778926676`; size 105,008,813 bytes; GitHub retention 14 days from upload.
- Build log explicitly reports `BUILD SUCCESSFUL in 7m 59s`; all steps including APK upload completed successfully.
- The current workflow checks out pinned exteraless source, applies `custom/overlay`, applies project patches, configures JDK 21 / Chaquopy / Android SDK / NDK, and builds ARM64.

## Important: existing application work must be preserved

The user is correct that an application artifact existed before this chat. Prior conversation record says:
- A repackaged APK named `Abysside-13.1.1.apk` was generated on 2026-11-09.
- It was approximately 125 MB, universal (`arm64-v8a` + `armeabi-v7a`), package ID `com.abysside.messenger`.
- It was saved in that conversation as `sandbox:/mnt/data/Abysside-13.1.1.apk`.
- The APK was repackaged/signed and its structure checked; real-device launch was not verified.
- That prior APK is distinct from the current GitHub Actions artifact. Do not claim the current artifact is the same APK or that it has the same package ID until inspecting the APK itself.

## Current build facts and mismatch to resolve

- Current successful GitHub Actions artifact is a DEBUG build, not a release build.
- Artifact label is still `aurelia-debug-arm64-v8a`.
- The current repository contains substantial legacy Aurelia naming and assets (e.g. `AureliaSettingsActivity`, `AureliaStyle`, `aurelia_eye_foreground`). The user-facing product is Abysside; clean up naming carefully without discarding working UI code.
- Current build workflow uses upstream exteraless as its pinned source and applies overlays. Inspect the actual merged APK's manifest/package/application label before claiming that `com.abysside.messenger` or the final Abysside icon is present.
- Do not switch back to the archived/damaged exteraGram source commit `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480` as the build base. That path produced hundreds of invalid Java token/compiler errors.
- A previous duplicate Android resource `AnalyticsInfo` issue was fixed in the baseline workflow; the latest successful build uses exteraless and has passed compilation.

## User-approved product requirements

### Identity / branding
- Product name: **Abysside**.
- Arabic name: **عيون الهاوية** (user's chosen “Глаза Бездны”).
- App icon: user selected the **2nd row, 3rd image** from the avatar/icon selection grid. This is the canonical icon choice. The image file must be recovered from prior conversation/assets if not already present; do not substitute a newly invented icon or another grid item.
- Preserve the approved visual identity and previous work; do not redesign from scratch.

### Settings architecture
The user explicitly approved three separate sections inside settings:
1. AyuGram
2. Extera
3. Abysside

Keep them separate and functional; do not collapse them into one generic settings page.

### Account privacy / vault feature
User requested:
- Hide any selected account, or optionally hide all accounts.
- Per-account lock and an option to lock all accounts.
- A more thoughtfully designed hidden-account experience / hidden vault, not merely toggling the stock hidden-account mechanism.
- Build a clear management interface for hidden accounts and locks.
Security must be real (authentication/credential handling), not decorative UI. Audit existing Telegram/Extera account privacy APIs and reuse safely where possible. Do not claim implemented until code and runtime tests confirm.

### Existing app/interface work to preserve
Earlier work on the project includes:
- A separate Telegram-derived Android app, not merely a concept/mockup.
- A bottom chat composer redesign: glass capsule / translucent surface, silver-blue outline, four 44dp controls around an expanding input field, attachment / voice / video / quick actions, send-state transformation, and reply/edit content inside the capsule.
- Existing UI work and settings/navigation changes on earlier branch `aurelia/development`; relevant commits recorded in prior work include `299dfc9`, `c462fe3`, `63d8f1d`, `8490e07`. Inspect Git history and port/reconcile changes; do not assume these are already in the current branch.
- Preserve the original Extera-derived structure and user style; do not substitute a wholesale redesign.

## Honest feature status as of this handoff

Verified:
- A previous Abysside APK artifact was created in the prior conversation (details above).
- Current GitHub Actions ARM64 Debug APK compilation and artifact upload succeeded.
- Current branch includes overlay-based UI/settings code and a working build workflow.

Not yet verified / not complete:
- Current artifact package ID and app label match the desired Abysside identity.
- User-selected 2nd-row-3rd icon is installed in the launcher resources.
- All three settings sections are present and fully functional in the current installed APK.
- Account hiding, per-account locks, global lock, and hidden vault are implemented.
- Real-device installation, login, notifications, plugin compatibility, and account switching have been tested.
- Stable release signing / update continuity is configured.

## Next actions (continue from current state)

1. Inspect Git history and all branches, especially `aurelia/development`, `abysside/development`, and `abysside/exteragram-base`. Identify and preserve prior composer/settings work.
2. Download/inspect current successful GitHub Actions artifact; inspect APK manifest, application label, package ID, launcher icons, ABI, and signing certificate. Do not infer these from artifact name.
3. Recover the already-generated `Abysside-13.1.1.apk` from the prior conversation/library if available; compare it with the current artifact. Do not regenerate if the original can be preserved.
4. Make a durable project backup/release artifact in GitHub (and retain a local copy when possible); use commits and tags for milestones. Never rely only on ephemeral chat context or a temporary sandbox path.
5. Implement the user's approved settings architecture and account privacy features in the existing codebase.
6. Build and test each feature; then create a signed release APK with a stable keystore stored only in GitHub Secrets / secure storage, never committed.
7. Update this file after every meaningful milestone, including commit SHA, build run URL, artifact ID, and explicit verified/unverified status.

## Working rules for future sessions

- Always read this file and inspect current Git state before acting.
- Do not tell the user work has reset or ask them to repeat requirements already written here.
- Do not restart source research or replace the existing application with a fresh skeleton.
- Do not call a feature complete merely because the APK compiles.
- Do not claim an APK is installed/tested without actual device evidence.
- Keep user updates concise and factual; prioritize doing work over progress narration.


## New user uploads and Arabic-only UI rule (2026-11-10)

- Read `docs/UPLOADED_REFERENCE_ASSETS_2026-11-10.md` before implementing branding or the lower navigation.
- User supplied the exact gothic obsidian eye artwork (1229×1280 RGB, 1,704,385 bytes; attachment ID `file_0000000062908212a06eb3fb4c1919cb`). It is the current visual identity reference. Preserve the original binary and prepare adaptive launcher icon assets from it; do not substitute a generated image. The binary is still in the originating chat attachment and has not yet been committed to GitHub.
- User supplied `CompactNavPlus` v1.0.7 plugin source (82,583 bytes, 822 lines; attachment ID `file_00000000b4ac824384646f0840bd22fb`). Use it as a technical reference for the lower navigation only. It is not a drop-in implementation and must not be copied blindly. See the detailed source map and cautions in the reference-assets document. The exact source binary is not yet committed to GitHub.
- **All user-visible app text must be Arabic**: app name, settings categories, bottom navigation, buttons, dialogs, labels, notifications and other UI copy. Internal Java/Kotlin/Python identifiers may remain English.
- Preserve the original uploaded image and plugin source as immutable references. If a later session cannot access their attachments, recover them from the user's Library or ask for the exact files again; do not recreate approximations.
- User's persistence instruction: save every meaningful development step to GitHub. This includes code changes, design decisions, source references, errors, fixes, build results, artifact IDs/links, and test outcomes. Update this file and relevant docs in the same milestone commit. Before any future work, read this file and the referenced docs/history first. Never restart work merely because chat memory changed.


## Navigation / branding audit (2026-11-10)

- Audit document: `docs/NAVIGATION_AND_BRANDING_AUDIT_2026-11-10.md`.
- Existing native floating navigation and settings code was found in the current branch. Continue from those files; do not rebuild the lower panel from scratch.
- The current control center still exposes English "abysside"/"Aurelia" title/search strings. Convert all custom user-visible text to Arabic as part of the branding pass.
- The supplied CompactNavPlus plugin is a reference only. Prefer native Java UI, keep Telegram's native tab handlers, avoid dynamic DEX loading and repeated reflection scans.
- The existing launcher controller currently points to old Aurelia/Exteraless eye resources. Integrate the exact newly uploaded image before changing the default icon.
- Latest documentation commits on this branch: `53f9b6304a3cc19691554c9a0148804aaec3a9ca` (uploaded reference asset notes), `28a111064781d758ee9dd32672d4fe0451f6f787` (persistent state update), `1bc76afd29b31b8ba92b5f2702ec02e80f17a41b` (navigation/branding audit).


## Arabic control-center localization milestone (2026-11-10)

- Commit: `0d0d554135efc0d69b8713a96b670733efcccb83`.
- Updated `AureliaSettingsActivity.java`: visible title/search prefix now use the Arabic product name `عيون الهاوية`; existing control-center labels, appearance options, dialogs, privacy toggles, AyuGram rows, animation labels and explanatory copy were translated to Arabic.
- Preserved the existing settings behavior, preference keys, click handlers, and Telegram/AyuGram integrations; this milestone is localization only, not a claim that the three settings areas or hidden vault are complete.
- Not yet built or runtime-verified after this change. Next: add the distinct Extera and Abysside settings destinations, implement secure account vault/locks, reconcile composer work, integrate the exact uploaded eye artwork and run CI.
- User reiterates: implement the previously approved ideas and persist every meaningful step in GitHub. Never restart; update this file in the same milestone as source changes.


## User-requested session status protocol (2026-11-10)

At the end of every assistant update to the user, explicitly state one of:
1. **Можно продолжать работу** — no blocking operation; continue immediately.
2. **Пока нельзя продолжать изменения** — name the concrete blocker (for example, an active APK build or missing required input) and say what can still be done safely.

Do not use status 2 merely because a build is running if independent work is safe. A GitHub Actions build checks out a fixed commit, so later commits do not mutate the already-running build; however, avoid claiming that the running APK contains later commits. When a build is active, report its run URL and exact commit SHA. Once complete, record conclusion and artifact details. Continue safe independent audit/implementation work where possible.

Persistence rule reaffirmed: after every meaningful code, design, build, test, or decision milestone, update this file and relevant docs in GitHub. Include exact commit SHA, workflow run, artifact ID/link, and test outcome where available. Every future session must read this protocol before work.


## Full-context recovery audit — 2026-11-10 19:04 UTC

This section was added after a full GitHub branch/history review. It supersedes older contradictory README/status notes where they disagree with verified current state.

### Verified repository state
- Active branch: `abysside/exteragram-base`, head at audit time: `a5109670dd6808b994491bda284d41743f9148d4`.
- Other preserved branches: `aurelia/development` (head `6a56a251d71934772ec8697e841b841adfec9629`), `aurelia/chat-composer-foundation` (head `c1e75be0d2876d4ec7c2ef64a2457b85b5592927`), `aurelia/icons` (head `1367b207f607d6e970f9c08a3285c2e2dce0c88d`), `aurelia/quality` (head `843183235e2a5c3ee8c51a44aee9fc93aa769daa`), and `main` (head `d7add922dfb3806817432c85220708cb52759bfb`). Do not delete or overwrite these branches.
- Existing custom overlay files include `MainTabsUiHelper.java`, `AureliaChatSurface.java`, `AureliaSettingsActivity.java`, `AureliaAvatarGalleryActivity.java`, `LauncherIconController.java`, `AureliaStyle.java`, `AureliaPerformance.java`, and related drawable resources.
- Prior composer branch contains commits for a black-glass composer, guarded source patch, controls, compact layout, settings integration and performance policy. The current build applies `custom/apply_aurelia_patches.py`; reconcile branch changes and patch output before porting to avoid duplicate/conflicting edits.
- `aurelia/development` contains a substantial series of visual/settings commits, including graphite palette, shimmer, dialog outlines, eye style and settings rows. These are historical source work and need selective comparison; do not assume they are all present in current branch.

### Current workflow status at audit time
- Run `42850142203` is still `in_progress`, building commit `0d0d554135efc0d69b8713a96b670733efcccb83`: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42850142203
- It does NOT include documentation commits made after `0d0d554`.
- Previous run `42844693913` completed successfully for commit `d0b79fb5846cbaad049000a315098cf7dc21b33c`; it produced the debug artifact recorded earlier. This is not proof that the latest localization commit built.

### Important inconsistency found and correction required
- The current README still contains legacy Aurelia branding and states that the app package remains `com.exteraless.app`; it also describes the app label as Aurelia. These statements conflict with the user's desired Abysside identity and with earlier conversation claims about a repackaged `com.abysside.messenger` APK.
- The actual current APK manifest/package/application label have not yet been inspected. Do not claim the active workflow artifact has package ID `com.abysside.messenger` until verified. Decide package ID only after inspecting actual manifest, Firebase/push implications and install/update requirements.
- README must be corrected to distinguish the desired identity from what has actually been built and verified.

### User requirements recovered from prior conversations
- A usable installable result is the priority; user accepts a new signing key and clean install if the previous key cannot be recovered. Do not let update-signature continuity block delivery, but clearly warn that a new key means the APK cannot update an install signed by a different key.
- The user wants a standalone Abysside Telegram-derived client, based on ExteraGram 13.1.1 / compatible exteraless source, with AyuGram features including Ghost Mode, Account Cloak and original Abysside features. Presence of upstream code is not enough; audit and test feature behavior.
- Preserve the 10-account capacity found in upstream unless the user later changes that requirement.
- Separate app data/cache from the original client. Do not overwrite or mutate the original app.
- Three separate settings sections remain approved: AyuGram, Extera, Abysside.
- Hidden-account design: select one or multiple accounts to hide, hide all if desired, per-account lock and global lock, plus a dedicated Hidden Vault management experience with real authentication/credential handling.
- The user explicitly wants every meaningful code/design/build/test/decision/error/result saved in GitHub and wants this instruction itself preserved for future chats. This applies to each milestone, not just occasional summaries.
- Every assistant progress message must end with a clear status: either "Можно продолжать работу" or "Пока нельзя продолжать изменения" plus the concrete blocker. A running build alone does not block independent source work.

### Immediate next actions
1. Correct README's stale Aurelia/package statements; record the current package ID as unverified until APK manifest inspection.
2. Inspect and compare composer branch commits and current patch script; selectively port missing behavior without duplicating or destabilizing the current source.
3. Inspect the current Actions artifact (manifest, app label, package, ABIs, icon and signature) after the run completes.
4. Audit the existing settings activity and wire three separate settings destinations rather than simply translating one mixed settings page.
5. Audit account controller, login slot selection and existing AyuGram Ghost Mode APIs before implementing Hidden Vault.
6. Recover exact user-uploaded eye artwork and CompactNavPlus source from the originating chat attachments and commit immutable copies under `assets/branding/` and `assets/references/` when bytes are available.

### Session protocol reminder
At the beginning of every new chat, read `PROJECT_STATE.md`, README, `docs/UPLOADED_REFERENCE_ASSETS_2026-11-10.md`, `docs/NAVIGATION_AND_BRANDING_AUDIT_2026-11-10.md`, latest session log, branch heads and latest Actions runs. Then continue from the newest committed state. Never restart or infer missing implementation.


## Arabic-only UI correction milestone — 2026-11-10

A source audit found visible Russian/Latin text still present despite the Arabic-only requirement. Corrected these concrete user-facing strings:
- Extera settings entry now displays `عيون الهاوية` with Arabic subtitle `مركز التحكم بالمظهر والخصوصية` instead of lowercase English `abysside` and Russian text.
- Build workflow now sets Android `AppName` to `عيون الهاوية` instead of `abysside`.
- Patch script writes Arabic values for Extera and launcher app-name resources (`OpenExtera`, `NagramX`).
- Avatar gallery title, confirmation dialog, error messages and dialog buttons are now Arabic.

Commits:
- `820610cce915504417cec216871169f308057326` — patch script labels and Arabic settings entry.
- `a2eb096d9f9e19497306a0a8569a9fd4235f28f1` — workflow app label.
- `569e3c70d65bf5e456a1dea1d448a903d5fc646b` — avatar gallery Arabic UI; current branch head at the time of this note.

These edits are source changes only. They have not yet been confirmed by a successful post-change build or device runtime test. The app package ID and actual icon remain unverified. The original exact uploaded eye and CompactNavPlus binaries are still not in the Git tree.

### Latest Actions snapshot
42851163926 pending/null 569e3c70d65bf5e456a1dea1d448a903d5fc646b https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851163926
42851151531 completed/cancelled a2eb096d9f9e19497306a0a8569a9fd4235f28f1 https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851151531
42851145268 completed/cancelled 820610cce915504417cec216871169f308057326 https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851145268
42850142203 in_progress/null 0d0d554135efc0d69b8713a96b670733efcccb83 https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42850142203
42844693913 completed/success d0b79fb5846cbaad049000a315098cf7dc21b33c https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42844693913
42842753325 completed/failure 4672f08c34ff8dca9e6efa68b3cd02cd24383d5c https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42842753325
42664083530 completed/failure 4251c26eb8d90fbe0cf487e5d0a1dc3cd3c8d695 https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42664083530
42592784868 completed/failure 6a56a251d71934772ec8697e841b841adfec9629 https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42592784868

Next: check whether the three source/workflow pushes triggered redundant builds (workflow concurrency cancels prior builds on the same ref), keep only the latest meaningful build result, then reconcile composer work and implement the distinct settings destinations.


## Account-capacity and existing privacy API audit — 2026-11-10

### Ten-account capacity correction
- Pinned upstream `UserConfig.java` defines `MAX_ACCOUNT_COUNT = 10` and `MAX_INSTANCE_COUNT = 16`, but `getMaxAccountCount()` was returning only 3 (or 5 when a Premium account existed). This contradicted the saved product requirement to expose all ten account slots.
- Added a guarded patch to `custom/apply_aurelia_patches.py` that changes `getMaxAccountCount()` to return `MAX_ACCOUNT_COUNT`. It refuses to patch if the upstream method has unexpectedly changed.
- Commit: `e59c482d9aa74f5cae46bfa51c41aad91cbb307e`.
- This is not yet build-verified or device-tested. Check all account add/switch/login entry points and Premium upsell text after build; do not assume this single method proves every UI path exposes ten slots.

### Existing account privacy foundation found upstream
- `PasscodeHelper` already has per-account salted SHA-256 passcode hashes, `setHideAccount`, `isAccountHidden`, panic-code support, per-account passcode removal, and a helper to switch away from a hidden selected account.
- `NekoPasscodeSettingsActivity` already lists active accounts and, once the main passcode is enabled, allows per-account passcodes, hide-account toggles (only when that account has a passcode), panic settings and related controls.
- `UserConfig.getVisibleAccountsCount()` already excludes accounts for which `PasscodeHelper.isAccountHidden()` is true.
- This is useful existing behavior, not a completed Abysside Hidden Vault. The user requested a dedicated management experience, hide-one-or-many/all workflow, individual/global locks and real authentication. Inspect lifecycle/lock enforcement and account-switch surfaces before building on it. SHA-256 passcode storage alone is not proof that account data is encrypted at rest.

### Current Actions runs at time of note
- Run 42851352430: pending/pending; commit `e59c482d9aa74f5cae46bfa51c41aad91cbb307e`; https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851352430
- Run 42851163926: in_progress/pending; commit `569e3c70d65bf5e456a1dea1d448a903d5fc646b`; https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851163926
- Run 42851151531: completed/cancelled; commit `a2eb096d9f9e19497306a0a8569a9fd4235f28f1`; https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851151531
- Run 42851145268: completed/cancelled; commit `820610cce915504417cec216871169f308057326`; https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851145268
- Run 42850142203: completed/cancelled; commit `0d0d554135efc0d69b8713a96b670733efcccb83`; https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42850142203
- Run 42844693913: completed/success; commit `d0b79fb5846cbaad049000a315098cf7dc21b33c`; https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42844693913
- Run 42842753325: completed/failure; commit `4672f08c34ff8dca9e6efa68b3cd02cd24383d5c`; https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42842753325
- Run 42664083530: completed/failure; commit `4251c26eb8d90fbe0cf487e5d0a1dc3cd3c8d695`; https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42664083530
- Run 42592784868: completed/failure; commit `6a56a251d71934772ec8697e841b841adfec9629`; https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42592784868
- Run 42592784821: completed/success; commit `6a56a251d71934772ec8697e841b841adfec9629`; https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42592784821

Next: verify the newest build after the account-limit patch; inspect the full account add/switch UI and Neko passcode enforcement; design the Hidden Vault as a management layer over verified existing account security APIs rather than a cosmetic lock screen.


## Full ten-account flow patch — 2026-11-10

A wider audit showed that changing only `UserConfig.getMaxAccountCount()` was insufficient: several entry points separately enforced Premium-only account limits.

The guarded upstream patch script now also:
- Removes the Premium half-capacity subtraction from `DrawerAccountPickerView.freeAccountsForAdd()`.
- Removes the Premium-only limit branch from the drawer account add flow.
- Removes the Premium-only half-capacity subtraction and paywall branch from `LogoutActivity` account addition.
- Removes the same Premium-only limit logic from `MainTabsActivity` account addition.
- Removes the misleading Premium account upsell from `UserInfoActivity` account list while preserving its spacer.
- Leaves Premium checks for unrelated features (e.g. premium app icons / Lite Mode capabilities) untouched.

Commit: `1e2a1bacba5a6509089d0e945915162374cfd8a1`.

The patch is intentionally applied to the pinned upstream source during CI, so the original upstream source remains unchanged. This remains unverified until the new workflow completes and the resulting app is exercised. Test specifically: adding accounts 1–10, switching between all ten, logout/login, drawer picker counts, hidden account exclusion, and app restart. The user requested ten slots; this patch removes account-count paywalls but does not unlock unrelated Premium entitlements.

### Composer branch reconciliation result
GitHub compare reports the current development line is 224 commits ahead of `aurelia/chat-composer-foundation` and 0 commits behind. Thus the prior composer foundation is already in the current branch's ancestry; do not cherry-pick it again. Current `AureliaChatSurface.java` is a later evolved version with blur-root selection, lifecycle-bound blur stroke, glass header and dialog outlines. The remaining task is source/build/runtime validation, not blindly porting the old composer branch.

### Latest Actions snapshot
- 42851609187: in_progress/pending — `1e2a1bacba5a6509089d0e945915162374cfd8a1` — https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851609187
- 42851352430: completed/failure — `e59c482d9aa74f5cae46bfa51c41aad91cbb307e` — https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851352430
- 42851163926: completed/cancelled — `569e3c70d65bf5e456a1dea1d448a903d5fc646b` — https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851163926
- 42851151531: completed/cancelled — `a2eb096d9f9e19497306a0a8569a9fd4235f28f1` — https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851151531
- 42851145268: completed/cancelled — `820610cce915504417cec216871169f308057326` — https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851145268
- 42850142203: completed/cancelled — `0d0d554135efc0d69b8713a96b670733efcccb83` — https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42850142203
- 42844693913: completed/success — `d0b79fb5846cbaad049000a315098cf7dc21b33c` — https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42844693913
- 42842753325: completed/failure — `4672f08c34ff8dca9e6efa68b3cd02cd24383d5c` — https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42842753325


## Build-patch failure and Arabic resource correction — 2026-11-10

### Failure found from Actions logs
- Run `42851352430` (commit `e59c482d9aa74f5cae46bfa51c41aad91cbb307e`) passed Python syntax validation, then stopped in the patch application step before Gradle setup.
- Exact cause: the patch script expected upstream `OpenExtera=exteraless`, but `custom/overlay` had already replaced that resource with `abysside`; the script's guarded resource check therefore aborted. This was a patch-script/overlay mismatch, not a Java compilation error.
- Run: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851352430

### Fix committed
- Updated `custom/overlay/.../values/strings_oe.xml` so `OpenExtera` and `AppIconExteraless` are the Arabic product name.
- Updated `custom/overlay/.../values/strings_nax.xml` so `NagramX` is Arabic.
- Updated the Russian-locale resource's Abysside icon name to Arabic as well.
- Updated the patch script's expected launcher label to Arabic, making the check idempotent with the overlay-provided resource.
- Commits: `4881b5a2732ebe63031e357d938633b6314a872c`, `59e72272632bd294f0d199e39609625737bcdf3d`, `4bdfbb578fd5af879790dcfad2f32f97b08edcda`, `d7886d5d21e3576a0b82dfe7bc4500a6eb6ace6f`.

### Build status after fix
- Latest branch head at this note: `d7886d5d21e3576a0b82dfe7bc4500a6eb6ace6f`.
- Actions run `42851832434` is queued/pending for this head: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42851832434
- Another earlier queued run `42851826799` targets `4bdfbb578fd5af879790dcfad2f32f97b08edcda`; workflow concurrency should cancel superseded same-branch runs. Do not call either a successful build until completed.

No feature is marked complete from this patch attempt. Next verify that the Arabic resource guard now passes, then continue with the three-section settings hub and authenticated Hidden Vault.


## Three client settings cards confirmed and Arabic branding pass — 2026-11-10

The full main SettingsActivity source confirms that the three requested sections were already present as distinct cards; do not create duplicate settings pages or replace this architecture:
- Card ID `102`: AyuGram (Arabic label `أيوغرام`) → `OpenExteraAyuMomentsActivity`, which is the actual AyuGram settings page (Ghost Mode, deleted/edited message history, regex filters, database export/import and related controls).
- Card ID `-1`: Extera (Arabic label `إكستيرا`) → `OpenExteraSettingsActivity`.
- Card ID `103`: Abysside → `AureliaSettingsActivity` (internal class name retained for compatibility).

Corrected the visible card titles/descriptions:
- AyuGram description is now Arabic: `وضع الشبح وسجل الرسائل المحذوفة والتعديلات والفلاتر`.
- Extera card label is now Arabic `إكستيرا`; its description resource `OpenExteraInfo` is Arabic in both default and Russian locale resource files.
- Former visible title `Aurelia` is now `عيون الهاوية`, with an Arabic description.
- Removed the final Russian error message found in the avatar gallery.

Commits:
- `44b3272b8a6514c736939025b07345ae333a48c0` — three settings cards localized and Abysside card renamed.
- `e51488b6007e87abcd4b205d765e3ec2e8833511` — Arabic Extera description in default resources.
- `e71c4f45fbad1398794615dd995386b5bea2e54e` — Arabic Extera description in Russian-locale resources.
- `043abcf7157670248213f6967063c9cc3e14f9d1` — final avatar gallery Russian string removed; current source head at audit time.

The three-section structure is source-confirmed, but build/runtime verification remains pending. Do not mark the sections fully tested until the active build passes and screens are exercised.

### Latest build after resource corrections
- Run `42852094746` is in progress for commit `043abcf7157670248213f6967063c9cc3e14f9d1`: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42852094746
- Earlier runs for intermediate commits were cancelled by workflow concurrency. The previous patch failure was specifically the resource guard mismatch documented above.

Next: verify patch application and build; then work on Hidden Vault UI/security, exact launcher eye artwork integration, and real-device behavior.


## User reference assets recovered and launcher eye integrated — 2026-11-10

### Original attachments recovered from the user's Library
The two prior attachments are now directly accessible again by stable Library IDs; a future chat must use these IDs rather than asking the user to upload again:
- Obsidian eye: `file_0000000062908212a06eb3fb4c1919cb`, original PNG 1,704,385 bytes, SHA-256 `222b5d95a7fe0df7d836d5b07d33e2abb41582df2f7ae8cdeb8550b8e1490368`.
- CompactNavPlus 1.0.7 plugin: `file_00000000b4ac824384646f0840bd22fb`, Python source 82,583 bytes, SHA-256 `8d33b5c953d614ff5809d69c36d0942b3c531f80dab23b4952dfd543e184c82c`.

### Exact eye image integration
- Derived a 512×512 WebP from the exact supplied eye image (center square crop; no generated substitute), 22,456 bytes, SHA-256 `b19a7ea8b7bcc0675d710ecb03727456ac84d98a21f12923157767bb4d69a7bb`.
- Added it as `custom/overlay/TMessagesProj/src/main/res/drawable-nodpi/abysside_obsidian_eye.webp`.
- Replaced the existing adaptive launcher foreground drawable with a bitmap reference to this image. Existing dark background remains.
- Integration commit: `bc7351db9657502101bc5170b245759e8f919d13`.
- Asset manifests: `assets/branding/README.md` and `assets/references/CompactNavPlus.md`.

### CompactNavPlus analysis
- The plugin adds Saved, Archive and Plugins buttons; optional search; hide-label/search options; pearl/rainbow palettes; shimmer; and status/cleanup behavior.
- It embeds a DEX module and loads it via `InMemoryDexClassLoader`, then hooks ExteraGram-specific views. Do not bundle or execute this Python/DEX plugin in the app. Reimplement the useful behavior natively using the existing `MainTabsUiHelper`, `MainTabsLayout`, and `AureliaChatSurface` code.
- Plugin reference and hash are recorded in `assets/references/CompactNavPlus.md`; original source remains in Library under the ID above.

### Latest workflow status
- Run `42852760097` is pending for the launcher icon integration commit `bc7351db9657502101bc5170b245759e8f919d13`: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42852760097
- Run `42852094746` is still running for the previous source head `043abcf7157670248213f6967063c9cc3e14f9d1`; newer same-branch run should supersede/cancel it. Neither run is yet a successful verification of the new icon.

Next: verify the latest build compiles the bitmap adaptive icon and Arabic resources; then inspect APK manifest/package/icon and move on to Hidden Vault UI and native bottom navigation refinements.


## Hidden Vault first functional entry point — 2026-11-10

Added a dedicated Arabic-branded entry to the Abysside privacy section:
- `AureliaSettingsActivity` now contains a clickable card `خزنة الحسابات المخفية` with subtitle `إدارة الحسابات وأقفالها`.
- The card opens new `AbyssideHiddenVaultActivity`, which subclasses the upstream `NekoPasscodeSettingsActivity` and changes the title to Arabic `خزنة الحسابات المخفية`.
- This deliberately reuses verified upstream security/account APIs rather than drawing a decorative lock screen: the underlying screen lists active accounts, supports per-account passcode setup/removal, hide/unhide when a per-account passcode exists, panic-code controls, and global passcode prerequisite. Hidden accounts are excluded from the visible account count.
- The page is gated by the existing app-wide passcode; if no global passcode exists, the upstream activity directs the user to enable one. This is real passcode handling, not a cosmetic lock.
- Files/commits: `AbyssideHiddenVaultActivity.java` at commit `8f8b3c22d1442538844f401bcef8b50deaff785c`; settings card commit `4e419e22b943a10271df0f9de868a76190a36766`; verified icon resource follow-up commit `bf6ad67b751271d2050be57ed2b99cadbd577fb0`.

Limitations still to implement: a custom account-management layout, hide-all/unhide-all flow with safeguards, a dedicated global-lock shortcut, Arabic localization of the inherited passcode controls, and device-level verification. Do not call the full Hidden Vault complete yet. The inherited account passcodes are salted SHA-256 checks; they gate account access but do not encrypt account data at rest.

### Latest build
- Run `42853155522` is in progress for `bf6ad67b751271d2050be57ed2b99cadbd577fb0`: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42853155522
- This is the first build including the launcher image and Hidden Vault entry/activity together. Wait for its result before claiming compilation success.


## Native CompactNavPlus-inspired quick actions — 2026-11-10

Implemented the first native version of the useful CompactNavPlus behavior without loading its Python plugin or embedded DEX:
- `MainTabsUiHelper` now adds optional circular quick-action buttons above the existing floating bottom capsule: Saved Messages, Archive, Plugins.
- Defaults match the reference plugin: Saved and Plugins enabled; Archive disabled.
- Actions open native Telegram-derived screens: Saved Messages via `ChatActivity(user_id=current user)`, Archive via `DialogsActivity(folderId=1)`, and ExteraGram's native `PluginsActivity`.
- Buttons use the existing graphite-glass fill, outline, icon tint, elevation and optional shimmer. Shimmer respects the existing reduced-motion, low-RAM and battery-saver policy.
- Unlike the reference plugin, the native implementation does not poll the view tree every 500 ms or use a pre-draw listener every frame. It attaches once to the existing tabs wrapper and updates positions on layout changes; buttons move with the wrapper's own visibility/translation.
- Added Arabic controls in Abysside settings to show/hide Saved, Archive and Plugins and enable/disable the buttons' shimmer border.
- Buttons appear only in the existing floating/iOS capsule mode, so standard/Material navigation is not altered.

Source commits:
- `25ad03262544463c0ea05ce8222fd9ec3636850b` — native quick-action controller.
- `b504e9fa6c9397eac00b92bcd3ac1b3b29823293` — use verified interpolator.
- `ecc52d6e70465ba100f71d8664c47c2a84d6d6b9` — Arabic quick-action settings controls.
- `c2911524080e144570e6d5d1b657a3f92f4aa87a` — import shared performance policy; current code head at this milestone.

Not yet verified: compilation, runtime positioning across device sizes/navigation insets, button click navigation, lifecycle cleanup, and performance impact. Do not mark this feature complete until CI passes and it is exercised on a device/emulator.

### Current build
- Run `42854028977` is pending for commit `c2911524080e144570e6d5d1b657a3f92f4aa87a`: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42854028977
- Older builds were cancelled by same-branch concurrency as newer commits arrived.

Next: check CI patch application/Java compile. If compile fails, fix from exact compiler output. Then inspect artifact package/app label/icon/signature and continue the Hidden Vault custom UI and hide-all safeguards.


## Hidden Vault safety controls and global-lock shortcut — 2026-11-10

Expanded the Abysside privacy section:
- Added `قفل التطبيق العام` shortcut to the existing Telegram Privacy Settings screen so the user can configure the global app passcode.
- Added `إخفاء جميع الحسابات`: checks every active account first and refuses to hide all if any account lacks its own passcode; it directs the user to the Hidden Vault to configure per-account codes. If every active account is protected, it marks them hidden and asks the account system to switch to a visible account when one exists.
- Added `إظهار جميع الحسابات`: clears hidden flags across all ten slots and refreshes account UI.
- These controls use upstream `PasscodeHelper` APIs and `NotificationCenter.mainUserInfoChanged`; no new passcode algorithm or plaintext credential storage was added.
- Icons use verified resources already present in the project.
- Commits: `df1c5038a55494fd32e9f66784725e600670d257` (actions), `df99ad90d6876e1b587e9ff9aa7cf6bcd11c3b05` (verified icons; current source head at this note).

Safety note: if every account is hidden, the currently selected account remains available as the in-app recovery route; device testing is still required to verify startup/account-switch behavior. The full Hidden Vault remains an incremental first pass, not complete encryption-at-rest.

### Current CI
- Run `42854358059` is in progress for `df99ad90d6876e1b587e9ff9aa7cf6bcd11c3b05`: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42854358059
- It is currently in checkout; patch validation and Java compilation have not yet run.


## Plugin startup delay investigation and first optimization — 2026-11-10

Recovered user-reported performance issue: with many installed Extragram plugins, the normal interface appears first and plugin effects apply roughly five seconds later. This must be improved; it is not a cosmetic request.

### Verified upstream cause
- `PluginsController.init()` starts Chaquopy/Python asynchronously from `ApplicationLoader.onCreate`, then calls `rescanAndLoadEnabled()` after the interpreter starts.
- `rescanAndLoadEnabled()` rescans plugin metadata and synchronously invokes `loadPluginInternal()` for every enabled plugin in one sequential loop on the plugin-engine executor. Each plugin import and `on_plugin_load` can add latency.
- The Python engine already logs interpreter startup time; plugin loading previously had no per-plugin startup timing, so there was no way to identify the slow plugins.
- Metadata has a persisted cache keyed by path/size/mtime; do not remove it. The user-visible delay is primarily after Python startup while enabled plugins initialize.

### Implemented in guarded build patch
- Replaced arbitrary startup iteration with a deterministic UI-first order: plugins declaring `ui` or `native` permissions, or whose identity indicates theme/appearance/navigation/bottom/tabs/glass/style/animation/UI, are prioritized.
- Preserved dependency ordering by walking each plugin's declared `requires` dependencies before the dependent plugin.
- Added per-plugin startup timing and aggregate scan/load/total timing to FileLog. No enabled plugin is disabled or skipped.
- This is an optimization and diagnostic first pass. It does not yet prove that the five-second delay is eliminated; timing logs must be checked after a real cold launch.
- Source patch is in `custom/apply_aurelia_patches.py`, commit `eb2b1a76dd4fe2cb3b1409ce9a17ec349fa08396`.

### Current CI
- Run `42854832654` is in progress for commit `eb2b1a76dd4fe2cb3b1409ce9a17ec349fa08396`: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42854832654
- At the time of this entry it is still checking out pinned source; patch validation and Gradle have not run.

Next: verify patch applies and compiles; then capture plugin startup timings on a cold launch. If UI plugins still take too long, move Abysside's own appearance/navigation effects fully native (already underway) and consider an explicit user-configurable critical-plugin list rather than blindly loading everything first.


## Standalone application ID migration — 2026-11-10

The user-approved package ID from prior project decisions is `com.abysside.messenger`. The pinned ExteraGram source used `APP_PACKAGE=com.exteraless.app`; changing only the Gradle property would have left account-authenticator, contacts sync/MIME types, shortcuts, auth-menu intents and Firebase package metadata inconsistent.

Updated the workflow override step to:
- Set `APP_PACKAGE=com.abysside.messenger` and assert the property exists.
- Copy the custom overlay.
- Replace `com.exteraless.app` with `com.abysside.messenger` in `google-services.json`, `auth.xml`, `contacts.xml`, `sync_contacts.xml`, `shortcuts.xml`, `auth_menu.xml` and the main manifest.
- Restore `com.exteraless.app.mediabridge` in the manifest so the separately installed upstream media-bridge companion remains addressable.
- Keep the Arabic app label `عيون الهاوية`.

Workflow commit: `ce6ebcac04c35baca0fbf249c97a2a7088a261ee`.

Important runtime caveat: the inherited `google-services.json` still contains the upstream Firebase project/app identifiers; only its package-name match is rewritten for the build. FCM push registration/delivery for `com.abysside.messenger` is not verified and may require a Firebase app registration/config for the Abysside package. Do not claim notifications work until tested. The previous APK `Abysside-13.1.1.apk` was not found in the current Library search, so its signing certificate cannot be compared; a clean install may be required if the signing key differs.

The workflow step was re-read after commit and its shell/YAML block is now structurally intact. Latest build must still verify this package migration.


## Android workflow repair and package verification — 2026-11-10

The previous workflow file had accumulated duplicated trailing shell content after an earlier partial replacement. GitHub created failure runs with zero jobs; these were workflow-definition failures, not Gradle/Java failures. Reconstructed the entire workflow file cleanly and re-read the full content; it now contains exactly one upload step and one source-patch step.

The corrected workflow now:
- Builds with `APP_PACKAGE=com.abysside.messenger`.
- Updates package-scoped Firebase JSON, account authenticator, contacts MIME types/sync adapter, shortcuts, auth-menu intents and manifest MIME types; preserves `com.exteraless.app.mediabridge` as a separate companion package.
- Sets Arabic launcher label `عيون الهاوية`.
- Renames workflow/artifact branding to Abysside.
- Adds a post-build `aapt dump badging` assertion for package `com.abysside.messenger` and label `عيون الهاوية`, plus APK SHA-256.

Workflow repair commit: `f5f7e9bc3e69e76f713c714a6075ef8ecce3ced3`.

Latest run: `42855681923` is in progress for that commit; at last check it had completed job setup and project checkout and was still cloning pinned upstream source. https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42855681923

The zero-job failure runs `42855142347`, `42855371690`, `42855502503`, `42855511580`, `42855518662` are superseded; do not interpret them as Java compile failures. The workflow repair must be verified by the active run.


## Startup-patch CI failure isolated and corrected — 2026-11-10

Run `42855681923` reached the source patch stage but stopped before Gradle. The failure was not a Java compiler error: `custom/apply_aurelia_patches.py` already contained an older startup-timing patch for `PluginsController.rescanAndLoadEnabled()` with a stale indentation anchor. The newly added UI-first patch had correctly changed the method first, so the later duplicate patch then failed its anchor check.

Corrective action:
- Removed the obsolete duplicate `old_rescan_load/new_rescan_load` patch block.
- Kept the separate native-hook initialization and Python loader import timers.
- Retained one consolidated plugin-startup patch earlier in the script: per-plugin and aggregate timing, UI/native-first ordering, deterministic tie-break, and declared dependency-first traversal.
- Renamed the diagnostic log prefix from AureliaStartup to AbyssideStartup.
- Re-read the script; only one actual startup-loop replacement is applied to the upstream controller.

Fix commit: `0a3d5532ffa8a39b78b7e091149eef5d6b9488bb`.

New run `42856269952` is in progress for this commit: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42856269952. It must pass Python patch validation before any Java/Gradle result can be assessed.


## Arabic section branding corrected across all three settings areas — 2026-11-10

A source audit found that some section labels were still English and the `OpenExtera` resource had previously been incorrectly set to the Abysside name. Corrected the distinction:
- AyuGram section: `أيوغرام`.
- Extera section: `إكستيرا` (also its settings-page title; it is not the app name).
- Abysside section and launcher app name: `عيون الهاوية`.
- Abysside settings card subtitle: `مركز التحكم في الواجهة`.
- Translated the visible Extera settings category names and icon-picker names into Arabic in both default and Russian-locale resource files, so the RU locale no longer overrides those custom names with Russian/English.
- Translated AyuGram section info and the custom app-icon labels/descriptions.

Commits: `30d33287c1d1dc70e9503f7cab62ee4c93fd5e64` (default resources), `af778e88b725da6013d28256fd3c4118d604a8db` (Russian-locale resources), `2a95cb1dc6f8e55437200bd0187dd7f992d5a6f1` (patch script / Abysside card title).

Current CI run `42856617648` is building commit `2a95cb1dc6f8e55437200bd0187dd7f992d5a6f1`: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42856617648. It is still in upstream checkout; resource merge and Java compile remain unverified.


## Final Arabic pass for visible AyuGram controls — 2026-11-10

Translated the remaining visible AyuGram-specific actions in `strings_nax.xml`:
- Deleted-message forwarding restriction.
- Export database, import database, and import confirmation/restart warning.

The custom brand/section labels are now Arabic in both default and Russian locale resources: `أيوغرام`, `إكستيرا`, `عيون الهاوية`. The Extera settings title is `إكستيرا`; the app and Abysside settings title remain `عيون الهاوية`.

Commit: `9376bbde33c971924d2bf6dc9f3fcf70ad2cfb1b`.
Latest build run `42856816387` is pending for this commit: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42856816387. Previous run `42856617648` is superseded by the newer same-branch run.


## Canonical docs/ handoff files (2026-11-10)

The user explicitly requires three canonical files and that every future chat reads them first:
- `docs/PROJECT.md` — product goal, structure, confirmed requirements, decisions, source references and working rules.
- `docs/STATUS.md` — verified completed/in-progress/blocked work, latest CI failure and next actions.
- `docs/CHANGELOG.md` — chronological project decisions, code changes, user requests, failures, fixes, builds and tests.

Read order for every new chat: these three files first, then this `PROJECT_STATE.md`, README, referenced docs/assets and current branch/Actions. After each milestone update STATUS and CHANGELOG; update PROJECT and this file when requirements/architecture/handoff rules change. Preserve user ideas, corrections, prohibitions, exact important wording, uploaded file references and image metadata. When a file changes, provide the complete updated file content and repository path/link to the user.

Initial docs commits:
- `docs/PROJECT.md`: `45881b15bc9b234c9b963002922c0923bbcdcae9`
- `docs/STATUS.md`: `1380b7f59c2cd08760fca96f1ddd36cd0efbb936`
- `docs/CHANGELOG.md`: `84a18dd958b3ebef7190668ed8bb4a38d91416e7`

Latest CI remains failed on three unresolved `R.drawable` references in `MainTabsUiHelper.java`; see `docs/STATUS.md`. Do not claim a current APK artifact exists.


## User-approved feature roadmap and documentation sync — 2026-11-10

The user clarified that GitHub file persistence is the most important workflow requirement; the primary product goal is a working APK, while source code, resources, current technical information and detailed project records must be maintained in parallel in organized folders. The user's wording and all eight new feature directions are preserved in docs/features/FEATURES_AND_ROADMAP_2026-11-10.md.

New requirements: selectable launcher disguise (example: calculator icon/name); own Abysside theme/interface; privacy journal for hidden/saved-deleted/read-without-receipt events; one-tap plugin profiles (Work/Privacy/Minimum/custom); dedicated Abysside plugin recommendations section from the user's channel; per-chat privacy rules (Ghost vs normal); glass transparency/glow/outline color controls (silver/blue/purple); customizable six-button bottom navigation (selection/order/size/hide-on-scroll). None of these are claimed complete. Privacy journal must distinguish verified client events from estimates/unknown server-side facts; launcher disguise must not claim system-wide invisibility.

Compile fix: commit 2ceb3c5018cfd748b1d1358e282975917f91b8ca updated custom/overlay/TMessagesProj/src/main/java/app/exteraless/appearance/MainTabsUiHelper.java with org.telegram.messenger.R import and verified upstream drawable IDs msg_saved_solar, msg_archive_solar, msg_plugins_solar. CI run 42862500897 is in progress; no APK is confirmed yet.


## Session handoff — 2026-11-10 20:30 +03:00 (latest verified state)

This section supersedes earlier stale status statements in this file where they conflict with the canonical `docs/STATUS.md`.

- Current branch HEAD before this handoff update: `42dedce4848bfe3d95fe54c1365fc10d0cd2f4fd`.
- Successful ARM64 Debug APK run #188: `42862500897`, source commit `2ceb3c5018cfd748b1d1358e282975917f91b8ca`, artifact `abysside-debug-arm64-v8a`, ID `13785758507`, 105,025,182 bytes, expires 2026-11-24. APK SHA-256: `09653697ad1efc34eb500c34a184f283dfa4d3ec3d3cc62d8e2f48ab5bb83821`. Build, APK identity assertion and upload succeeded. Device installation/runtime is unverified.
- Confirmed APK package: `com.abysside.messenger`; default launcher label: `عيون الهاوية`; versionCode 1261, versionName 13.1.1.
- Audit found other localized launcher labels still displayed `Nagram X`. Workflow was amended to rewrite `AppName` and `NagramX` in all `values*/strings.xml` files and assert Arabic label/no old brand. Fix commits: `f34e679d28e047e4b9580a346a67c56ab15f571d`, then regex correction `42dedce4848bfe3d95fe54c1365fc10d0cd2f4fd`. Latest run `42865984996` was pending at handoff; check it before further changes.
- Current native navigation has a floating capsule and three quick actions; six customizable slots/order/size/hide-on-scroll remain unimplemented.
- Current `AbyssideHiddenVaultActivity` is a thin Arabic-title wrapper around upstream passcode settings; do not describe a complete standalone Vault or verified account-lock protection yet.
- Composer branch `aurelia/chat-composer-foundation` is an ancestor of the current branch (304 commits behind, zero ahead). Current `AureliaChatSurface.java` contains native glass composer/header logic; audit current integration and test rather than cherry-picking the old branch.
- Exact original eye PNG is present in Library and materialized at `/mnt/data/files/Готический глаз в треснувшем обсидиане.png`; not yet uploaded as a binary to GitHub. Existing `abysside_obsidian_eye.webp` is a derivative, not the original source.
- The original CompactNavPlus plugin and latest live app screenshot were not located by exact Library search in this session. Do not treat older generated concept images as the current app screenshot.
- Preserve every new idea, file, technical finding, decision, commit, build and test in GitHub. At the end of every user-facing message, explicitly state whether work can continue or the exact blocker. A running build does not block independent safe work.


## Session handoff — 2026-11-10 20:45 +03:00

- Read and reconciled the prior project history, current GitHub tree, historical branches, Library attachments, previous APKs, plugin source, navigation ZIPs and screenshots. Continue from `fanatzrya-hash/stoppedtg`, branch `abysside/exteragram-base`; never recreate the app.
- Locale launcher-label fix passed CI run `42865984996`: all reported locale labels now equal `عيون الهاوية`, package `com.abysside.messenger`, versionCode 1261, versionName 13.1.1. Artifact ID `13786953985`, Debug ARM64, 105,025,296 bytes, expires 2026-11-24.
- Exact selected icon is the second row, third column of `1000053938(2).png` (Library ID `file_0000000069b481f4bb756531402eb2fc`). Replaced the existing WebP resource with a derivative of that exact tile, SHA-256 `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`, commit `36b77bad6a90f66ba9748dc7bd7438e301397683`. The separate `Готический глаз в треснувшем обсидиане.png` is a different design and remains a separate reference.
- Added six-tab order storage/validation, MainTabsActivity wiring, and an Arabic reorder dialog. Current code reorders the six existing tabs only; it does not yet let users choose an arbitrary action pool or size per button. Relevant commits: `622c05a3f698a4fab7e8a474cae3503bffa014ef`, `0787dc39ffced8e9d4f32964e547df9c06944b77`, `147dc62e7ff3d690f2fffa74f8a5b10a3feb2b1f`, `bd23697d8b00fff888be21f50bf8497cc2567519`.
- Current CI run for combined reorder + icon: `42868731335`, head `36b77bad6a90f66ba9748dc7bd7438e301397683`, in progress at handoff. Verify it before claiming compilation success.
- Exact CompactNavPlus source has been committed at `assets/references/CompactNavPlus_Standalone_1.0.7.plugin` (commit `7190fb757de7a90c6f00f8068cb623fd930a8084`). Five historical seven-action panel ZIPs and two previous APKs were recovered from Library and catalogued in `assets/references/LEGACY_PANEL_ARCHIVES.md` and `assets/references/PRIOR_APK_ARTIFACTS.md`. Previous APKs have different signing certificates; binaries remain in Library.
- User-facing UI must be Arabic. The current navigation and settings remain native; do not add CompactNavPlus dynamic DEX loading. Hidden Vault and full account-lock UX are not yet complete.
- Continue by checking run `42868731335`, then implement six-action selection and per-button size, verify hide-on-scroll, Hidden Vault, and device runtime. Save every meaningful change/idea/file/build/test/blocker in GitHub; at the end of every response state whether work can continue or the exact blocker.


## Security/Vault audit — 2026-11-10 20:50 +03:00

- Inspected pinned upstream `PasscodeHelper.java` and `NekoPasscodeSettingsActivity.java`. Upstream supports per-account passcode setup/edit/remove, hide toggle, panic-code option and app-wide passcode prerequisite.
- `AureliaSettingsActivity.hideAllAccounts()` checks that every activated account has its own passcode, then hides all and calls `switchToVisibleAccount`; `showAllAccounts()` clears hide flags. Device behavior is not yet verified.
- `AbyssideHiddenVaultActivity` is currently only an Arabic-title wrapper around upstream passcode settings, not a custom Vault UI.
- Per-account passcode hash construction is salted SHA-256 in SharedPreferences; it is not memory-hard and does not encrypt account DB/cache/backups at rest. Do not claim an encrypted vault.
- Detailed audit and implementation checklist: `docs/SECURITY_AND_VAULT_AUDIT.md`.


## Plugin startup audit — 2026-11-10 20:55 +03:00

- Confirmed pinned upstream `PluginsController.init/rescanAndLoadEnabled/loadPluginInternal` and `PythonPluginsEngine.ensureStarted/loadPlugin` flow. Python engine uses a single-thread `plugins-engine` executor and loads enabled plugins synchronously one-by-one after startup.
- Existing Abysside patch already prioritizes UI/native plugins, preserves declared dependency order and logs per-plugin plus total startup duration. This is not parallel loading and not yet a proven 5-second fix.
- Do not parallelize Python module imports/hook registration without a thread-safety audit. Need cold-start device logs from the user's actual plugin set to identify slow plugins.
- Full audit: `docs/PLUGIN_STARTUP_AUDIT.md`.


## Session handoff — 2026-11-10 21:20 +03:00

- User restated the canonical layout: repository `fanatzrya-hash/stoppedtg`, branch `abysside/exteragram-base`; documents under `docs/`; implementation under `custom/overlay/`; guarded patcher `custom/apply_aurelia_patches.py`; Android build `.github/workflows/build-android.yml`; visual assets in `assets/branding/` and `assets/references/`.
- User requires every project-relevant photo/file/archive/APK and each meaningful implementation step to be catalogued and saved in GitHub. Preserve original uploads unchanged; inventory their IDs, names, sizes/dimensions, hashes where available, purpose, derived outputs and locations. Do not invent a sandbox/GitHub file path or claim a binary is committed if it only remains in Library.
- Read all canonical project docs and audits. Current branch HEAD before this handoff update: `bc468dcde68fe930b46b891ec92170cef36d39e8`.
- Newly confirmed CI result: run [42868731335](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335) is **SUCCESS**; build, APK identity verification and artifact upload all passed. Artifact `abysside-debug-arm64-v8a`, ID `13789790888`, size 105,031,694 bytes, expiry 2026-11-24 17:59:02 UTC. It is Debug ARM64, not Release. No real-device installation/runtime test has been confirmed.
- Continue from the current code; do not recreate it. Next: inspect the produced APK's exact icon/resources and manifest if downloadable, then validate tab reorder on device when possible; implement arbitrary bottom-bar action selection and per-button sizing; build the custom Arabic Hidden Vault UI on verified upstream passcode APIs; profile cold-start plugin timing with actual device logs.
- For every significant step append to `docs/CHANGELOG.md`, refresh `docs/STATUS.md`, and append this handoff. Update `docs/PROJECT.md` only when requirements/architecture change. Update README's links/status when needed.


## CI completion and persistence reminder — 2026-11-10 21:25 +03:00

- Run [42868731335](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335) is confirmed **SUCCESS**. Build, APK identity check and artifact upload all passed. Artifact `abysside-debug-arm64-v8a`, ID `13789790888`, 105,031,694 bytes, expires 2026-11-24 17:59:02 UTC. Debug ARM64 only; device install/runtime remains unverified.
- Corrected stale STATUS statement that had left the combined build marked in progress.
- Mandatory reminder: GitHub is the project memory. Catalog every new photo/file/archive/APK/reference and meaningful code change; preserve originals; record IDs, dimensions/size, SHA-256 where possible, purpose, derived relationship, storage location, commit, CI and verification. Before future work read all canonical docs and inspect branch/Actions. Never recreate the app because chat context was lost.

## APK artifact downloaded and inspected — 2026-11-10

- Continue on `abysside/exteragram-base`; previous confirmed code/documentation HEAD before this documentation batch was `5a1a7bfcfdd7676bbb93860005030df2d7773368`.
- Downloaded GitHub Actions artifact `13789790888` from run `42868731335` (source commit `36b77bad6a90f66ba9748dc7bd7438e301397683`). GitHub artifact size 105,031,694 bytes; SHA-256 `5fc4ec57ca1b9b0cc01cbbda2684bf0499c0a090e5fb0c6c3e43e8b8438c474b`, independently confirmed after download.
- ZIP contains `exteraless-v13.1.1(1261)-debug.apk`, 112,911,794 bytes, SHA-256 `7a77c8669556e3c5d4ee3824e732274442076b07af591736f6ea61c2c5126975`. Only `arm64-v8a` native libraries were found: ARM64 Debug, not Release/universal.
- Extracted `res/drawable-nodpi-v4/abysside_obsidian_eye.webp` SHA-256 exactly matches the chosen committed icon derivative `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`. Resource inclusion is confirmed; launcher masking/rendering on device is not.
- CI identity assertions passed; this inspection did not independently decode binary AndroidManifest.xml. Earlier run `42865984996` verified package `com.abysside.messenger`, versionCode 1261, versionName 13.1.1 and Arabic launcher labels.
- Raw string scan found legacy `Nagram X` text in some localized/channel-related embedded strings. This is not enough to conclude the launcher label is wrong; conduct a targeted resource/visibility audit before claiming all old visible strings are gone.
- Physical-device install, first launch, adaptive icon display, tab order persistence/navigation and hide-on-scroll remain unverified. ZIP/APK remain in GitHub Actions artifact storage; not committed to Git due to size. Temporary local ZIP path is not durable.
- Detailed report: `assets/references/BUILD_ARTIFACT_13789790888.md`. STATUS, CHANGELOG and asset inventory were updated in this documentation batch.
- Immediate next steps: targeted legacy-string audit; install/test on a device; then implement arbitrary six-action selection and per-button sizing. Continue Hidden Vault only using audited upstream passcode APIs; never describe it as encrypted local storage.

## Bottom navigation action-selection audit — 2026-11-10

- Re-read current `MainTabsUiHelper.java`, `AureliaSettingsActivity.java` and the guarded patch that inserts saved order into upstream `MainTabsActivity`.
- Confirmed current six-slot order is a permutation of six native tab constants only: Chats, Feed, Contacts, Settings, Calls, Profile. Preference key: `aurelia_ui/nav_tab_order`; validation only accepts six unique integers 0..5.
- Saved Messages, Archive and Plugins are separate 42dp quick-action bubbles above the capsule, not native six-slot items. They open `ChatActivity` with the selected account's own user ID, `DialogsActivity(folderId=1)` and `PluginsActivity` respectively. They are currently shown only in the iOS/floating navigation path.
- Therefore do not put action IDs 6..8 into `nav_tab_order`: the current validation and `displayOrder[tabSlot]` would reject or index outside the six native tabs. A mixed six-slot design requires stable action IDs, a native item factory/dispatcher in upstream `MainTabsActivity`, a migration from old six-index order, duplicate handling and hiding a matching floating quick bubble.
- Detailed audit and staged plan: `docs/NAVIGATION_ACTIONS_AUDIT.md`. No navigation code was changed in this audit step; arbitrary action selection and per-button sizing remain unimplemented.
- Suggested implementation constraints: preserve icon-only appearance, keep a minimum 48dp accessible hit target, scale icon glyph independently if possible, preserve account/folder/back-stack semantics, test rotation/recreation and persisted state.


## Identity correction and handoff — 2026-11-10

- User explicitly reconfirmed that the project is based only on ExteraGram and the current app is only Abysside / عيون الهاوية. Do not present other client brands as the platform or project basis.
- Old working names in internal source files/classes/preferences/patcher are legacy technical debt, not the product identity. Do not introduce any new legacy-named files/classes/settings/docs. Migrate existing identifiers only after a full reference audit across source, patch scripts, workflow, manifest, build config, keep rules and tests; run CI after migration.
- Visible strings and internal identifiers must be audited separately. Correct Arabic launcher label was verified by previous CI run 42865984996. Current APK run 42868731335 has the correct icon resource; raw string scan found remaining upstream resource text, but the exact UI surface is not yet proven. Do not claim all old branding has been removed until targeted resource inspection.
- Documentation updated in README.md, docs/PROJECT.md, docs/STATUS.md and docs/CHANGELOG.md. No application code was changed in this identity-policy step.
- Next: inspect every visible string resource and trace residual resource keys to actual UI usage; inventory internal legacy identifiers and all references; safely rename internal Java/file/patcher/workflow symbols to Abysside; ensure upstream resource keys required for compatibility are not blindly renamed; run full CI and inspect APK resources again.


## 2026-11-10 — Пользовательское подтверждение обязательной базы ExteraGram

Пользователь повторно подтвердил, что Abysside основан на ExteraGram. Требование фиксируется как обязательное. При аудите текущего репозитория обнаружено расхождение: `.github/workflows/build-android.yml` фактически клонирует `exteraless/exteraless` commit `c83765c4151d50ba514325ddf0a3262769729dc6`. Поэтому успешная сборка `42868731335` / artifact `13789790888` не является ExteraGram-сборкой. Ранее проверявшийся ExteraGram commit `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480` давал сотни Java compile errors; нельзя переключить workflow на него без аудита и адаптации overlay/patches. Следующий этап: найти корректный актуальный ExteraGram upstream, сравнить API и структуру, перенести текущие функции и ресурсы, обновить workflow, собрать и проверить APK. До этого расхождение считается открытым блокером соответствия базовой платформе. На данном шаге код и workflow не менялись; синхронизирована документация.


## 2026-11-10 — Дополнение handoff: Nagram X ссылки и API-зависимость

Проверка pinned старого upstream-файла `NekoAboutActivity.java` показала, что About screen содержит прямые переходы на `@NagramX`, `@nagram_channel`, `@NagramTips`, Crowdin `NagramX` и GitHub `risin42/NagramX`. В overlay `strings_nax.xml` resource key `NagramX` уже имеет значение `عيون الهاوية`, но `XChannel` всё ещё равен `Nagram X Channel`.

В `custom/overlay/TMessagesProj/src/main/java/app/exteraless/settings/AureliaSettingsActivity.java` обнаружен compile-time import `xyz.nextalone.nagram.NaConfig`, используемый для сохранения удалённых сообщений, истории редактирования и regex-фильтров. При переносе на ExteraGram эти три функции нужно привязать к реально существующим ExteraGram/AyuGram ConfigItems/API; не выкидывать функции ради компиляции.

Эти Nagram X строки/ссылки и NaConfig dependency внесены в `docs/IDENTITY_AUDIT.md`, `docs/STATUS.md` и `docs/CHANGELOG.md`. Пока код не менялся, поскольку текущий основной workflow собирает неправильный upstream. Не делать косметическую замену текста, сохраняя переходы на чужие ресурсы.

## Постоянное восстановление контекста

При новом или очищенном чате первым открыть `docs/START_HERE.md`, затем canonical docs и проверить GitHub HEAD/Actions. Этот handoff — обязательная точка входа, не случайная документация.
