# Navigation and branding source audit — 2026-11-10

## Existing implementation discovered (do not rebuild from zero)

The active branch already contains these native overlay sources:
- `custom/overlay/TMessagesProj/src/main/java/app/exteraless/appearance/MainTabsUiHelper.java`
- `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaChatSurface.java`
- `custom/overlay/TMessagesProj/src/main/java/app/exteraless/settings/AureliaSettingsActivity.java`
- `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/LauncherIconController.java`

The bottom navigation helper already provides a floating capsule path with a 60dp target height, bounded width, side insets, internal padding, radius, blur/stroke hooks and compose FAB offset. The UI spec says six icon-only tabs are intended. This is existing code, not yet device-verified.

The current control center is a real native settings activity with persisted SharedPreferences keys for graphite mode, shimmer, reduced motion, scroll header, experimental effects and blood-eye style. It has separate row groups for appearance, chat, privacy, Ayu-related features, animations and experimental controls. It currently uses the English title/search prefix "abysside"/"Aurelia" and is not yet compliant with the user's new Arabic-only visible-text requirement.

The current launcher icon controller has multiple existing launcher icon variants; the default maps to the old Aurelia/Exteraless eye resources. Do not overwrite icon resources until the newly supplied exact eye image is integrated and verified in adaptive icon previews.

## Integration plan for the supplied CompactNavPlus reference

Use the plugin only as a behavioral reference:
- Map its Saved / Archive / Plugins destinations to the existing native Telegram tab model.
- Keep native tab click handlers and account/folder behavior intact.
- Port only useful geometry, ordering, button sizing and animation lifecycle ideas.
- Keep any shimmer animation lifecycle-bound to attached views and pause it in background/reduced-motion/low-RAM conditions.
- Do not add the plugin's dynamic DEX loading or repeated reflection scans to the core application. Native Java implementation is preferable.
- Do not add new labels under the floating icon tabs if the existing design contract remains icon-only. Arabic accessibility descriptions and Arabic settings names are still required.

## Next implementation sequence

1. Integrate the exact user-supplied eye image as the launcher artwork and generate adaptive foreground/background/monochrome resources without altering the source file.
2. Rename visible app identity and all custom control-center strings to Arabic (including the current English search prefix/title); retain AyuGram and Extera brand names only where they are proper product names, with Arabic surrounding text.
3. Reconcile the current native floating navigation with the uploaded plugin's behavior; avoid plugin-runtime loading and preserve the app's native navigation/account semantics.
4. Inspect and reconcile earlier composer work from historical branches before touching the current composer.
5. Add/verify the three distinct settings areas (AyuGram, Extera, Abysside) and the hidden-account/vault workflow.
6. Run guarded source validation and an Android build after each coherent code milestone. Record commit SHA and workflow result here and in PROJECT_STATE.md.
