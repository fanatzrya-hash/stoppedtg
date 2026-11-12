> Historical snapshot recovered 2026-11-12. Preserved for completeness; not current status or approved source code. Verify against the active branch before acting. Legacy identity labels are neutralized.

---

# Abysside — точка продолжения работы

Обновлено: 2026-11-11 15:43 UTC

## Репозиторий
- Repo: `fanatzrya-hash/stoppedtg`.
- Branch: `[legacy label]/development`.
- HEAD на момент последней проверки: `532d62d795724662b1f42f7a29bfc2855dbbd27b` (документационный коммит будет обновлён после записи этого файла).
- Pinned upstream: `c83765c4151d50ba514325ddf0a3262769729dc6`.
- Кодовые overlay-файлы: `custom/overlay/`; guarded patch script: `custom/apply_[legacy label]_patches.py`.

## Текущая сборка — Android Build #253
- URL: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43050460442
- Run ID: `43050460442`; build SHA: `a168dc2906da12d221458cdd1a4f8f609fdb08c9`; job ID: `130625822652`.
- Подтверждённые SUCCESS: checkout config/upstream, overlay, patch script syntax, patch application, JDK 21, Python 3.11, Chaquopy, Gradle setup, Android SDK setup, SDK configuration.
- `Install NASM for x86 native builds`: SKIPPED на ARM64, ожидаемое поведение после BUG-003 fix.
- На 15:43 UTC: `:TMessagesProj:assembleDebug` — IN_PROGRESS; Upload APK pending; artifact list пуст.
- Не сообщать, что APK готов, пока Gradle и Upload APK не SUCCESS и artifact не обнаружен.

## Журналы и спецификация
- Ошибки: `docs/ISSUE_LOG.md`.
- История задач: `docs/WORK_LOG.md`.
- Точка восстановления: `docs/RESUME.md`.
- Acceptance contract: `custom/[legacy label]_UI_SPEC.md`.

## Последние исправления
- BUG-001: повторное объявление prefs исправлено; commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`; compile-level confirmation ожидает текущую сборку.
- BUG-002: необязательный Ccache action удалён; commit `5fb082bbde280705041e312d59d326c56f3b6db5`.
- BUG-003: NASM install ограничен x86/universal; commit `a168dc2906da12d221458cdd1a4f8f609fdb08c9`; ARM64 skip подтверждён Build #253.
- DOC-002: устранено устаревшее описание стадии #253; текущая запись синхронизирована с Gradle assembleDebug.

## Технические наблюдения
- Conflict scanner `[legacy label]ConfigConflicts` — read-only; находит повторяющиеся ConfigItem keys, не меняет значения. Реальный UI разрешения конфликтов ещё нужен.
- Plugin timing hooks уже добавлены в patch script: rescan, per-plugin load, total load, native hooks и Python loader import. Не оптимизировать вслепую; нужны реальные device logs.
- Наличие toggle не доказывает работоспособность функции; проверять реальное действие и сохранение состояния.

## Оставшиеся задачи — выполнить все
1. Полный composer с сохранением Telegram recording/send/cancel/lock/schedule/reply/edit handlers.
2. Скрытие аккаунтов и локальная блокировка доступа к выбранному аккаунту/аккаунтам; спроектировать без имитации серверной защиты.
3. Профиль: stats strip, media/group cards.
4. Унификация context menus, reactions, search, calls, dialogs, bottom sheets, login, notifications.
5. UI разрешения конфликтов конфигурации — только после проверки key/default/storage/runtime; никаких автоматических сбросов.
6. Responsive checks compact 360dp и wide layouts; Android 13 и старше, low-RAM.
7. Avatar atlas high-resolution, crop/editor/upload device verification.
8. Plugin startup performance: сначала реальные timings, затем профилирование и оптимизация.
9. Проверка визуальных настроек, accessibility, reduced motion и энергосбережения.

## Порядок продолжения
1. Сначала проверить статус #253 и завершить диагностику Gradle/APK.
2. После завершения текущей сборки реализовывать задачи отдельными проверяемыми блоками.
3. Каждый дефект: точный лог/путь/причина/фикс/проверка в ISSUE_LOG.
4. Каждый значимый блок: файлы, поведение, тесты и commit SHA в WORK_LOG.
5. После каждого существенного шага синхронизировать RESUME и acceptance contract.
6. Не запускать новые overlay/workflow commits, пока они отменят активный build candidate без необходимости.
7. Не добавлять секреты, API ID/hash, keystore или пароли.

Не утверждать, что приложение готово по одному зелёному CI; установка на реальном устройстве остаётся отдельной проверкой.


## Активная feature ветка: account security entry
- Branch: `[legacy label]/account-security-entry`.
- Кодовый commit: `bdb010808cda1cac996fd48c097749ed484e8803`.
- Validation assertion commit: `9e85f8f90666d1a7d5c9de54a7e680ea3578372e`.
- Acceptance spec commit: `0780c28a66dffad213cddfc111c4d7f399f9d3ab`.
- В [legacy label] settings добавлен пункт «Защита аккаунтов», который переиспользует `NekoPasscodeSettingsActivity`.
- Upstream уже имеет per-account passcodes, account hiding и panic code. Не реализовывать дублирующую password storage.
- Требуется основной Telegram passcode. Hide исключает аккаунт из account picker; не обещать криптографическую защиту устройства.
- Следующий шаг: открыть draft PR в `[legacy label]/development`, дождаться validate workflow, проверить build #253 отдельно, затем исправить найденные compile/test failures и выполнить сценарии на устройстве.
- Acceptance: set/remove per-account passcode, hide/unhide, switch away from hidden selected account, panic code, remove passcode clears hide flag, recovery path always available.


### Последняя проверка PR #4
- PR #4 открыт draft: https://github.com/fanatzrya-hash/stoppedtg/pull/4.
- Validation run #121 (`43051657700`) SUCCESS на head `e016fae31b0022da86328f8cbdfab10d2fddd8cb`.
- Source-level checks прошли; Android compile/device acceptance pending.
- Текущий PR draft не сливать только на основании source validation.


## Composer audit checkpoint
- Подробная карта native composer: `docs/COMPOSER_AUDIT.md`.
- Upstream pinned: `c83765c4151d50ba514325ddf0a3262769729dc6`.
- Mic/video control is one native gesture/state container: tap toggles mode, 150ms hold starts recording, horizontal slide cancels, vertical slide locks. Send, bot-cancel, attach, emoji, AI Editor and rich-draft are separate controls/states.
- Do not add separate mic/video click handlers that bypass native delegate APIs. Composer implementation remains pending until acceptance checklist passes.


### Account security UX refinement
- Строка «Защита аккаунтов» теперь заранее сообщает о необходимости включить основной пароль приложения, если `SharedConfig.passcodeHash` ещё пуст.
- Code commit `450840470abc7e94b88fb07cc07351213e2f18cd`; validation assertion commit `7cf837d4c07b47f0b21ed6e7ac9cb1d4a8aff283`.
- Проверить новую validation run и Android compile; device acceptance всё ещё pending.


### Latest account security source check
- Validation run #129: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43052363096 — SUCCESS.
- Validated SHA: `7cf837d4c07b47f0b21ed6e7ac9cb1d4a8aff283`.
- Проверки подтверждают только source-level wiring и native upstream anchors. Android compile/device acceptance pending.


### Security caveat SEC-003
- Upstream per-account passcode uses salted single SHA-256 in SharedPreferences, not a memory-hard KDF/Keystore vault.
- Не обещать защиту от root/украденных prefs; не менять формат без backward-compatible migration/recovery.
- Полная оценка и возможная миграция остаются отдельной задачей.


### MOTION-001 checkpoint
- `[legacy label]Performance.isReducedMotion(context)` now combines [legacy label] preference with Android `ValueAnimator.areAnimatorsEnabled()` on API 26+.
- Shimmer uses the shared gate; legacy Android keeps the custom preference fallback.
- Code commit `a91448958d8cc25cceb9a90f6b79a3d4833b282d`; validation commit `67927313ada9acb65123fd17eb50a7b76ec94aef`.
- Await source validation and test on Android 13 plus API 25/older.


## Latest continuation — 2026-11-11

- Active work branch: `abysside/identity-cleanup` (created from `6d8a858bd342b3d0e95bc80f0fe769f2f7620c33`).
- First read `docs/IDENTITY_MIGRATION.md` before touching names or package paths. The broad rename is not yet complete.
- Plugin audit: `research/plugins/LIGHT_DIALOG_CARDS_AUDIT.md`; original supplied source SHA-256 `0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5`. Original source remains attached to the conversation and has not yet been committed as a raw GitHub file.
- Bottom capsule source of truth: `custom/overlay/TMessagesProj/src/main/java/app/[historical source fork]/appearance/MainTabsUiHelper.java`; shared design tokens: `org/telegram/ui/Components/[legacy label]Style.java`; composer surfaces: `[legacy label]ChatSurface.java`; patch anchors: `custom/apply_[legacy label]_patches.py`.
- Build #253 run `43050460442`: still in progress at latest check, Gradle assembleDebug step active, no artifact.
- Build #262 run `43052899635`: still in progress at latest check, Gradle assembleDebug step active, no artifact.
- Do not push more commits to `[legacy label]/account-security-entry` while Build #262 is running. Continue the identity migration on `abysside/identity-cleanup`.


## Latest identity cleanup progress

- Product-facing root README and overlay README have been rewritten with Abysside branding.
- Clean UI specification created at `custom/ABYSSIDE_UI_SPEC.md`; old file path and old identifiers remain to be migrated/deleted.
- Third-party source and license tracking isolated in `docs/THIRD_PARTY_NOTICES.md`.
- Plugin audit stored at `research/plugins/LIGHT_DIALOG_CARDS_AUDIT.md`; original uploaded file SHA-256 is recorded, but original bytes are not yet stored as a GitHub file.
- No Java package/class/resource/workflow rename has been completed yet. The next major task is coordinated source renaming, not another docs-only pass.
