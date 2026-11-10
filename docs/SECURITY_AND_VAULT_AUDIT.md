# Abysside account privacy and Hidden Vault — source audit

Date: 2026-11-10

## What is actually implemented in the current pinned upstream

### Per-account passcodes and hidden-account flags

Upstream source:
- `tw/nekomimi/nekogram/helpers/PasscodeHelper.java`
- `tw/nekomimi/nekogram/settings/NekoPasscodeSettingsActivity.java`

Verified behavior:
- `NekoPasscodeSettingsActivity` enumerates accounts with an existing current user.
- Selecting an account opens actions for panic allowance, set/edit per-account passcode, remove per-account passcode, and (when a passcode exists) a hide-account toggle.
- The hide toggle calls `PasscodeHelper.setHideAccount(account, hide)`.
- `PasscodeHelper.isAccountHidden(account)` only returns true when that account has a passcode and its `hide{account}` preference is true.
- The activity itself requires the app-wide passcode first (`SharedConfig.passcodeHash.length() > 0`). If it is not set, the user is sent to the standard Privacy Settings passcode row.
- A panic code is supported through the special `Integer.MAX_VALUE` account key.

### Current Abysside wrapper and bulk actions

- `AbyssideHiddenVaultActivity` currently subclasses `NekoPasscodeSettingsActivity` and only changes the action-bar title to `خزنة الحسابات المخفية`. It is an Arabic-branded entry point, not a bespoke Vault UI.
- The global-lock row in `AureliaSettingsActivity` opens `PrivacySettingsActivity`, where the upstream app-wide passcode is managed.
- `hideAllAccounts()` checks every activated account. If any account lacks its own passcode, it refuses the bulk hide and directs the user to the Vault. Otherwise it hides every activated account and calls `switchToVisibleAccount`.
- `showAllAccounts()` clears the hide flag for all account slots.
- This means individual account passcodes, per-account hide toggles, panic/recovery settings and bulk hide/show are already backed by upstream APIs. They are not new custom Abysside authentication code.

## Security limitations (must be communicated honestly)

- `PasscodeHelper` stores per-account salted SHA-256 hashes and salts in the `nekopasscode` SharedPreferences file. It does not store the raw passcode.
- The observed hash construction is a single SHA-256 operation over salt + passcode + salt; it is not a modern memory-hard password KDF such as Argon2id or scrypt.
- The passcode/hide flag gates access and account visibility; it does **not** encrypt Telegram account databases, cached media, local files or backups at rest.
- Do not describe the existing hidden-account mechanism as an encrypted vault or forensic-grade protection.
- Do not add a second password store or custom cryptography until the threat model and platform keystore integration are designed and tested.
- The upstream settings screen uses locale resources for many strings, so the full inherited passcode screen is not guaranteed to remain Arabic when Android's system language is not Arabic. This remains a localization task.

## Next implementation steps

1. Keep the verified upstream passcode APIs as the security foundation; do not duplicate password storage.
2. Build a distinct Abysside Vault presentation around the existing per-account APIs: visible/hidden status, per-account lock status, hide/show actions, and safe recovery.
3. Make bulk hide/show reversible and confirm the behavior when the final visible account would be hidden. Verify panic-code recovery and account switching.
4. Audit every inherited string and provide Arabic custom labels/descriptions where required.
5. Test passcode creation, verification, lockout, hide/unhide, app restart, account switching, app-wide passcode, panic code and all-account hide on a real device.
6. Explicitly separate UI hiding, app passcode gating and any future data-at-rest encryption in both code and user-facing copy.

## Current status

- Existing upstream per-account passcode/hide: present in source; device behavior not yet tested in this project.
- Abysside Hidden Vault title wrapper: present.
- Bulk hide/show: present in Abysside settings code; device behavior not tested.
- Bespoke Vault UX: not implemented.
- Stronger encrypted local vault: not implemented and must not be implied.
