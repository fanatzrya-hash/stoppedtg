# Abysside repository file map

Audited branch: `abysside/exteragram-base`  
Repository: `fanatzrya-hash/stoppedtg`  
Audit date: 2026-11-12 (reverified after temporary branch deletion)

This map describes the sole remaining canonical branch. Live GitHub verification confirms no other remote branches remain.

## Root

| Path | Purpose |
|---|---|
| `.github/workflows/build-android.yml` | Android ARM64 debug CI workflow. It checks out the pinned official platform source, applies the guarded Abysside branding patch, runs Gradle, and uploads the APK artifact. This is currently a branded baseline, not the complete product. |
| `PROJECT_STATE.md` | Short handoff checkpoint: current branch, verified state, blockers, and next action. |
| `README.md` | Project entry point, repository coordinates, file map links, and current high-level status. |

## `assets/`

| Path | Purpose |
|---|---|
| `assets/branding/README.md` | Provenance and usage rules for the selected Abysside branding assets. |
| `assets/references/ASSET_CATALOG.md` | Inventory of supplied reference assets, source locations, hashes, and intended use. |
| `assets/references/CompactNavPlus.md` | Analysis and implementation notes for the bottom navigation reference. |
| `assets/references/CompactNavPlus_Standalone_1.0.7.plugin` | Preserved reference plugin source; reference only, not app runtime code. |
| `assets/references/LEGACY_PANEL_ARCHIVES.md` | Notes on archived panel experiments and their provenance. |
| `assets/references/LightDialogCards_AUDIT.md` | Technical audit of the dialog-card reference and native-port constraints. |
| `assets/references/LightDialogCards_v1_5_1.plugin.bz2` | Losslessly compressed reference source; not executed or packaged into the app. |

## `custom/`

| Path | Purpose |
|---|---|
| `custom/README.md` | Rules for the custom overlay and guarded patching process. |
| `custom/apply_abysside_patches.py` | Guarded patcher for the current branding layer. It validates expected source anchors before applying changes. |
| `custom/overlay/.gitkeep` | Keeps the overlay directory present when it has no files. |
| `custom/overlay/README.md` | Scope and placement rules for product-owned overlay code and resources. |
| `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/abysside/AbyssideNavigationAction.java` | Product-owned navigation action model. |
| `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/abysside/AbyssideNavigationConfig.java` | Product-owned navigation configuration model. |
| `custom/overlay/TMessagesProj/src/main/res/drawable-nodpi/abysside_obsidian_eye.webp` | Selected Abysside launcher/branding image derivative. |

## `docs/` — project records

| Path | Purpose |
|---|---|
| `docs/CHANGELOG.md` | Chronological record of confirmed changes and decisions. |
| `docs/NAVIGATION_ACTIONS_AUDIT.md` | Source/API audit for native navigation actions. |
| `docs/NAVIGATION_AND_BRANDING_AUDIT_2026-11-10.md` | Audit notes for navigation and selected branding. |
| `docs/PLUGIN_STARTUP_AUDIT.md` | Findings and hypotheses about plugin startup delays and performance. |
| `docs/PROJECT.md` | Full product requirements, UX contract, architecture constraints, and engineering rules. |
| `docs/SECURITY_AND_VAULT_AUDIT.md` | Security, account privacy, and vault-related requirements and risks. |
| `docs/SECURITY_POLICY.md` | Canonical identity rules, blocked-artifact policy, and mandatory integrity checks. |
| `docs/START_HERE.md` | Mandatory onboarding and continuation instructions for every new work session. |
| `docs/STATUS.md` | Verified implementation status, blockers, and prioritized next steps. |
| `docs/UPLOADED_REFERENCE_ASSETS_2026-11-10.md` | Inventory and provenance of uploaded reference materials. |
| `docs/UPSTREAM_AUDIT_2026-11-10.md` | Verified upstream source paths, Gradle modules, package metadata, and lifecycle findings. |
| `docs/WORK_LOG.md` | Detailed chronological work journal, including intermediate results and handoff points. |
| `docs/design/ABYSSIDE_NAVIGATION_MODEL.md` | Product requirements and proposed architecture for the six-slot navigation system. |
| `docs/features/FEATURES_AND_ROADMAP_2026-11-10.md` | Feature register, priorities, dependencies, and roadmap. |
| `docs/issues/ISSUES.md` | Permanent issue/risk register. Closed issues remain recorded. |
| `docs/issues/README.md` | Rules for issue IDs, priority, evidence, status, and closure. |

## `docs/exteragram/` — recovered project archive

| Path | Purpose |
|---|---|
| `docs/exteragram/README.md` | Archive index, provenance, usage rules and trust/status policy. |
| `docs/exteragram/UI_AND_FEATURE_SPEC.md` | Recovered Abysside UI requirements, navigation, composer, account protection, profile and plugin-startup requirements. |
| `docs/exteragram/ENGINEERING_AUDITS.md` | Composer, account-security, animation, blur and build-pipeline engineering findings. |
| `docs/exteragram/PLUGIN_REFERENCE_AUDITS.md` | Consolidated audits and native-port requirements for the supplied navigation and dialog-card plugin references. |
| `docs/exteragram/BUILD_AND_ISSUE_HISTORY.md` | Historical build failures, issue evidence, CI lessons and acceptance/closure rules. |
| `docs/exteragram/ASSET_CATALOG.md` | Recovered asset provenance and links to existing reference assets. |
| `docs/exteragram/THIRD_PARTY_AND_LICENSE_NOTES.md` | Recovered source provenance, plugin permission and release compliance warnings. |
| `docs/exteragram/reference-assets/eye-avatar-atlas.webp` | Recovered 41-eye preview atlas; reference-only, not packaged in the app. |


### Full historical documents under `docs/exteragram/recovered/`

| Path | Purpose |
|---|---|
| `RECOVERED_ISSUE_LOG.md` | Full historical issue register, fixes, evidence and unresolved acceptance checks. |
| `RECOVERED_WORK_LOG.md` | Full chronological work log recovered from the temporary development snapshot. |
| `RECOVERED_UI_SPEC_FULL.md` | Full historical Abysside UI/feature acceptance specification. |
| `RECOVERED_SECOND_UI_SPEC_SNAPSHOT.md` | Second UI specification snapshot, retained to preserve differences between revisions. |
| `RECOVERED_COMPOSER_AUDIT.md` | Full native composer hierarchy, gesture-state audit and acceptance checklist. |
| `RECOVERED_LIGHT_DIALOG_CARDS_AUDIT.md` | Full dialog-card plugin source audit and native-port risks. |
| `RECOVERED_RESUME.md` | Historical handoff and continuation notes; superseded by current root handoff docs. |
| `RECOVERED_IDENTITY_MIGRATION.md` | Historical migration checklist and source-provenance distinctions. |
| `RECOVERED_THIRD_PARTY_NOTICES.md` | Historical third-party license and attribution notes. |

## Current implementation inventory

- Build workflow and branding patcher exist.
- The overlay currently contains two navigation model classes and one branding image.
- The current CI path builds a branded baseline from a pinned platform source. It does not yet prove the full Abysside feature set.
- The six-slot navigation UI, editor, complete action routing, account vault, privacy mode, and other roadmap features must be tracked individually; model classes alone do not count as complete functionality.
- The package ID must be verified from the produced APK. The target is `com.abysside.messenger`; any artifact with a different ID is not an installable Abysside release.

## File maintenance rules

- Add a row whenever a new tracked file is introduced.
- Update the row when a file changes purpose or becomes obsolete.
- Record deletions in `docs/WORK_LOG.md` and `docs/CHANGELOG.md`.
- Never leave abandoned copies, unexplained binary assets, or untracked build outputs in the canonical source tree.
- Before claiming the tree is clean, inspect the full recursive tree and scan text contents, not only filenames.
