# Recovered build and issue history

Historical records consolidated from the temporary branches. These entries describe past attempts and must not be mistaken for the current workflow state.

## Confirmed historical problems and lessons

### Java duplicate local variable
A Java method in a performance helper redeclared a local preferences variable in the same scope. The compiler reported a duplicate local variable. A source fix and a separate validation run were recorded. This historical issue is not evidence about the current active branch; recheck current source before closing or reopening it.

### Ccache and external package mirror dependency
A cache action attempted to install a package through the runner's package manager. A transient DNS failure prevented package installation and blocked the build before Gradle. The cache was optional, so the lesson is to avoid making the primary build depend on optional cache installation.

### NASM on ARM64
A build step attempted to install NASM for the default ARM64 build. The historical source audit found normal NDK ASM used for ARM64/ARMv7 and NASM relevant to other native targets. The workflow was changed to make NASM conditional for targets that need it. A later run recorded that the NASM step was skipped on ARM64 and SDK setup succeeded, but the historical log at that point still showed Gradle and artifact upload pending. Do not infer a verified APK from that record.

### Documentation handoff drift
Several handoff documents described an earlier workflow run/step as current after the CI job had advanced. The correction was to synchronize status, issue log and work log against the exact run, job, commit and current step.

## Historical workflow evidence

The temporary logs mention Android Build runs #251, #252 and #253 and source-validation runs #120, #121 and #129. They record:
- source checkout and guarded overlay application;
- patch-script syntax validation;
- Android SDK/JDK/Python/Gradle setup;
- conditional native-tool installation;
- Gradle compile and artifact upload as separate stages.

Some records show a run still in progress with no artifact uploaded. Therefore those entries are not proof of an installable APK.

## Account security work record

A feature-entry point into the native account passcode manager was described, with a prerequisite hint when the app-level passcode is not enabled. Source validation was reported successful for the relevant snapshot, including checks for account passcode entry and hidden-account picker behavior. Android compilation, physical installation and full device acceptance were still pending in the recovered record.

Required tests remain: set/remove per-account passcode, hide/unhide, switching away from a hidden selected account, panic-code behavior, passcode removal and recovery.

## Composer audit record

The native composer audit was completed as documentation only. No composer behavior was changed during that audit. The four-control layout remains incomplete until the native voice/video gesture state machine is preserved and all acceptance checks pass.

## Plugin startup performance record

Instrumentation points were described for rescan duration, per-plugin load duration, total plugin load duration, native hook initialization and Python loader imports. The recovered notes explicitly said that no measured startup improvement had yet been established. Obtain fresh device timings before making performance claims.

## Closure policy

- A source fix closes a source defect only after the relevant validation passes.
- A CI validation pass is not an Android compile.
- A Gradle compile is not a confirmed artifact upload.
- An uploaded APK is not a device installation test.
- An installed app is not feature acceptance until the relevant behavior is tested.
- Every issue must include evidence, exact source revision, status and remaining acceptance checks.
