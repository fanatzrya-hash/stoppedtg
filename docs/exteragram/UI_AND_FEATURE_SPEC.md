# Abysside UI and feature acceptance specification

Recovered project requirements and design decisions. This is a specification/history document, not a statement that every item is implemented in the active branch.

## Product and visual direction

- Product identity: Abysside — عيون الهاوية.
- Preserve the familiar ExteraGram interaction model and native behavior. Customization must feel integrated rather than replacing the whole application with an unrelated design.
- Main visual language recorded in the project: dark graphite/black surfaces, restrained cream/white text, glass-like transparency where supported, subtle iridescent/shimmer details, carefully bounded motion and consistent spacing.
- Avoid generic neon decoration, excessive animation, and effects that reduce readability or performance.
- Blur is optional. Use it only on supported Android versions and suitable devices; fall back to opaque surfaces on low-RAM devices, battery saver, unsupported versions or reduced-motion configurations.
- Decorative motion must stop when a view detaches or the app is backgrounded, and must respect both the app's reduced-motion setting and Android's system animation setting.
- Do not recolor or replace native/third-party identity marks indiscriminately. Keep the app's own controls visually coherent while preserving clear attribution and familiar source-client functions.

## Navigation and bottom panel

The desired bottom-navigation reference is the supplied Compact Nav Plus standalone plugin, whose technical audit is in [PLUGIN_REFERENCE_AUDITS.md](PLUGIN_REFERENCE_AUDITS.md).

Required design behavior:
- Preserve the native bottom navigation bar.
- Add optional circular shortcuts above it for Saved Messages, Archive and Plugins.
- Use a translucent rounded panel with a configurable border and subtle pearl/iridescent outline.
- Shortcut visibility, size, gap, vertical offset, panel fill/border and shimmer settings should be configurable.
- Keep shortcut actions connected to stable native navigation APIs.
- The Plugins destination must be first-party and must not depend on class-name probing of an external plugin manager.
- Correctly restore native backgrounds and remove listeners/views on detach, navigation changes, activity recreation and shutdown.

Acceptance: compact 360dp-class devices, large font scale, gesture and three-button navigation, keyboard open/closed, native bar visible/hidden, activity recreation, theme change, reduced motion, low-RAM mode and every shortcut destination.

## Abysside control center

Planned top-to-bottom structure:
1. Header with Abysside identity and restrained iridescent treatment.
2. Category rows/cards for Appearance, Chat, Privacy, AyuGram-compatible features, Animations, Experimental and diagnostics.
3. Every control must persist its state, display its current value and cause a real behavior change.
4. Experimental features must be individually switchable and clearly marked as previews.
5. Show compatibility notes when a device cannot support an effect.

Do not ship decorative switches that do nothing.

## Chat composer

The requested layout direction recorded in the recovered specification:
- Attachment on the left.
- Text entry in the center.
- Emoji inside the right side of the text capsule.
- Preserve native send/recording controls and the separate AI Editor action.
- A future design may expose more distinct microphone/video affordances, but must preserve the native recording state machine; see the composer audit.

The full four-control design remains a requirement, not a completed implementation. Any refactor must preserve recording, pause, cancel, lock, scheduled send, reply/edit, rich draft, permissions, bot cancellation, accessibility and native callbacks.

## Shared screens and motion

Apply the same design tokens consistently to context menus, reactions, search, calls, dialogs, bottom sheets, login, notifications, profile, settings and the main chat list. Preserve native interaction and accessibility.

Motion requirements:
- Panel enter/exit: short fade and restrained translation, interruptible.
- Mic/send transitions: crossfade/scale without changing native click targets or handlers.
- Header may fade/translate away while scrolling down and return while scrolling up; list geometry must remain stable.
- Buttons use subtle press feedback.
- Respect Android animator settings and app reduced-motion preference.

## Profile and avatar concepts

Recovered specification included:
- A monochrome profile hero with dark overlay, edge vignette and fade.
- A three-column profile statistics strip.
- Common-media/group cards with consistent bounded dimensions.
- A gallery concept containing 41 monochrome eye designs. A recovered preview atlas is stored under `reference-assets/eye-avatar-atlas.webp`; it is preview-quality only, not a release-ready high-resolution asset.
- Selecting an avatar must use Telegram's native profile photo editor/uploader. Verify crop, editor, upload and account switching on a real device before calling it complete.

## Account lock and hidden accounts

The user's desired feature is per-account protection, with the option to lock all accounts or selected accounts, and to hide an account from the account picker.

Recovered engineering research found that the pinned source already has account passcode and hide-account concepts. Preferred approach: reuse the native implementation rather than creating a second password store or duplicate cryptographic logic.

Required UX and acceptance:
- Explain that the app-level Telegram passcode must be enabled first if required by the native manager.
- Set/remove a passcode for one account.
- Hide/unhide an account.
- Switch away safely when the currently selected account becomes hidden.
- Verify panic-code behavior and recovery paths.
- Ensure removing a passcode also clears or safely resolves the hidden state.
- Ensure there is always a visible route back to a hidden account.

Security limitations recorded by the source audit:
- The native passcode format was described as a salted single SHA-256 hash stored in SharedPreferences.
- This is not a memory-hard KDF and not a Keystore-backed vault.
- Treat it as an application-level privacy barrier, not cryptographic protection against a rooted/compromised device or offline guessing after preference extraction.
- Do not change the format without backward-compatible verification, migration and recovery.

## Settings conflict diagnostics

A read-only duplicate-key scanner was described in the recovered work. It may report overlapping configuration keys and their origins, but must not silently rewrite settings. A complete conflict-resolution UI is separate work and must show both origins, current values and an explicit user choice.

## Plugin startup performance

A prior report described delayed plugin application after app launch. The proposed instrumentation points were:
- plugin rescan duration;
- per-plugin load duration;
- total plugin load duration;
- native hook initialization;
- Python loader/import duration.

Do not parallelize or change loading order blindly. First collect repeatable timings on a real device, identify the slowest plugins and distinguish scanning, imports, initialization and UI attachment. Then optimize one measured bottleneck at a time and compare cold/warm starts.
