> Historical snapshot recovered 2026-11-12. Preserved for completeness; not current status or approved source code. Verify against the active branch before acting. Legacy identity labels are neutralized.

---

# Abysside identity migration

Date: 2026-11-11
Status: active migration plan; no broad rename is complete yet.

## Product identity rule

The application and repository must present one identity: **Abysside**. Remove legacy project branding and labels from user-facing UI, resource names, Java/Kotlin package paths, class names, workflow names, documentation, branch names, artifact names, and generated build metadata. Do not leave mixed labels that could mislead maintainers or automated coding agents.

## Important distinction

Do not delete third-party license notices, copyright notices, or required attribution. Technical source provenance must be kept in a dedicated, clearly marked compliance record, not in product branding or ordinary feature documentation. The build must remain reproducible while source provenance and license obligations are preserved.

## Current verified legacy-name locations

- Repository branch names include [legacy label]/development and [legacy label]/account-security-entry.
- .github/workflows/validate-[legacy label].yml and its workflow/job/step labels use the old project label.
- .github/workflows/build-android.yml uses the old project label in validation steps, checkout step names, artifact name, and pinned-source checkout URL.
- README.md, custom/README.md, custom/[legacy label]_UI_SPEC.md, and project logs/specs contain legacy names.
- Patch script is named custom/apply_[legacy label]_patches.py; its diagnostic strings and patch anchors also use the legacy label.
- Overlay Java package path is app/[historical source fork]; settings classes and multiple UI classes/resources carry legacy names.
- Bottom navigation implementation currently resides in custom/overlay/TMessagesProj/src/main/java/app/[historical source fork]/appearance/MainTabsUiHelper.java; it is a project-owned customization, not a standalone plugin file. It builds the floating navigation capsule and styles the tab surface.
- Composer patch logic currently resides in the patch script and targets Telegram's native ChatActivityEnterView; preserve native recording/send behavior while renaming project-owned hooks.

## Migration sequence

1. Freeze and record the current working tree and CI run IDs.
2. Create a clean abysside/development line without rewriting the existing branch during active CI.
3. Rename project-owned Java packages, classes, resource identifiers and file paths together; update every import, manifest reference, patch anchor and validation assertion.
4. Rename workflow files, workflow display names, artifact names and CI labels.
5. Replace stale documentation with Abysside-only product documentation; keep third-party provenance/licensing in docs/THIRD_PARTY_NOTICES.md.
6. Review application ID and Firebase/push implications before changing package ID. A package rename can compile but break push configuration and upgrades; never claim push works without a Firebase configuration and runtime test.
7. Run repository-wide case-insensitive scans for legacy labels, compile and source validation, then device acceptance.
8. Retire old branches only after the clean branch is verified and GitHub's default branch/PR targets have been moved safely.

## Acceptance criteria

- No legacy product branding remains in app UI, settings, app label, resource names, source package names, docs, workflow labels or build artifact names.
- Any unavoidable provenance references are isolated to compliance documentation and cannot be mistaken for the product identity.
- All imports, patch anchors, validation checks and build scripts point to the renamed files/classes.
- Source validation and Android compilation pass.
- Package ID / Firebase behavior is explicitly tested before declaring migration complete.
