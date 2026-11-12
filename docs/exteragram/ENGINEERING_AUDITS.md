# Engineering audits recovered from temporary branches

These are reusable findings and safety constraints. File paths and implementation claims from historical snapshots must be checked against the active pinned official ExteraGram source before coding.

## Native composer architecture

The composer is not a flat row of independent buttons. The recovered source audit identified:
- a root bottom text-field container;
- a text-field container holding input, emoji, attachment and rich-draft preview;
- a right-side send container with clipping disabled for native transitions;
- a nested audio/video control container that owns the voice/round-video gesture state machine;
- a separate send button and bot-cancel state;
- separate attachment, emoji and AI Editor actions.

The native audio/video interaction was described as:
1. A delayed hold (about 150ms when both modes are available) starts recording.
2. A short tap may switch voice/video mode through a native delegate.
3. Horizontal movement controls cancel/send behavior.
4. Vertical movement can lock recording.
5. Release, cancellation, permission-denied, paid-message and scheduled-message paths have separate branches.
6. Voice and round-video recording use distinct native delegate paths.

Safety conclusion: do not add separate mic/video click listeners that bypass the native state machine. Preserve delegate APIs and all recording, cancel, lock, schedule, permission and accessibility behavior.

Composer acceptance checklist:
- attachment sheet opens in all chat types;
- emoji opens/closes without stealing text focus;
- AI Editor opens and returns rich draft correctly;
- send, long-press, schedule and silent-send remain native;
- voice record, pause, send, cancel gesture and lock gesture work;
- round-video mode toggle, record, send, cancel and camera permission flow work;
- restricted-chat hints remain correct;
- bot cancellation remains functional;
- reply/edit/forward/rich-draft previews do not overlap;
- compact width, large font, landscape and keyboard-open layouts have no overlap;
- reduced motion and accessibility traversal remain correct.

## Account security audit

The recovered audit identified native per-account passcode, hide-account and panic-code behavior in the source snapshot. Reuse native behavior rather than duplicating storage or hash logic.

Important prerequisite: the native account manager may require the app-level Telegram passcode to be enabled first. Explain this before navigation and verify on device.

Security limitation: salted SHA-256 in SharedPreferences is not a modern memory-hard or hardware-backed vault. Do not overstate protection. Any future hardening must retain legacy verification and a recovery/migration route.

## Animation and reduced motion

Recovered finding: decorative shimmer must respect both the app preference and Android's system animation setting. On supported API levels, consult the system animator-enabled state; on older versions use the app's explicit reduced-motion preference. Pause animations when views detach or the app is backgrounded. Verify on device.

## Blur and low-resource fallback

- Blur is optional, not a legibility dependency.
- Prefer native blur only on supported Android versions and devices with sufficient resources.
- Use opaque graphite fallback on unsupported/older versions, low-RAM devices, battery saver or forced fallback.
- Re-evaluate when returning to foreground if system power settings changed.
- Avoid perpetual high-frequency callbacks.

## Build pipeline lessons

- Optional cache or package-install steps must not make the primary ARM64 build depend on transient external DNS/package mirrors.
- Install x86-only native tools conditionally for targets that require them; do not add unnecessary dependencies to the ARM64 path.
- Separate source validation from Android compilation and from artifact upload.
- A successful patch/syntax validation does not prove Java compilation.
- A successful Gradle build does not prove artifact upload, package identity, installation or runtime behavior.
- Always record exact branch, commit SHA, workflow run, job, failed step, log evidence and artifact metadata.
