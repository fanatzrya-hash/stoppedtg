# Bottom navigation action-selection audit

Date: 2026-11-10
Branch: `abysside/exteragram-base`

## Scope

This audit records the exact current architecture before expanding the six-button navigation editor. It is deliberately separate from the older seven-action panel drafts. The approved target remains six icon-only slots in the existing floating glass capsule.

## Verified current implementation

### Six native tabs

- `MainTabsUiHelper.getAureliaTabOrder()` reads a saved six-element permutation from SharedPreferences (`aurelia_ui` / `nav_tab_order`).
- Invalid, duplicated, missing or out-of-range values fall back to `{0,1,2,3,4,5}`.
- `setAureliaTabOrder()` accepts only a valid permutation of six slots; reset removes the preference.
- The guarded `MainTabsActivity` patch defines the native slot order `{INDEX_CHATS, INDEX_FEED, INDEX_CONTACTS, INDEX_SETTINGS, INDEX_CALLS, INDEX_PROFILE}` and iterates the saved permutation. Thus the current editor changes order only; it cannot replace a native tab with another action.
- The Arabic settings dialog is `ترتيب أزرار التنقل` and currently offers up/down movement plus save/reset.

### Three separate quick-action bubbles

- `MainTabsUiHelper.QuickActionController` separately creates floating buttons for Saved Messages, Archive and Plugins.
- Preferences: `nav_quick_saved` (default true), `nav_quick_archive` (default false), `nav_quick_plugins` (default true), and `nav_quick_shimmer` (default true).
- The quick buttons are 42dp circles placed above the capsule, not members of the six tab slots.
- They are shown only when the iOS/floating navigation style is active and the native bottom navigation is visible.
- Click behavior is native: Saved Messages opens `ChatActivity` for the selected account's own user ID; Archive opens `DialogsActivity` with folder ID 1; Plugins opens `PluginsActivity`.
- The quick-action controller attaches buttons to the existing tabs wrapper and uses layout listeners; it does not poll the view tree.

### Settings surface

- `AureliaSettingsActivity` has separate checkboxes to show/hide the three quick bubbles and a separate row for reordering the six existing tabs.
- There is currently no six-slot action picker and no per-slot size setting.

## Key architecture conclusion

The current UI contains two different concepts that must not be conflated:

1. Six actual native tab slots, whose fragment/tab behavior is owned by `MainTabsActivity` and `MainTabsLayout`.
2. Up to three optional shortcut bubbles, whose click behavior is owned by `QuickActionController` and whose visibility is controlled separately.

Simply adding Saved/Archive/Plugins IDs to the existing `nav_tab_order` would be unsafe: the saved array is currently interpreted as indices into the six-element native `displayOrder`. A value outside 0..5 would be invalid and could break tab construction. Likewise, moving quick bubbles into the bar requires a real navigation item/view with correct selected state, accessibility, click semantics, and account/folder handling; changing only the overlay's X/Y coordinates is not enough.

## Safe implementation sequence

1. Define a stable six-slot action schema with explicit IDs, not positional integers. Initial candidate pool: Chats, Feed, Contacts, Settings, Calls, Profile, Saved Messages, Archive and Plugins.
2. Keep a migration path from the existing `nav_tab_order` six-index permutation to six native action IDs. Do not discard user order.
3. Inspect the pinned upstream `MainTabsActivity`/`MainTabsLayout` construction, adapter/view type and click-routing APIs at commit `c83765c4151d50ba514325ddf0a3262769729dc6` before adding mixed native/shortcut slots.
4. Add one native item factory/dispatcher that can render either a native tab or one of the three additional destinations. Ensure duplicate actions are prevented or explicitly handled.
5. Add an Arabic editor for six slots: choose action, move up/down, restore defaults. Preserve icon-only presentation.
6. Add a per-slot icon-size preference only after determining the real tab-item icon view and minimum touch target. Keep accessible hit area at least 48dp; scale the glyph independently if the upstream layout allows it.
7. Remove/hide the old floating shortcut bubble automatically when the same action is assigned to a slot, so Saved/Archive/Plugins do not appear twice.
8. Validate selected-state rules, back stack, selected-account Saved Messages, Archive folder semantics, plugin destination, rotation/recreation and persistence. Then run CI and device tests.

## Explicit non-goals / safeguards

- Do not blindly copy the historical seven-action ZIP patches.
- Do not ship CompactNavPlus as a runtime plugin or use its DEX/reflection loader.
- Do not alter the existing Telegram/ExteraGram navigation structure globally.
- Do not claim size/reorder/action selection works until the APK builds and a device test passes.
- Do not add extra labels below icons; keep the requested icon-only style.

## Current status

- Six native-tab reorder: implemented in source; included in successful Debug ARM64 run `42868731335`; device behavior unverified.
- Saved/Archive/Plugins bubbles: implemented separately; source-level behavior inspected; device behavior unverified.
- Six-slot arbitrary action selection: not implemented.
- Per-button size: not implemented.
- Hide-on-scroll: source code contains a threshold behavior in the earlier audit, but runtime remains unverified.

## Source files inspected

- `custom/overlay/TMessagesProj/src/main/java/app/exteraless/appearance/MainTabsUiHelper.java`
- `custom/overlay/TMessagesProj/src/main/java/app/exteraless/settings/AureliaSettingsActivity.java`
- `custom/apply_aurelia_patches.py` (guarded `MainTabsActivity` display-order insertion)
- Pinned upstream source: `exteraless/exteraless` commit `c83765c4151d50ba514325ddf0a3262769729dc6` (checked out by the build workflow; upstream source is not vendored into the overlay repository).
