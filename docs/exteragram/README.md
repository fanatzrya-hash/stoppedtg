# ExteraGram project archive

This folder consolidates useful project knowledge recovered from two temporary development branches before those branches are retired.

## How to use this archive

- Treat these documents as recovered research, requirements, issue history and design references.
- They are not proof that every described feature was merged, compiled, installed or tested.
- The active source of truth is the root project documentation: `docs/START_HERE.md`, `docs/PROJECT.md`, `docs/STATUS.md`, `docs/CHANGELOG.md`, `docs/WORK_LOG.md` and `docs/issues/ISSUES.md`.
- Any implementation detail from an old source snapshot must be rechecked against the currently pinned official ExteraGram source before code is reused.
- Do not copy old overlay source, build workflows, patch scripts or compiled payloads from the retired snapshots. Only the project knowledge and explicitly catalogued reference material were retained here.

## Contents

- [UI and feature acceptance specification](UI_AND_FEATURE_SPEC.md)
- [Engineering audits](ENGINEERING_AUDITS.md)
- [Plugin and visual reference audits](PLUGIN_REFERENCE_AUDITS.md)
- [Build and issue history](BUILD_AND_ISSUE_HISTORY.md)
- [Recovered assets](ASSET_CATALOG.md)
- [Third-party and license notes](THIRD_PARTY_AND_LICENSE_NOTES.md)
- [Full recovered source documents](recovered/) — historical logs/specifications retained verbatim except neutralized legacy identity labels.

## Recovered source snapshots

The material was recovered from the two temporary branches at these exact source commits:

- `b5639591e0c5b1cfea338bb727c406f09ee3bfa6`
- `e7c42590d7657ba1353e517f4f8e6a9a6e3b1de8`

These SHAs are provenance only. The branches themselves are not required for continued work after this archive is reviewed.

## Integrity and status rule

Every feature must be labelled as one of: specified, source-integrated, CI-validated, APK-built, device-tested. Never promote a feature to a stronger status without evidence from the corresponding stage.
