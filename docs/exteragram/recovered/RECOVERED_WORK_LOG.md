> Historical snapshot recovered 2026-11-12. Preserved for completeness; not current status or approved source code. Verify against the active branch before acting. Legacy identity labels are neutralized.

---

# Abysside — журнал работ

Последнее обновление: 2026-11-11
Репозиторий: `fanatzrya-hash/stoppedtg`
Ветка: `[legacy label]/development`

## Постоянные правила
1. Каждое изменение фиксировать с файлами, целью, commit SHA и проверкой.
2. Любую ошибку, включая документационные несоответствия, заносить в `ISSUE_LOG.md`.
3. Не закрывать задачу без проверяемого результата.
4. Не объявлять APK готовым без успешного upload и видимого artifact.
5. Не помещать Telegram API ID/hash, Firebase secrets, keystore или пароли в Git.
6. После существенных изменений синхронизировать `RESUME.md`.

## 2026-11-11 — восстановление и продолжение разработки

### Репозиторий
- Репозиторий: `fanatzrya-hash/stoppedtg`.
- Рабочая ветка: `[legacy label]/development`.
- Upstream ExteraGram закреплён на `c83765c4151d50ba514325ddf0a3262769729dc6`.
- На момент текущей проверки HEAD ветки: `03361ecaacf54a8cd1fb4019b80253d1a3af1b22` (обновление документации после исправления CI workflow).
- Код приложения находится в `custom/overlay/`; guarded patch script — `custom/apply_[legacy label]_patches.py`.

### Предыдущие блокеры и исправления
- BUG-001: повторное объявление `prefs` исправлено в `[legacy label]Performance.java`, commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`. Validation #120 (`43036510944`) успешен.
- BUG-002: удалён необязательный Ccache action, который блокировал сборку при DNS/apt outage. Commit `5fb082bbde280705041e312d59d326c56f3b6db5`.

### Android Build #252 — фактическое состояние
- Run: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43042776842
- Build SHA: `5fb082bbde280705041e312d59d326c56f3b6db5`.
- Успешно: checkout конфигурации, checkout pinned upstream, overlay, проверка синтаксиса patch script, применение патчей, JDK 21, Python 3.11, Chaquopy setup, Gradle setup.
- На 2026-11-11 14:55 UTC выполняется `Set up Android SDK`.
- Ожидают: native build tools, SDK configuration, `:TMessagesProj:assembleDebug`, Upload APK.
- Artifact list пока пуст; это не означает upload failure, так как шаг ещё не достигнут.

### Аудит исходников и спецификации
- Проверены workflow build и validation, patch script, `[legacy label]Performance.java`, `[legacy label]Style.java`, `[legacy label]WallpaperDrawable.java`, `[legacy label]ProfileHeroOverlay.java`, `[legacy label]ChatSurface.java`, UI specification.
- В Build #252 шаги overlay и patch script уже прошли успешно; это подтверждает применение guarded patches, но не Java/Kotlin compilation.
- Спецификация `custom/[legacy label]_UI_SPEC.md` честно помечает незавершённые части: полный composer, responsive/device checks, профильные stats/media cards, унификация остальных экранов, разрешение конфликтов настроек, avatar upload, измеренная оптимизация plugin startup.
- Никакие новые функции не объявляются завершёнными только по наличию исходников.
- В ходе этого аудита код приложения не менялся: не добавлять непроверенный риск в текущий build candidate.

### Документация
- Обнаружена устаревшая точка остановки в трёх журналах (DOC-001): они ссылались на старый HEAD и неверно описывали стадию Build #252.
- Обновляются `ISSUE_LOG.md`, `WORK_LOG.md`, `RESUME.md` с единым фактическим состоянием.

## Следующие приоритеты
1. Дождаться завершения Build #252; при ошибке извлечь полный лог упавшего шага, записать точный путь/причину и исправить.
2. При успехе проверить artifact name, размер, срок хранения и фактический APK.
3. Проверить следующий Validation run отдельно, не переносить SUCCESS с другого SHA.
4. После получения APK — установка и запуск на Android-устройстве.
5. Дальше закрывать оставшиеся пункты спецификации небольшими изолированными изменениями с CI-проверками.
6. По plugin startup сначала собрать timings на реальном устройстве; не делать оптимизацию вслепую.


## 2026-11-11 — обновление Build #252
- Повторная проверка подтвердила: Android SDK setup завершился SUCCESS.
- Текущий шаг `Install native build tools` всё ещё `in_progress`; Gradle build и artifact upload ещё не начались.
- Код не менялся, чтобы не отменять/не загрязнять текущий build candidate.


## 2026-11-11 — исправление BUG-003 и новый build candidate

### Разбор Build #252
- Android Build #252 (`43042776842`) завершился FAILURE на `Install native build tools`; все этапы до него, включая Android SDK setup, прошли.
- Лог подтвердил DNS failure Ubuntu apt mirror: `Temporary failure resolving 'azure.archive.ubuntu.com'`; установка `nasm` завершилась кодом 100.
- Gradle и Upload APK не запускались; artifact отсутствует.

### Проверка необходимости NASM
- В pinned upstream `TMessagesProj/jni/CMakeLists.txt` архитектуры `arm64-v8a`/ `armeabi-v7a` используют обычный NDK ASM; остальные ABI выбирают `ASM_NASM`.
- Upstream ExoPlayer FLAC README указывает NASM как зависимость для x86 assembly optimizations.
- Текущий CI default — `arm64-v8a`; поэтому установка NASM не нужна на основном пути.

### Исправление
- Файл: `.github/workflows/build-android.yml`.
- Изменено: шаг переименован в `Install NASM for x86 native builds` и выполняется только для `NATIVE_TARGET == universal` или `x86_64`.
- Для ARM64 шаг пропускается, устраняя apt/DNS зависимость без отключения native compilation.
- Commit: `a168dc2906da12d221458cdd1a4f8f609fdb08c9`.
- Commit автоматически инициирует новый Android Build; проверить его шаги и artifact. Код приложения не менялся.


### Android Build #253 — автоматическая проверка BUG-003
- После workflow commit `a168dc2906da12d221458cdd1a4f8f609fdb08c9` автоматически запущен Build #253 (`43050460442`).
- На последней проверке выполняется checkout закреплённого upstream; job `130625822652` in_progress.
- Шаг conditional NASM install ещё pending. Проверить, что он пропущен на ARM64, затем проследить SDK, Gradle assembleDebug и artifact upload.
- Код приложения не менялся; изменён только workflow, чтобы не вмешиваться в исходники до получения APK.


## 2026-11-11 — Build #253 продвинут до Gradle assembleDebug

### Проверка workflow
- Run #253: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43050460442
- Build SHA: `a168dc2906da12d221458cdd1a4f8f609fdb08c9`; job ID: `130625822652`.
- Успешно: checkout config и pinned upstream, project overrides, py_compile, guarded patch application, JDK 21, Python 3.11, Chaquopy, Gradle, Android SDK setup и SDK configuration.
- Условный шаг `Install NASM for x86 native builds` имеет conclusion `skipped` на default ARM64 — именно ожидаемый результат исправления BUG-003.
- Текущий шаг: `:TMessagesProj:assembleDebug` — `in_progress`.
- Upload APK ещё pending; artifact list пуст. APK не объявлять доступным.

### Инженерная проверка исходников
- Повторно прочитаны acceptance contract `custom/[legacy label]_UI_SPEC.md`, control center, conflict scanner, performance policy и chat surface.
- Вывод: conflict scanner read-only и безопасен, но пока только сообщает совпадающие ConfigItem keys; UI разрешения конфликтов не реализован и автоматическое изменение значений запрещено.
- Вывод: plugin startup timing instrumentation уже добавлена guarded patch script: rescan duration, per-plugin load duration, total plugin load duration, native hook init и Python loader import. Оптимизацию/параллелизацию не делать до реальных измерений на устройстве.
- Визуальные toggles не считать завершёнными без runtime проверки. Остаток из acceptance contract остаётся обязательным: полный composer, account lock/hide, profile stats/media cards, унификация экранов, conflict resolution, responsive/device checks, avatar high-res upload и startup optimization.

### Следующее действие
1. Дождаться результата Gradle assembleDebug Build #253 и прочитать failure logs при необходимости.
2. При успехе подтвердить Upload APK и artifact metadata.
3. После закрытия текущего build candidate начать следующий изолированный кодовый блок; не отменять текущую сборку новыми overlay/workflow коммитами.


## 2026-11-11 — блок SEC-001: вход в управление защитой аккаунтов

### Аудит upstream
- Просмотрены pinned upstream `DrawerAccountPickerView.java`, `PasscodeHelper.java`, `NekoPasscodeSettingsActivity.java`, `UserConfig.java` и смежные файлы.
- Найдено, что upstream уже содержит per-account passcode и hide logic: `PasscodeHelper.isAccountHidden()`, `setHideAccount()`, `setPasscodeForAccount()`, `removePasscodeForAccount()`; account picker исключает hidden accounts.
- Native manager даёт настройку индивидуального passcode, hide, allow-panic и panic code. Перед использованием нужен основной Telegram passcode.
- Принято архитектурное решение: reuse upstream manager; не писать второй passcode/hash implementation.

### Реализация
- Создана изолированная ветка `[legacy label]/account-security-entry`, чтобы не прерывать активный Build #253 в `[legacy label]/development`.
- В `[legacy label]SettingsActivity.java` добавлен пункт «Защита аккаунтов» в раздел приватности, который открывает `NekoPasscodeSettingsActivity`.
- Добавлена проверка feature hook в `.github/workflows/validate-[legacy label].yml`.
- Acceptance contract расширен: prerequisite, границы безопасности и обязательные сценарии.
- Commits: code `bdb010808cda1cac996fd48c097749ed484e8803`; validation `9e85f8f90666d1a7d5c9de54a7e680ea3578372e`; spec `0780c28a66dffad213cddfc111c4d7f399f9d3ab`.

### Проверки и ограничения
- Source anchors заменялись только при точном совпадении одного ожидаемого фрагмента.
- Подтверждено чтением upstream, что вызываемый activity существует и реализует native flow.
- Build #253 в основной ветке не затрагивался.
- Пока не выполнены: CI PR validation, Android Java compilation для новой строки, установка на устройство и функциональные тесты lock/hide/recovery.
- Не заявлять, что сама функция защиты уже протестирована. На текущем этапе добавлен вход в существующую реализацию.


### Результат source validation SEC-001
- PR #4 открыт как draft: https://github.com/fanatzrya-hash/stoppedtg/pull/4.
- Validation run #121 (`43051657700`) завершился SUCCESS; проверены overlay apply, patch script syntax, guarded patches, required hooks и `git diff --check`.
- Валидированный head на момент run: `e016fae31b0022da86328f8cbdfab10d2fddd8cb`.
- Android compilation и device behavior ещё не проверены. PR не сливать до проверки основной сборки и соответствующих acceptance сценариев.


## 2026-11-11 — COMPOSER-001: аудит архитектуры нативного composer

- Проверен pinned upstream `ChatActivityEnterView.java` и реальные hierarchy/gesture callbacks.
- Установлено, что mic/video — единый native `audioVideoButtonContainer` с режимным переключением через delegate, 150ms hold, cancel-by-horizontal-slide и lock-by-vertical-slide.
- `sendButton` и `cancelBotButton` — отдельные native controls; attachment, emoji, AI Editor и rich draft тоже имеют отдельные callbacks/state.
- Вывод: четыре независимые кнопки нельзя добавить поверх старого UI без изменения state machine; это риск для voice/video recording, scheduled send, cancel/lock, permissions и accessibility.
- Создан `docs/COMPOSER_AUDIT.md` (commit `2312a3ef346e02ab07027d5c2b59ee1e233253aa`) с точной картой, безопасной последовательностью и acceptance checklist.
- Код composer не менялся в этом проходе. Следующий шаг — отдельный refactor с сохранением delegate APIs и device tests.


### SEC-002 — UX-подсказка prerequisite
- Добавлен динамический subtitle для строки «Защита аккаунтов»: если `SharedConfig.passcodeHash` пуст, показывается «Сначала включите пароль приложения»; иначе — доступные per-account возможности.
- Причина: native manager требует основной app passcode и показывает собственный bulletin, но control center должен объяснять prerequisite до перехода.
- Добавлена grep-проверка текста подсказки в validation workflow.
- Commits: `450840470abc7e94b88fb07cc07351213e2f18cd`, `7cf837d4c07b47f0b21ed6e7ac9cb1d4a8aff283`.


### Validation run #129 — account security assertions
- Run #129 (`43052363096`) завершился SUCCESS на SHA `7cf837d4c07b47f0b21ed6e7ac9cb1d4a8aff283`.
- Успешно проверены: overlay/patch syntax, guarded patch application, [legacy label] hooks, native Neko passcode manager entry, passcode setup call, hide flag semantics, account picker exclusion of hidden accounts, app-passcode prerequisite hint, generated source diff.
- Это source validation; Android Java compilation и device flow ещё не выполнены.


### SEC-003 — аудит криптографической стойкости account passcode
- Проверен алгоритм в upstream `PasscodeHelper.java`: один salted SHA-256, salt 16 bytes, значение сохраняется в SharedPreferences.
- Это не memory-hard KDF и не Keystore-backed vault; слабый пароль может быть атакован offline при извлечении prefs.
- Нельзя незаметно менять алгоритм: требуется backward-compatible migration и recovery plan, иначе существующие аккаунты могут быть заблокированы.
- Зафиксировано в ISSUE_LOG; на данном этапе только документирование, без рискованной модификации upstream.


## 2026-11-11 — MOTION-001: системное reduced-motion поведение
- Аудит показал, что декоративный shimmer учитывал только локальный toggle `reduce_motion`, не системный выключатель анимаций Android.
- Исправлен `[legacy label]Performance.isReducedMotion(Context)`: пользовательский toggle остаётся главным, на API 26+ дополнительно учитывается `ValueAnimator.areAnimatorsEnabled()`.
- `shouldAnimateShimmer` использует централизованный reduced-motion gate; это распространяется на composer/dialog outlines и tabs, которые используют эту политику.
- На Android ниже API 26 сохраняется fallback на явную настройку Abysside.
- Добавлены validation greps. Commits: `a91448958d8cc25cceb9a90f6b79a3d4833b282d`, `67927313ada9acb65123fd17eb50a7b76ec94aef`.
- Runtime/device проверка системного "Remove animations" ещё нужна.


## 2026-11-11 — Abysside identity migration and new plugin intake

- User clarified that all legacy project branding and names must be removed; product identity is Abysside only.
- Created branch `abysside/identity-cleanup` from source head `6d8a858bd342b3d0e95bc80f0fe769f2f7620c33` so the two running Android builds are not cancelled by new commits on their branch.
- Added `docs/IDENTITY_MIGRATION.md` with a verified inventory, safe migration order, provenance/licensing exception and acceptance criteria.
- Located the bottom navigation capsule implementation at `custom/overlay/TMessagesProj/src/main/java/app/[historical source fork]/appearance/MainTabsUiHelper.java`. It controls a 60dp floating graphite-glass capsule, side insets, safe-area spacing, icon-only alignment, selection scaling and blur-backed scrim. This is the existing code reference for Abysside's bottom navigation; it is not a standalone plugin.
- Audited the user-supplied Light Dialog Cards 1.5.1 plugin and added `research/plugins/LIGHT_DIALOG_CARDS_AUDIT.md`. SHA-256: `0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5`.
- Plugin audit found Python plugin-host hooks on DialogCell drawing/update/online state, blur and animated pearl/rainbow borders, bounded caches and a two-worker executor. It cannot be copied directly into the Android app; port native drawing behavior only after mapping exact hooks and preserving dialog states.
- Original plugin source remains attached to the conversation; a repository-native source archive still needs to be added separately. Do not claim the original plugin file has been committed to GitHub yet.
- Current Android Build #253 (`43050460442`) and PR Build #262 (`43052899635`) were both still in Gradle `Build debug APK`; neither had an artifact at the latest check.


### Follow-up — product-facing documentation cleanup

- Replaced the root README with Abysside-only product identity and current engineering rules (commit `4348d996f6b6c8f2933c7ed2a0fc65ee15c2e5da`).
- Replaced the overlay README with Abysside terminology and current source-overlay rules (commit `df40028514600f95d4f0d55b8e018cc41116dd94`).
- Added `custom/ABYSSIDE_UI_SPEC.md` as the clean product UI contract (commit `1a20d1d382f6d00848641bb36aa48374d58cb044`). The old specification file has not yet been deleted; source/class/resource renaming is still pending.
- Added `docs/THIRD_PARTY_NOTICES.md` to isolate pinned source provenance, GPL-3.0 obligations and the plugin's unresolved license status (commit `b4eaaa579f1f12d5ace319211bca92377907d5c7`). Required attribution and license notices must not be removed.
- The original plugin bytes have not yet been committed as a raw repository file; the uploaded conversation attachment remains the source of truth, with its SHA-256 recorded in the plugin audit.
