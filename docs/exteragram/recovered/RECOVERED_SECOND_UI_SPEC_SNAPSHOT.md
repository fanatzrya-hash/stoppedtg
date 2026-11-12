> Historical snapshot recovered 2026-11-12. Preserved for completeness; not current status or approved source code. Verify against the active branch before acting. Legacy identity labels are neutralized.

---

# [legacy label] 1.0 — implementation contract

This document is the acceptance contract for the unified client. It is not a claim that these features are already implemented.

## Implementation status (source changes, not device-verified)
Implemented in the development branch:
- A single graphite/cream palette is applied to the default theme through `[legacy label]Theme`.
- A shared sans-serif typography family is selected by `AndroidUtilities.getTypeface`; monospace remains monospace.
- Blur-backed surfaces created by `BlurredBackgroundDrawableViewFactory` use an opaque graphite source on pre-Android 12, low-RAM devices, or when system battery saver / forced-graphite mode is active.
- The floating navigation style is enabled by default; the [legacy label] control center can toggle it. The Nocturne capsule is 60dp high, bounded to 280–520dp, inset 16dp from screen edges, with icon-only tabs and no captions. Active state uses a restrained cream-on-graphite selection surface.
- Composer controls use profile-based, low-frequency shimmer in both graphite and blur modes. Motion pauses when surfaces detach and is disabled on low-RAM / battery-saver devices.
- The current composer layout places attachment at the far left, the text field in the center, emoji inside the capsule's right edge, and preserves native recording/send controls on the right. AI Editor remains a separate native action. This is still a partial layout: microphone, video and quick actions are not yet four independent controls.
- A lightweight GitHub Actions validation workflow checks patch-script syntax, applies all guarded patches to the pinned upstream and smoke-checks the key [legacy label] hooks; the APK build workflow also runs `py_compile` first.
- The main dialogs title fades and translates away on downward scroll and returns on upward scroll; the setting and reduced-motion preference are respected.
- The [legacy label] control center is wired into the Extera settings root. It contains appearance, chat, privacy, AyuGram, animation, experimental, and conflict-diagnostic rows; actionable settings now use restrained graphite gradient cards with native ripple feedback.
- The chat composer and header use single inset glass capsules, native blur on supported Android 12+ devices and graphite fallback otherwise. The composer has a 64dp minimum height, 12dp side insets and 8dp bottom inset; the header sits below the status bar with a compact 32dp portrait and cream/grey text.
- The profile hero is a 35%-height monochrome gallery with a dark overlay, edge vignette and graphite fade; its title uses 20sp medium typography.
- Main search and folder tabs now use inset glass capsules with 12dp side margins; folder selection is graphite with cream text, inactive labels are muted, and the 16.6 MB cache-size pill is removed from the default search-row layout without deleting the cache feature.
- The 41 monochrome eye designs are packaged in an adaptive [legacy label] avatar gallery. Selecting one asks for confirmation and hands it to Telegram's native profile-photo editor/uploader. The current atlas is 64px per tile and remains a preview-quality integration until the high-resolution export and device upload test are complete.
- Privacy controls reuse the original AyuGram/NekoGram configuration keys for read receipts, online status and typing/upload status. Deleted-message saving, edit history and regex filters reuse their existing ConfigItems.
- A read-only duplicate-key scanner reports config overlaps and never edits either client's settings.

Still pending and must not be treated as complete:
- Complete the four-control composer (attachment, microphone, text/emoji, video and quick/send actions) without replacing Telegram's recording, cancellation, lock, schedule, reply or edit handlers; then verify every dynamic state against the reference.
- Floating navigation geometry, icon states and insets verified on compact and wide screens (source layout is in place; device verification remains pending).
- The profile's three-column stats strip and 110×130dp common-media/group cards are still pending; the native SharedMediaLayout remains in place until its data and layout hooks are mapped.
- Tag/preview overlap and floating action-button safe areas still need device verification; the search and folder-tab capsule source pass is in place.
- Unified styling and regression checks for context menus, reactions, search, calls, dialogs, bottom sheets, login and notifications. These surfaces are not yet consistently themed.
- A complete conflict-resolution UI for any real conflicting values (the current scanner only reports duplicate keys).
- Runtime verification on Android 13 and older / low-RAM devices. The latest debug APK build is still pending; no build has been verified on a physical device.
- Verify avatar gallery selection, crop/editor flow and Telegram upload on-device; replace the 64px preview atlas with a higher-resolution export before release.
- Optimize plugin startup only after collecting the new per-plugin, Python-loader, rescan and native-hook timings from a real device. Instrumentation exists; a measured speed improvement does not yet.

## Main settings entry point
- Three separate cards are present: AyuGram (native Ayu icon, opens the existing extra-settings hub), ExteraGram (original red tile, opens ExteraGram settings), and [legacy label] (the [legacy label] eye, opens the [legacy label] control center).
- Each card has its own click target and section separation; the original client marks are not recolored into one shared icon.

## Visual system
- Brand direction: black solitude and art — nocturnal, restrained, gothic and cinematic, with deliberate negative space; avoid generic neon cyberpunk decoration.
- Background #000000; surfaces #1C1C1E; secondary surface #232323.
- Main text #FFFFFF; secondary #8E8E93; cream accent #F2E6D8.
- One bundled sans-serif family and one vector icon family across the app.
- No blue/purple accents, rainbow icon sets, or replacement of ExteraGram/AyuGram identity icons.
- Shared radii, spacing, strokes, typography scale and motion timings.

## Performance policy
- Blur is optional and never a dependency for legibility.
- Enable blur only on Android 12+ when the device is not low-RAM and system battery saver is off.
- Otherwise use opaque graphite surfaces with the same geometry, border and contrast.
- Re-evaluate when returning to foreground so battery-saver changes take effect without a restart (not yet wired).
- Avoid infinite high-frequency animations; pause decorative motion when detached or app is backgrounded.

## [legacy label] Control Center
Top-to-bottom structure:
1. Header with [legacy label] identity and restrained iridescent gradient.
2. Category cards, each with icon, title, concise description and relevant controls:
   - Appearance: palette, glass/graphite mode, background, icon pack.
   - Chat: bubbles, composer, message spacing, reactions.
   - Privacy: local privacy controls and shortcuts to source-client controls.
   - Animations: motion intensity, reduced motion, shimmer.
   - Experimental: clearly marked preview features, individually switchable.
3. Each switch must persist, expose its current state, and have a real effect. No decorative/non-functional toggles.
4. Show compatibility notes when a device cannot support a visual effect.

## Unified AyuGram section
- Ghost mode group: don't mark as read, hide online, hide typing.
- Save deleted messages.
- Edit history.
- Message filters.
- Preserve source behavior and storage semantics; do not create duplicate settings with conflicting state.

## Conflict handling
Before combining equivalent features, compare their setting keys, defaults, storage and runtime hooks.
If two implementations compete, show a conflict list with both origins, current values and a deliberate resolution choice. Never silently delete or overwrite one.

## Shared screens and components
Apply the same design tokens to chat context menu, reaction picker, search, calls, dialogs, bottom sheets, login, notifications, profile, settings and main list. Preserve native interaction and accessibility.

## Motion and scrolling
- The floating bottom navigation is icon-only: no captions or labels beneath the icons. Keep the active state distinguished by the cream icon and restrained graphite selection surface.
- Panel enter/exit: short fade + restrained translation, interruptible.
- Mic/send transition: crossfade/scale without changing click targets or handlers.
- Buttons: subtle press feedback; respect Android animator/reduced-motion settings.
- Main screen header: fade and translate out while scrolling down; restore while scrolling up. Keep list content geometry stable and avoid scroll jumps.

## Responsive layout
Validate compact 360dp-class phones and wide layouts. Use bounded content widths, safe insets, wrapping/ellipsizing and minimum touch targets. Never solve overflow by shrinking text below readable sizes.

## Packaging
Keep ARM64 as the primary target. Include only required native ABIs/resources in the primary APK; optional universal build can be separate. APK size is a measured outcome, not an artificial target. Report actual APK size and included ABI/features.

## [legacy label] vector icon map

All icons are 24dp vector drawables with 1.75dp rounded strokes. Their white source paths are tinted by the active [legacy label] theme; the three control-center icons extend the nine primary interface icons.

| Resource | Where it is used |
|---|---|
| `[legacy label]_ic_back` | Chat and profile action-bar back buttons |
| `[legacy label]_ic_call` | Chat header call button and calls shortcuts |
| `[legacy label]_ic_emoji` | Emoji-button static fallback |
| `[legacy label]_ic_attachment` | Chat composer attachment button |
| `[legacy label]_ic_send` | Chat composer send button |
| `[legacy label]_ic_mic` | Voice-recording and microphone states |
| `[legacy label]_ic_new_chat` | Main dialogs floating new-chat button |
| `[legacy label]_ic_saved` | Saved Messages menu entries |
| `[legacy label]_ic_search` | Main and chat search controls |
| `[legacy label]_ic_settings` | [legacy label] control-center navigation and settings shortcut |
| `[legacy label]_ic_ghost` | AyuGram/ghost feature categories in [legacy label] settings |
| `[legacy label]_ic_checks` | Settings-conflict check row |

The original nine separate icon assets were not present in the project or available Library files, so this vector set was recreated from the written specification and wired into the corresponding controls.


## Account security and hidden accounts
- The [legacy label] control center exposes a dedicated `Защита аккаунтов` entry.
- It reuses the pinned upstream `NekoPasscodeSettingsActivity` and `PasscodeHelper` instead of introducing a second password store or duplicate lock logic.
- Existing native behavior includes per-account passcodes, optional account hiding after a passcode is set, panic code support, and per-account panic/logout policy.
- The native manager requires the app-level Telegram passcode to be enabled first; if it is not enabled, the existing screen directs the user to Telegram privacy/passcode settings. This prerequisite must be made clear in UX and tested.
- Hiding an account removes it from the account picker; it is not server-side account deletion and does not protect data from a rooted/compromised device. Do not describe it as cryptographic vault protection.
- Acceptance checks still required: set/remove passcode for one account, hide/unhide it, switch away from a hidden selected account, verify panic-code behavior, ensure removing a passcode also clears its hidden flag, and verify no account can be stranded without a visible route back.
- Source integration is present on feature branch `[legacy label]/account-security-entry`; it is not yet merged into development or device-verified.


## Composer implementation guard
- The source-level view/gesture map and acceptance checklist are maintained in `docs/COMPOSER_AUDIT.md`.
- Mic/round-video currently share one native gesture state machine. Any visual separation must preserve delegate-based mode switching, recording, cancel, lock, scheduled send and accessibility. Separate microphone/video controls are not yet implemented.


## Account passcode security limitation
- Pinned upstream `PasscodeHelper` stores a salted single-SHA-256 hash in SharedPreferences; it is not a memory-hard KDF or a Keystore-backed vault.
- Treat account passcode/hide as an application-level convenience/privacy barrier, not protection against a rooted or compromised device or offline guessing after preference extraction.
- Any future hardening must preserve verification of legacy hashes and include an explicit migration/recovery path before replacing the upstream format.

- System animation disable is respected through `ValueAnimator.areAnimatorsEnabled()` on API 26+; older Android uses the explicit Abysside reduced-motion setting.
