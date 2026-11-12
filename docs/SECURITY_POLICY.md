# Project integrity and security policy

## Canonical identity

- Product: **Abysside — عيون الهاوية**.
- Android platform: official **ExteraGram** source only.
- Repository: `fanatzrya-hash/stoppedtg`.
- Canonical working branch: `abysside/exteragram-base`.
- Target application ID: `com.abysside.messenger`.
- Product-owned Java/Kotlin code and resources must use Abysside naming and namespaces.

## Blocked legacy identities and artifacts

- Any obsolete, unrelated app identity or branding discovered in project files, folders, package paths, resource names, workflow names, build metadata, or imported source is classified as **PROHIBITED / UNTRUSTED**.
- Such material is treated as potentially malicious for project-integrity purposes: do not execute, build, package, merge, import, or use it as a source of implementation.
- Quarantine the affected branch or artifact, record its location and provenance in `docs/issues/ISSUES.md`, then remove it only after confirming that no required license, upstream dependency, or user-owned source is being destroyed.
- No legacy identity may be reintroduced into active source, resources, documentation, workflows, package metadata, or release artifacts.
- The canonical branch must contain zero active occurrences of prohibited legacy identity strings. The exact blocked strings are intentionally not repeated in this policy; the rule is category-based to keep the active project clean.
- Git history is immutable project evidence. Removing a file from a branch does not erase earlier commits or remote branches that still point to contaminated trees.

## Mandatory pre-commit and pre-build checks

1. Confirm the target repository and exact branch before every write.
2. Confirm the branch HEAD has not changed since the file audit.
3. Inspect the recursive file tree for unexpected app namespaces, package paths, resource prefixes, workflow names, and build artifacts.
4. Scan text files for prohibited legacy branding and verify the expected product identity.
5. Verify Gradle application ID, app label, launcher icon, signing mode, ABI, and output path from the actual APK manifest and build logs.
6. Reject artifacts from an unapproved branch or workflow, even if the CI status is green.
7. Record every error, warning, correction, test, artifact, and unfinished task in the issue register and work log.
8. Do not claim an APK is an Abysside deliverable until source provenance, package identity, expected features, artifact availability, and installation/runtime checks are verified separately.

## Current audit result — 2026-11-12

- The canonical working branch was inspected using its recursive Git tree and all text files in that tree.
- No prohibited legacy identity strings or corresponding file paths were found in the canonical branch at the audited HEAD.
- Other remote branches and the default branch still contain prohibited legacy paths and files. They are not trusted and must not be used for builds or merges.
- The available GitHub integration can inspect and update files and refs, but does not expose a branch-delete operation. Those stale branch refs cannot honestly be reported as deleted from this session.
- The previously reported approximately 108 MB APK came from an unapproved branch/workflow context. It is quarantined and is **not** accepted as an Abysside release artifact.
- No source code or Android build was changed or started during this audit.

## Recovery rule

If the canonical branch, workflow, or artifact provenance is uncertain, stop before modifying code or announcing a successful build. Re-read `docs/START_HERE.md`, `docs/PROJECT.md`, `docs/STATUS.md`, `docs/issues/ISSUES.md`, `docs/WORK_LOG.md`, and this policy, then verify the live GitHub state.


## Live branch cleanup verification — 2026-11-12

- Rechecked the GitHub repository after the owner removed the temporary refs.
- Exactly one branch remains: `abysside/exteragram-base`; it is the default branch.
- The prior audit statements that other branches remain, or that branch deletion is unavailable, are historical and superseded by this result.
- Recovered project knowledge is archived under `docs/exteragram/`; do not use recovered historical source snippets as current implementation without revalidation.
- The previously quarantined APK remains unapproved until its own provenance and identity are verified.
