## 2026-11-10 — Зафиксирована единая идентичность ExteraGram / Abysside

- Пользователь подтвердил: исходная платформа только ExteraGram; текущее приложение только Abysside / عيون الهاوية.
- Проверены README, PROJECT, STATUS, CHANGELOG, PROJECT_STATE, workflow, настройки и навигационный helper.
- Найдены исторические внутренние обозначения в Java-классах/файлах, патчере, ключах preferences и workflow. Это технический долг, а не смена платформы; они не должны использоваться в новых пользовательских текстах.
- В текущем APK предыдущая CI-проверка подтверждала арабское launcher label. Сырой поиск по APK обнаружил остаточные строки из upstream ресурсов; конкретное место их отображения пока не установлено.
- Обновлены правила идентичности в README, PROJECT и STATUS. Исходный код в этом шаге не менялся, так как массовое переименование без полного графа ссылок может сломать guarded-патчи и сборку.
- Следующий шаг: полный поиск legacy identifiers и видимых строк, безопасное переименование внутренних компонентов в Abysside, затем CI build + resource audit.


## 2026-11-10 — Аудит архитектуры шести кнопок нижней панели

- Повторно изучены `MainTabsUiHelper.java`, `AureliaSettingsActivity.java` и участок guarded-патчера, который меняет display order в `MainTabsActivity`.
- Подтверждено, что текущая перестановка — это только permutation шести native вкладок Chats/Feed/Contacts/Settings/Calls/Profile.
- Saved Messages, Archive и Plugins сейчас являются тремя отдельными плавающими quick-action bubbles над панелью, а не элементами шести слотов. Их click handlers используют native `ChatActivity`, `DialogsActivity(folderId=1)` и `PluginsActivity`.
- Зафиксировано, почему нельзя просто добавить эти действия в старый массив `nav_tab_order`: он проверяет и использует индексы 0..5. Для безопасного расширения нужен стабильный action ID и общий item factory/dispatcher в `MainTabsActivity`.
- Подготовлен подробный план: миграция старой настройки, выбор шести действий из пула, запрет/обработка дубликатов, скрытие отдельной quick bubble при переносе действия в слот, индивидуальный размер glyph при сохранении touch target не менее 48dp, тесты back stack и account/folder semantics.
- Создан `docs/NAVIGATION_ACTIONS_AUDIT.md`; обновлены `docs/STATUS.md` и дальнейший handoff. Код приложения на этом этапе не менялся, функция произвольного выбора и размера не заявляется реализованной.

## 2026-11-10 — Скачан и проверен APK artifact 13789790888

- Скачан GitHub Actions artifact `abysside-debug-arm64-v8a`, ID `13789790888`, run [42868731335](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335), source commit `36b77bad6a90f66ba9748dc7bd7438e301397683`.
- ZIP: 105,031,694 bytes. Независимый SHA-256 `5fc4ec57ca1b9b0cc01cbbda2684bf0499c0a090e5fb0c6c3e43e8b8438c474b` совпал с GitHub artifact digest.
- APK `exteraless-v13.1.1(1261)-debug.apk`: 112,911,794 bytes, SHA-256 `7a77c8669556e3c5d4ee3824e732274442076b07af591736f6ea61c2c5126975`; найден ABI `arm64-v8a`.
- Извлечённая launcher image resource `res/drawable-nodpi-v4/abysside_obsidian_eye.webp` совпадает побайтно с выбранным 512×512 derivative (SHA-256 `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`). Иконка включена в APK.
- Проверка не включает установку/запуск на физическом устройстве; adaptive icon rendering и runtime навигации остаются открытыми.
- Binary manifest не декодирован независимо; package/version опираются на CI identity assertions и предыдущую проверку locale build.
- Raw APK scan обнаружил некоторые встроенные legacy `Nagram X` строки в localized/channel-related строках; нужна точечная проверка видимых ресурсов, launcher label отдельно уже проверялся workflow.
- Полный отчет: `assets/references/BUILD_ARTIFACT_13789790888.md`. ZIP/APK оставлены в GitHub Actions artifact storage, не добавлены в Git как крупные бинарники. Временная копия ZIP была в `/mnt/data/` текущей рабочей сессии.
- В этом этапе исходный код приложения не менялся; зафиксированы проверенные build-asset факты и обновлена точка продолжения.

## 2026-11-10 21:25 +03:00 — Confirmed icon/navigation CI success and refreshed handoff

- Rechecked run [42868731335](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335) and all job steps: SUCCESS, including Gradle build, APK identity verification and artifact upload.
- Artifact ID `13789790888`, name `abysside-debug-arm64-v8a`, size 105,031,694 bytes, expiry 2026-11-24 17:59:02 UTC.
- Corrected stale status text that still said the build was running. No APK download/device installation test has been performed in this step.
- Current user instruction: inventory and preserve every project-relevant image/file and each meaningful implementation step in GitHub; originals must remain unchanged and be traceable by ID/hash/location.

## 2026-11-10 21:20 +03:00 — Session continuation, CI verification and persistence protocol

- Re-read the canonical project specification, status, changelog, persistent handoff, uploaded asset inventory, branding notes, security audit and plugin-startup audit on branch `abysside/exteragram-base`.
- Checked branch HEAD: `bc468dcde68fe930b46b891ec92170cef36d39e8` before this documentation update.
- Re-checked workflow run [42868731335](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335): **SUCCESS**. All steps completed, including Gradle debug APK build, APK identity verification and artifact upload.
- Confirmed artifact `abysside-debug-arm64-v8a`, ID `13789790888`, 105,031,694 bytes, expires 2026-11-24 17:59:02 UTC. Build is Debug ARM64; physical-device installation and runtime tests remain pending.
- Added a mandatory preservation protocol to `docs/STATUS.md`: inventory every project image/file/archive/APK/derived asset; retain originals; record file IDs, sizes, dimensions, SHA-256, purpose, source-to-derivative relationship, GitHub/Library location, commits, CI and test status. Keep README, PROJECT, STATUS, CHANGELOG and PROJECT_STATE synchronized.
- User explicitly requires that every project-relevant photo and file shared during the conversation be catalogued and preserved, and that every meaningful work step be written to GitHub so a future session can resume without recreating the project.
- No new user attachment was included in this message; therefore no new binary was added. Existing originals remain catalogued in `docs/UPLOADED_REFERENCE_ASSETS_2026-11-10.md` and referenced asset inventories.

## 2026-11-10 20:55 +03:00 — Plugin startup pipeline audit

- Inspected pinned upstream `PluginsController.init/rescanAndLoadEnabled/loadPluginInternal` and `PythonPluginsEngine.ensureStarted/loadPlugin`.
- Confirmed Python interpreter and plugin loading run on a single-thread `plugins-engine` executor; the enabled plugin list is loaded synchronously one-by-one after the engine starts.
- Confirmed the current Abysside patch already prioritizes UI/native plugins, respects declared dependencies and logs per-plugin/total startup durations. This is not parallel loading and is not yet a measured five-second improvement.
- Added `docs/PLUGIN_STARTUP_AUDIT.md` with the verified startup path, why unsafe parallelization is rejected, and the next safe profiling/staged-loading plan.
- Device cold-start logs from the user's actual plugin set are still required to identify slow plugins and prove any reduction.

## 2026-11-10 20:50 +03:00 — Audit of account locks and Hidden Vault

- Inspected pinned upstream `PasscodeHelper.java` and `NekoPasscodeSettingsActivity.java`.
- Confirmed upstream per-account passcode setup/edit/removal, hide toggle, panic-code option and app-wide passcode prerequisite. Abysside bulk hide requires a passcode for every activated account; bulk show clears all hide flags.
- Confirmed `AbyssideHiddenVaultActivity` is currently only an Arabic-titled subclass of the upstream passcode settings screen. It is not yet a bespoke Vault interface.
- Confirmed per-account hashes use salted SHA-256 stored in SharedPreferences; this is not a memory-hard KDF and does not encrypt account databases, cache or backups at rest.
- Added `docs/SECURITY_AND_VAULT_AUDIT.md` so future work does not overstate the current protection. Next step is a separate Arabic Vault UX that reuses upstream security APIs and tests recovery, rather than duplicating credentials.

## 2026-11-10 20:45 +03:00 — Recovered references, corrected selected icon and added six-tab ordering

- Recovered exact original `CompactNavPlus_Standalone_1.0.7 (1).plugin` from Library; stored all 822 lines in GitHub at `assets/references/CompactNavPlus_Standalone_1.0.7.plugin` (commit `7190fb757de7a90c6f00f8068cb623fd930a8084`).
- Recovered five historical panel source ZIPs and catalogued their file IDs, hashes and technical differences in `assets/references/LEGACY_PANEL_ARCHIVES.md`. All are seven-action drafts, not production-verified; current target remains six configurable actions.
- Recovered two prior APK binaries from Library. Hashes and signing certificate fingerprints are recorded in `assets/references/PRIOR_APK_ARTIFACTS.md`; the two APKs use different signing certificates. Binaries remain in Library.
- Corrected icon-source audit: user's explicit choice is second row, third column in `1000053938(2).png`, Library ID `file_0000000069b481f4bb756531402eb2fc`. The separate cracked-obsidian PNG is not the same selected tile.
- Extracted the exact selected tile and replaced `abysside_obsidian_eye.webp` with a 512×512 WebP derived from it, SHA-256 `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`, 10,286 bytes. Adaptive foreground XML already references this resource. Commit `36b77bad6a90f66ba9748dc7bd7438e301397683`.
- Added persistent six-tab order preferences to `MainTabsUiHelper`, wired the guarded upstream `MainTabsActivity` display order to the saved permutation, and added an Arabic up/down reorder dialog `ترتيب أزرار التنقل`. Settings stores the order and can restore defaults. This reorders the six existing tabs; arbitrary action selection and per-button size remain future work.
- Current combined CI run: [42868731335](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335), HEAD `36b77bad6a90f66ba9748dc7bd7438e301397683`, in progress at time of update.
- Previous locale-label fix has now passed: [42865984996](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42865984996), artifact ID `13786953985`, APK package `com.abysside.messenger`, versionCode 1261, versionName 13.1.1, all launcher labels across locales `عيون الهاوية`, no `Nagram X`.
- The previous successful build is Debug ARM64 only; no device install/runtime test.
- Corrected earlier stale asset docs and updated the persistent handoff with recovered APKs, plugin source, panel archives, exact icon selection and current code status.

## 2026-11-10 20:30 +03:00 — Восстановление контекста, проверка успешного APK и исправление локализованных названий

- Прочитаны canonical docs `docs/PROJECT.md`, `docs/STATUS.md`, `docs/CHANGELOG.md`, `PROJECT_STATE.md`, README, feature roadmap, asset audit, navigation audit, текущая ветка, дерево репозитория и Actions.
- Подтверждено: branch `abysside/exteragram-base`; текущий HEAD перед записью этой сессии — `42dedce4848bfe3d95fe54c1365fc10d0cd2f4fd`.
- Исправление компиляции нижней панели уже было успешно собрано в run #188: [42862500897](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42862500897), commit `2ceb3c5018cfd748b1d1358e282975917f91b8ca`.
- Run #188 успешно выполнил Gradle build, APK identity verification и upload. Artifact `abysside-debug-arm64-v8a`, ID `13785758507`, размер 105,025,182 bytes, expiry 2026-11-24. APK SHA-256 `09653697ad1efc34eb500c34a184f283dfa4d3ec3d3cc62d8e2f48ab5bb83821`.
- `aapt dump badging` подтвердил package `com.abysside.messenger`, versionCode 1261, versionName 13.1.1 и default label `عيون الهاوية`. Также обнаружено, что локализованные labels для некоторых языков всё ещё содержали `Nagram X`.
- В `.github/workflows/build-android.yml` добавлена обработка всех `values*/strings.xml`: ресурсы `AppName` и `NagramX` устанавливаются в `عيون الهاوية`. Проверка APK усилена требованием Arabic label и отсутствия `Nagram X` в badging output.
- Workflow commits: `f34e679d28e047e4b9580a346a67c56ab15f571d` и исправленный regex commit `42dedce4848bfe3d95fe54c1365fc10d0cd2f4fd`.
- Последний CI run на момент записи: [42865984996](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42865984996), pending. Не утверждать, что исправление уже прошло build, пока run не завершится.
- Проверено состояние веток: `aurelia/chat-composer-foundation` является предком текущей ветки (304 commits behind, 0 ahead); слепой cherry-pick composer не нужен. `aurelia/development` также предок (99 commits behind). `aurelia/icons` diverged (26 ahead / 171 behind); переносить только отдельные проверенные изменения.
- Текущая реализация нижней панели имеет native floating capsule и 3 quick-action toggles; полноценный выбор 6 действий/порядка/размера/hide-on-scroll ещё не готов.
- `AbyssideHiddenVaultActivity` пока только наследует upstream `NekoPasscodeSettingsActivity` и меняет заголовок; отдельный Vault UX и полная безопасность не подтверждены.
- В Library найден точный оригинал глаза `Готический глаз в треснувшем обсидиане.png`, 1,704,385 bytes, file ID `file_0000000062908212a06eb3fb4c1919cb`; материализован в рабочий контейнер `/mnt/data/files/Готический глаз в треснувшем обсидиане.png`. В бинарный GitHub blob пока не загружен. Не путать с уже существующим derived `abysside_obsidian_eye.webp`.
- Исходный plugin CompactNavPlus и свежий скриншот приложения в Library не найдены отдельным точным совпадением; прежние изображения интерфейса найдены, но часть — концепт/сгенерированные референсы. Не считать их актуальным screenshot текущего приложения.
- Следующий этап: проверить locale-label CI, затем реализовать полноценную конфигурацию 6 слотов нижней панели; продолжить Hidden Vault и реальное тестирование.

## 2026-11-10 — Новые пользовательские функции Abysside сохранены и исправлена ошибка ресурсов нижней панели

Пользователь уточнил приоритеты проекта: сохранять все файлы в GitHub, главная цель — рабочий APK, а документацию/код/ресурсы вести параллельно по папкам и максимально подробно. Подтверждённые новые требования (исходные формулировки сохранены в отдельном файле):
- маскировка иконки и названия приложения по выбору пользователя, пример — калькулятор;
- собственная тема и интерфейс Abysside;
- журнал приватности «что видели о тебе»: что скрыто, что сохранено из удалённого, сколько прочитано без отметки;
- профили плагинов «Работа», «Приватность», «Минимум» и создание своих профилей; одно нажатие включает выбранный набор и отключает остальные с учётом зависимостей;
- отдельный раздел «Бездна» с рекомендованными плагинами из канала пользователя;
- отдельные правила приватности по чатам: в одном «Призрак», в другом обычный режим;
- настройки внешнего вида: прозрачность стекла, сила свечения, цвет обводки серебро/голубой/фиолетовый;
- нижняя панель: выбор шести кнопок, порядок, размер, скрытие при прокрутке.

Создан документ спецификации: docs/features/FEATURES_AND_ROADMAP_2026-11-10.md (commit 8c28bc2b66e5012a8adf61c72e22d9908765f6a8). Неоднозначный завершающий фрагмент пользователя «5» сохранён как неоднозначный, без выдумывания дополнительной функции.

Техническое исправление последней ошибки CI:
- Проверены ресурсы закреплённого upstream exteraless/exteraless commit c83765c4151d50ba514325ddf0a3262769729dc6.
- В upstream существуют msg_saved_solar, msg_archive_solar и msg_plugins_solar; имена msg_saved/msg_archive/msg_plugins отсутствуют.
- В custom/overlay/TMessagesProj/src/main/java/app/exteraless/appearance/MainTabsUiHelper.java добавлен импорт org.telegram.messenger.R и три ссылки заменены на подтверждённые *_solar ресурсы.
- Commit: 2ceb3c5018cfd748b1d1358e282975917f91b8ca.
- CI run 42862500897 запущен; на момент записи ещё выполняется. Компиляция и APK не подтверждены.

# Abysside — CHANGELOG

Все записи относятся к ветке `abysside/exteragram-base`, если не указано иначе. Исторические коммиты не переписывать. Здесь фиксируются значимые изменения кода, требования пользователя, ошибки, сборки, файлы-референсы и решения. Полный технический журнал сохраняется также в `PROJECT_STATE.md` и датированных документах `docs/`.

## 2026-11-10 — Созданы постоянные документы проекта

- По прямому запросу пользователя созданы `docs/PROJECT.md`, `docs/STATUS.md`, `docs/CHANGELOG.md`.
- Зафиксировано правило: GitHub — источник истины при потере памяти/переходе в новый чат.
- Зафиксировано обязательное чтение этих трёх документов перед продолжением, затем `PROJECT_STATE.md`, истории/референсов и текущего CI.
- Зафиксировано требование сохранять все проектные идеи, уточнения, запреты, решения, файлы и изображения пользователя; после каждого этапа обновлять STATUS и CHANGELOG.
- Зафиксировано требование отдавать пользователю полные актуальные версии файлов после обновления (с путями/ссылками).
- Запрос пользователя, сохранённый по смыслу и ключевой формулировке: «любая информация любое мое слово относительно проекта все сохраняй ‼️».
- Начальные коммиты: PROJECT.md — `45881b15bc9b234c9b963002922c0923bbcdcae9`; STATUS.md — `1380b7f59c2cd08760fca96f1ddd36cd0efbb936`; CHANGELOG.md — `84a18dd958b3ebef7190668ed8bb4a38d91416e7`. Handoff/README синхронизация добавлена отдельными последующими коммитами.

Документы синхронизированы с README и PROJECT_STATE.md: PROJECT_STATE commit `035a55d1f1948213ce76d5112d6f52353e65e1b0`, README commit `c20b04986d0cce466132dba9059bda1957e6af7b`. Статус документации зафиксирован отдельным коммитом после первоначального создания.

## 2026-11-10 — Исходная база и проектные требования (восстановлено из PROJECT_STATE.md и прежнего журнала)

- Репозиторий: `fanatzrya-hash/stoppedtg`; рабочая ветка: `abysside/exteragram-base`.
- Продукт: Abysside / `عيون الهاوية`, самостоятельный Telegram-derived Android client.
- UI copy — арабский; три отдельные настройки: `أيوغرام`, `إكستيرا`, `عيون الهاوية`.
- Сохранить оригинальную структуру и стиль; тёмное стекло, серебристо-голубые и переливающиеся детали, без глобального редизайна.
- Сохранить точный глаз пользователя (2-й ряд, 3-я картинка из ранее выбранной сетки); не генерировать замену.
- Сохранить нативную нижнюю стеклянную навигацию и раннюю composer-работу.
- Реализовать скрытие выбранных/всех аккаунтов, индивидуальные замки, общий замок и реальный Hidden Vault.
- Сохранить 10 слотов аккаунтов.
- Отдельный Application ID: `com.abysside.messenger`.
- Пользовательские файлы: obsidian-eye PNG и CompactNavPlus 1.0.7 plugin; точные данные — `docs/UPLOADED_REFERENCE_ASSETS_2026-11-10.md`.
- Существуют исторические ветки `aurelia/development`, `aurelia/chat-composer-foundation`, `aurelia/icons`, `aurelia/quality`, `main`; проверять и выборочно интегрировать, не делать blind cherry-pick.

## 2026-11-10 — Ранее выполненные технические этапы

- Подготовлена overlay-архитектура для native UI, стеклянного composer, настроек, launcher icon controller и визуальных эффектов.
- Успешная baseline ARM64 Debug сборка: run `42844693913`, commit `d0b79fb5846cbaad049000a315098cf7dc21b33c`, artifact ID `13778926676`, размер 105,008,813 bytes. Это не release и не подтверждение runtime.
- Настроен отдельный package ID `com.abysside.messenger` и арабский label в build workflow; package migration охватывает account/contact/shortcut resources и сохраняет companion media bridge package.
- Добавлены guarded source patches, в том числе 10 account slots, privacy shortcuts/actions, plugin startup ordering/timing.
- Добавлены отдельные settings destinations и Arabic custom resources.
- Историческая нижняя composer-работа требует reconciliation из старых веток.

## 2026-11-10 — Ошибка последней сборки

- Run `42856816387`, commit `9376bbde33c971924d2bf6dc9f3fcf70ad2cfb1b`: FAILED на `:TMessagesProj:compileDebugJavaWithJavac`.
- Source checkout, workflow overrides, Python patch validation, patch application и setup tools прошли.
- Компилятор выдал три ошибки `package R does not exist` в `MainTabsUiHelper.java` на `R.drawable.msg_saved`, `R.drawable.msg_archive`, `R.drawable.msg_plugins`.
- APK verification/upload не запускались; APK artifact отсутствует.
- Следующее действие: проверить imports/resource package и upstream resource existence, исправить references, затем повторить сборку.

## Правило ведения CHANGELOG

Добавлять новые записи сверху, не удалять старые. Для каждой записи указывать:
- дату и краткий этап;
- что именно пользователь попросил/уточнил;
- файлы/пути, которые изменены;
- commit SHA и branch;
- CI run URL, результат и artifact ID, если применимо;
- тесты и ограничения: что подтверждено и что осталось непроверенным.

Если пользователь высказывает идею, которую пока не реализуем, сохранить её как требование/идею, не терять и не выдавать за реализованную функцию.


## 2026-11-10 — Пользователь подтвердил ExteraGram как обязательную базу Abysside

- Пользователь прямо уточнил: документы `docs/` описывают требования проекта ExteraGram, и сам Abysside основан на ExteraGram.
- Проверен фактический workflow `.github/workflows/build-android.yml`: он всё ещё клонирует `exteraless/exteraless` commit `c83765c4151d50ba514325ddf0a3262769729dc6`.
- Значит, последняя успешная сборка `42868731335` — это сборка на exteraless, а не на ExteraGram. Это расхождение явно внесено в статус и спецификацию, чтобы не вводить пользователя в заблуждение.
- Исторический пробный ExteraGram commit `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480` ранее приводил к сотням Java ошибок; простая замена URL не является безопасным решением.
- Следующий этап — аудит актуального ExteraGram upstream, проверка API/структуры, адаптация overlay и guarded-патчей, затем сборка и проверка APK.
- На этом шаге код приложения и workflow не менялись; обновлена только проектная документация.



## 2026-11-10 — Введён обязательный handoff и аудит чужих/исторических названий

- Пользователь уточнил, что при очищении диалогов именно папки и документы GitHub должны объяснять проект и быть постоянной памятью. При новом чате начинать с `docs/START_HERE.md`, не спрашивать «что это» и не начинать заново.
- Созданы `docs/START_HERE.md` и `docs/IDENTITY_AUDIT.md`; README направлен на START_HERE.
- Повторно проверены основные документы, README, workflows, overlay inventory и asset folders.
- Найдено: `NagramX` остаётся техническим resource key; raw APK scan ранее находил `Nagram X` в localized/channel-related строках. Требуется аудит реальных отображаемых строк; ключ нельзя удалять без проверки upstream references.
- Найдено: `Aurelia` осталось в исторических именах патчера/классов/resources и старой UI-спецификации. Это не название продукта. Путь `custom/apply_aurelia_patches.py` оставлен по прямому требованию пользователя; массовое переименование запрещено до проверки ссылок.
- Найдено главное несоответствие: основной `build-android.yml` всё ещё клонирует `exteraless/exteraless`, а отдельный `build-exteragram-base.yml` только проверяет ExteraGram baseline и не накладывает Abysside overlay. Корректная ExteraGram-сборка Abysside не подтверждена.
- `custom/AURELIA_UI_SPEC.md` помечен как исторический/неактуальный, чтобы graphite/cream вариант не путался с утверждённым стилем Abysside.
- На этом этапе синхронизированы документы и handoff; исходники приложения и build workflow не переключались. Никакой новый APK не заявляется.


## 2026-11-10 — Уточнена достоверность сведений об upstream и overlay

- Исправлена формулировка, будто весь текущий overlay уже ExteraGram-based: часть его разрабатывалась поверх другого upstream и требует портирования.
- README теперь прямо указывает, что успешные runs `42865984996` и `42868731335` собраны на `exteraless/exteraless` и не доказывают сборку Abysside на ExteraGram.
- `custom/README.md` переписан на основании фактического дерева overlay: реальные файлы/namespace перечислены без выдуманного переименования.
- Файлы приложения и workflow в этом этапе не менялись.


## 2026-11-10 — Найдены реальные Nagram X ссылки и зависимость NaConfig

- Проверен `strings_nax.xml`: resource key `NagramX` уже содержит арабское имя Abysside, но `XChannel` всё ещё отображается как `Nagram X Channel`.
- Проверен старый upstream `NekoAboutActivity.java`: About screen ведёт на `@NagramX`, `@nagram_channel`, `@NagramTips`, Crowdin `NagramX` и GitHub `risin42/NagramX`. Эти чужие ссылки не должны остаться в Abysside.
- Проверен `AureliaSettingsActivity.java`: `xyz.nextalone.nagram.NaConfig` используется для трёх функций — сохранение удалённых сообщений, история правок и regex-фильтры. Это API dependency, требующая адаптации на ExteraGram/AyuGram, а не простая строка для переименования.
- Информация внесена в `docs/IDENTITY_AUDIT.md` и `docs/STATUS.md`. Код пока не менялся, чтобы не маскировать несовместимость старой базы.
