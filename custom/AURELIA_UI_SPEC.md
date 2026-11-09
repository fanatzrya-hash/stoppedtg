# Aurelia 1.0 — implementation contract

This document is the acceptance contract for the unified client. It is not a claim that these features are already implemented.

## Visual system
- Background #000000; surfaces #1C1C1E; secondary surface #232323.
- Main text #FFFFFF; secondary #8E8E93; cream accent #F2E6D8.
- One bundled sans-serif family and one vector icon family across the app.
- No blue/purple accents, rainbow icon sets, or replacement of ExteraGram/AyuGram identity icons.
- Shared radii, spacing, strokes, typography scale and motion timings.

## Performance policy
- Blur is optional and never a dependency for legibility.
- Enable blur only on Android 12+ when the device is not low-RAM and system battery saver is off.
- Otherwise use opaque graphite surfaces with the same geometry, border and contrast.
- Re-evaluate when returning to foreground so battery-saver changes take effect without a restart.
- Avoid infinite high-frequency animations; pause decorative motion when detached or app is backgrounded.

## Aurelia Control Center
Top-to-bottom structure:
1. Header with Aurelia identity and restrained iridescent gradient.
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
- Panel enter/exit: short fade + restrained translation, interruptible.
- Mic/send transition: crossfade/scale without changing click targets or handlers.
- Buttons: subtle press feedback; respect Android animator/reduced-motion settings.
- Main screen header: fade and translate out while scrolling down; restore while scrolling up. Keep list content geometry stable and avoid scroll jumps.

## Responsive layout
Validate compact 360dp-class phones and wide layouts. Use bounded content widths, safe insets, wrapping/ellipsizing and minimum touch targets. Never solve overflow by shrinking text below readable sizes.

## Packaging
Keep ARM64 as the primary target. Include only required native ABIs/resources in the primary APK; optional universal build can be separate. APK size is a measured outcome, not an artificial target. Report actual APK size and included ABI/features.
