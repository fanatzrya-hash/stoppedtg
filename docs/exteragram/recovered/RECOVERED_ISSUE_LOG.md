> Historical snapshot recovered 2026-11-12. Preserved for completeness; not current status or approved source code. Verify against the active branch before acting. Legacy identity labels are neutralized.

---

# Abysside — журнал ошибок

Последнее обновление: 2026-11-11
Репозиторий: `fanatzrya-hash/stoppedtg`
Ветка: `[legacy label]/development`

Правило: фиксировать даже небольшие ошибки и несоответствия. Для каждой записи указывать точный файл/шаг, доказанную причину, исправление и критерий закрытия. Не придумывать причины без лога.

## Открытые блокеры

### BUG-001 — повторное объявление prefs в Java

- Приоритет: P0.
- Файл: `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/[legacy label]Performance.java`.
- Метод: `shimmerAlphaMax()`.
- Причина: переменная `prefs` объявлялась повторно в одном методе.
- Подтверждение: Android Build #149, run `42592784868`, Gradle task `:TMessagesProj:compileDebugJavaWithJavac`; compiler log: `variable prefs is already defined in method shimmerAlphaMax()`.
- Исправление: commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`; удалено повторное объявление, используется существующая переменная.
- Validation #120 (`43036510944`) прошёл успешно (8 проверок).
- Статус: исправлено в исходнике; полное закрытие ожидает подтверждения компиляции в Build #252 и последующего успешного APK upload.

### BUG-002 — Ccache action блокировал build при DNS/apt outage

- Приоритет: P0.
- Файл: `.github/workflows/build-android.yml`.
- Причина: `hendrikmuhs/ccache-action@v1.2.23` устанавливал ccache через apt; runner не разрешил `azure.archive.ubuntu.com`, apt завершился кодом 100.
- Подтверждение: Android Build #251, run `43036511152`; Gradle и upload были пропущены.
- Исправление: удалены необязательный Ccache action и связанные CCACHE env vars. Кэш не должен быть блокирующим этапом.
- Commit: `5fb082bbde280705041e312d59d326c56f3b6db5`.
- Статус: изменение workflow внесено; требуется успешный build и artifact.

## Документационные дефекты

### DOC-001 — журналы и handoff содержали устаревшую точку остановки

- Приоритет: P1 (риск неверного продолжения после очистки контекста).
- Файлы: `docs/ISSUE_LOG.md`, `docs/WORK_LOG.md`, `docs/RESUME.md`.
- Причина: записи продолжали указывать Build #251/#252 на старых шагах, хотя CI уже продвинулся; RESUME ссылался на старый commit `6a56a251...`, хотя ветка содержала более поздние исправления.
- Исправление: синхронизировать три документа с фактическим HEAD и последним состоянием job; не считать промежуточные шаги завершёнными.
- Статус: исправляется этой записью; проверить commit каждого документа.

## Текущая проверка сборки

- Android Build #252: run `43042776842`, commit сборки `5fb082bbde280705041e312d59d326c56f3b6db5`.
- Проверено: checkout конфигурации и закреплённого upstream, overlay, `py_compile`, применение guarded patches, JDK 21, Python 3.11, Chaquopy, Gradle setup — SUCCESS.
- На 2026-11-11 14:55 UTC выполняется `Set up Android SDK`; native build tools, SDK configuration, Gradle assembleDebug и Upload APK ещё pending.
- Artifact list Build #252 пуст на этой проверке, поскольку upload ещё не выполнялся.
- APK не подтверждён и не готов к выдаче.

## Правила закрытия
1. Ошибка сборки закрывается только после исправления и успешного соответствующего CI шага.
2. APK считается полученным только при успешных Gradle assembleDebug, Upload APK и наличии скачиваемого artifact.
3. Физическая установка/запуск — отдельная проверка, не подменяется CI.


## Обновление Build #252 — 2026-11-11
- Шаг `Set up Android SDK` завершился успешно.
- Текущий шаг: `Install native build tools` — `in_progress`.
- `Configure Android SDK`, `Build debug APK`, `Upload APK` пока pending.
- Artifact ещё отсутствует; сборка не завершена.


### BUG-003 — NASM installation blocked the ARM64 APK pipeline on apt DNS

- **Priority:** P0 — blocks the default APK pipeline before Gradle.
- **Workflow:** `.github/workflows/build-android.yml`, step `Install native build tools`.
- **Run:** Android Build #252, run ID `43042776842`, job ID `130598681058`.
- **Exact failure:** `sudo apt-get update` could not resolve the configured Ubuntu mirror (`Temporary failure resolving 'azure.archive.ubuntu.com'`); apt then could not download `nasm_2.16.01-1build1_amd64.deb` and exited with code 100.
- **Downstream effect:** Android SDK configuration, Gradle APK build and artifact upload were skipped; artifact list is empty.
- **Root-cause check:** pinned upstream `TMessagesProj/jni/CMakeLists.txt` enables normal `ASM` for `arm64-v8a` and `armeabi-v7a`, and `ASM_NASM` only for other ABIs. The ExoPlayer FLAC README also identifies NASM as an x86 assembly optimization dependency. The default CI target is `arm64-v8a`.
- **Fix:** commit `a168dc2906da12d221458cdd1a4f8f609fdb08c9` changes the workflow step to run only when `NATIVE_TARGET` is `universal` or `x86_64`. Default ARM64 builds no longer run apt update/install.
- **Verification required:** next build must skip the NASM step for ARM64, configure SDK, run Gradle `:TMessagesProj:assembleDebug`, upload the APK and expose the artifact. This issue remains open until that evidence exists.


### Build #253 — проверка исправления BUG-003
- Новый run: `43050460442`, commit `a168dc2906da12d221458cdd1a4f8f609fdb08c9`.
- На последней проверке job `130625822652` выполняет checkout pinned upstream; шаги workflow после checkout ожидают.
- Шаг `Install NASM for x86 native builds` ещё не дошёл до выполнения. Ожидается его условный skip для default ARM64; это пока не подтверждено.
- Artifact list пока пуст; Gradle и upload не выполнялись.


## 2026-11-11 — повторная проверка Build #253

### BUG-003 — условная установка NASM: проверка пройдена для ARM64
- Run: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43050460442
- Build commit: `a168dc2906da12d221458cdd1a4f8f609fdb08c9`; job: `130625822652`.
- Подтверждено: `Install NASM for x86 native builds` завершился со статусом `skipped` на стандартной конфигурации `arm64-v8a`. Это ожидаемое поведение, а не ошибка.
- `Set up Android SDK` и `Configure Android SDK` — SUCCESS. `:TMessagesProj:assembleDebug` перешёл в `in_progress`.
- На момент записи Gradle ещё выполняется; Upload APK pending, artifact list пуст. BUG-003 устранён на уровне workflow-условия, окончательное закрытие P0 pipeline зависит от результата сборки и upload.

### DOC-002 — handoff-документы содержали устаревшие сведения о build #252/#253
- Приоритет: P1.
- Файлы: `docs/WORK_LOG.md`, `docs/ISSUE_LOG.md`, `docs/RESUME.md`.
- Причина: старые записи продолжали указывать Build #252 или ранний checkout этап Build #253 как текущий, хотя #253 уже дошёл до Gradle assembleDebug.
- Исправление: добавить точную запись о пропуске NASM на ARM64, успешном SDK setup и текущем Gradle этапе; сохранить исторические сведения о предыдущих попытках как историю, не выдавая их за текущий статус.
- Критерий закрытия: все три файла указывают один run/job/SHA и актуальный этап CI.
- Статус: исправлено в этом документальном коммите; дальнейшие обновления обязательны при смене статуса CI.


## SEC-001 — интеграция управления защитой аккаунтов в [legacy label]

- Приоритет: P1.
- Источник: pinned upstream ExteraGram `c83765c4151d50ba514325ddf0a3262769729dc6`.
- Проверены `tw/nekomimi/nekogram/helpers/PasscodeHelper.java`, `tw/nekomimi/nekogram/settings/NekoPasscodeSettingsActivity.java` и `app/[historical source fork]/drawer/DrawerAccountPickerView.java`.
- Установлено: базовая логика уже существует в upstream — индивидуальный passcode на аккаунт, скрытие аккаунта после установки passcode, panic code и настройка panic/logout policy. Drawer account picker исключает hidden accounts через `PasscodeHelper.isAccountHidden`.
- Решение: не создавать параллельное хранилище паролей и не дублировать криптографию. В [legacy label] control center добавлен переход в существующий `NekoPasscodeSettingsActivity`.
- Изменён файл: `custom/overlay/TMessagesProj/src/main/java/app/[historical source fork]/settings/[legacy label]SettingsActivity.java`; добавлена строка «Защита аккаунтов» и открытие native manager.
- Добавлены source validation assertions в `.github/workflows/validate-[legacy label].yml`.
- Acceptance contract дополнен prerequisite и тестами в `custom/[legacy label]_UI_SPEC.md`.
- Feature branch: `[legacy label]/account-security-entry`; code commit `bdb010808cda1cac996fd48c097749ed484e8803`; validation workflow commit `9e85f8f90666d1a7d5c9de54a7e680ea3578372e`; spec commit `0780c28a66dffad213cddfc111c4d7f399f9d3ab`.
- Важное ограничение: native manager требует включённый основной Telegram passcode. Скрытие убирает аккаунт из account picker, но не является серверным удалением или криптографическим хранилищем от root/компрометации устройства.
- Статус: код интегрирован в feature branch; PR validation и APK compile ещё не завершены; device verification pending. Не считать SEC-001 полностью закрытой до тестов set/remove, hide/unhide, switch-away, panic code и recovery.


### SEC-001 — source validation
- PR #4: https://github.com/fanatzrya-hash/stoppedtg/pull/4
- Validation run #121: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43051657700
- Head SHA validated: `e016fae31b0022da86328f8cbdfab10d2fddd8cb`.
- Все шаги validation SUCCESS: checkout pinned upstream, overlay apply, py_compile, guarded patch application, required-hook assertions, generated diff check.
- Это подтверждает source-level интеграцию и чистоту generated diff; не подтверждает Android compilation или поведение на устройстве.
- PR остаётся draft до Android compile/device acceptance.


## COMPOSER-001 — native composer uses a combined audio/video gesture state machine

- Приоритет: P1.
- Файл upstream: `TMessagesProj/src/main/java/org/telegram/ui/Components/ChatActivityEnterView.java`, pinned SHA `c83765c4151d50ba514325ddf0a3262769729dc6`.
- Аудит подтвердил: `audioVideoButtonContainer` содержит native touch state machine; короткое нажатие может переключать voice/round-video через `delegate.onSwitchRecordMode`, hold запускает запись, горизонтальный жест отменяет, вертикальный жест блокирует запись. Отдельно существуют `sendButton`, `cancelBotButton`, attachment, emoji, AI Editor и rich-draft preview.
- Риск: добавление двух новых иконок с прямыми MediaController/CameraController listeners может сломать запись, cancel, lock, schedule, permissions, paid-message confirmation и accessibility.
- Решение: сначала задокументировать hierarchy и acceptance checks; сохранять native delegate/state APIs, не заменять существующий gesture handler.
- Подробный аудит: `docs/COMPOSER_AUDIT.md`, commit `2312a3ef346e02ab07027d5c2b59ee1e233253aa`.
- Статус: аудит завершён; composer refactor не начат, поведение не менялось.


### SEC-002 — подсказка о предварительном включении общего пароля
- Файл: `custom/overlay/TMessagesProj/src/main/java/app/[historical source fork]/settings/[legacy label]SettingsActivity.java`.
- Причина UX-риска: native `NekoPasscodeSettingsActivity` не позволяет настраивать account passcodes, пока не включён основной Telegram passcode; без пояснения пользователь мог считать, что строка защиты не работает.
- Исправление: subtitle пункта «Защита аккаунтов» теперь проверяет `SharedConfig.passcodeHash` и показывает «Сначала включите пароль приложения» либо описание доступных возможностей.
- Validation assertion добавлен в `.github/workflows/validate-[legacy label].yml`.
- Code commit: `450840470abc7e94b88fb07cc07351213e2f18cd`; validation commit: `7cf837d4c07b47f0b21ed6e7ac9cb1d4a8aff283`.
- Статус: source change сделан; новая validation и Android compile ожидаются.


### SEC-001/SEC-002 — повторная source validation после UX-подсказки
- Validation run #129: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43052363096
- Run SHA: `7cf837d4c07b47f0b21ed6e7ac9cb1d4a8aff283`.
- Результат: SUCCESS; включая новые проверки native passcode activity, account hide flag, account picker filtering и текста prerequisite.
- Кодовая ветка после этого SHA содержит только последующие документационные изменения; Android compile/device checks по-прежнему pending.


## SEC-003 — upstream account passcode uses salted SHA-256, not a memory-hard KDF

- Приоритет: P1 security limitation (inherited upstream; not introduced by Abysside).
- Файл: pinned upstream `TMessagesProj/src/main/java/tw/nekomimi/nekogram/helpers/PasscodeHelper.java`.
- Подтверждение: `checkPasscodeHash()` computes one SHA-256 over salt + UTF-8 passcode + salt; `setPasscodeForAccount()` stores the salt and hash in `nekopasscode` SharedPreferences.
- Риск: при извлечении prefs с устройства короткий/слабый пароль может быть подвержен offline guessing. Это не эквивалент Android Keystore-backed vault или memory-hard password hashing.
- Решение на текущем этапе: не менять upstream passcode storage без миграционного плана, иначе можно заблокировать доступ к уже защищённым аккаунтам. В UI/документации не обещать защиту от root/компрометации устройства; рекомендовать уникальный длинный пароль и основной системный lock.
- Дальнейшая задача: исследовать совместимый migration design к Android Keystore/PBKDF2/scrypt/Argon2, сохранить проверку старых hashes и иметь recovery path до любой замены.
- Статус: ограничение задокументировано; код не менялся.


## MOTION-001 — decorative shimmer ignored Android system animation disable setting

- Приоритет: P1 accessibility/performance.
- Файл: `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/[legacy label]Performance.java`.
- Причина: `shouldAnimateShimmer()` учитывал только пользовательский `reduce_motion` и энергосбережение, а `isReducedMotion()` не проверял системное отключение анимаций Android.
- Исправление: централизованный `isReducedMotion(context)` теперь также проверяет `ValueAnimator.areAnimatorsEnabled()` на API 26+; shimmer gate вызывает этот метод. На старых Android сохраняется явная настройка Abysside.
- Validation assertions добавлены в `.github/workflows/validate-[legacy label].yml`.
- Commits: code `a91448958d8cc25cceb9a90f6b79a3d4833b282d`; validation `67927313ada9acb65123fd17eb50a7b76ec94aef`.
- Статус: исправление внесено; source validation и Android compile ожидаются.
