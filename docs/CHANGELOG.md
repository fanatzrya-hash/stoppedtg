
## 2026-11-11 — icon selection and icon-only measurement correction

- Corrected launcher icon to the user's selected second-row, fourth-column tile; overlay WebP 512×512, SHA-256 `749de078a1bebce0f6e121390da9a994123023919988cf8122fc7363039934c3`.
- Updated GlassTabView icon-only API to clear measured text, preserve label updates and restore normal layout when disabled.
- Corrected default navigation action precedence: Feed when enabled, otherwise Contacts.
- Run #264 successful; run #265 queued to validate the corrected source.

---

## 2026-11-11 — icon selection and icon-only measurement correction

- Corrected launcher icon to the user's selected second-row, fourth-column tile; overlay WebP 512×512, SHA-256 `749de078a1bebce0f6e121390da9a994123023919988cf8122fc7363039934c3`.
- Updated GlassTabView icon-only API to clear measured text, preserve label updates and restore normal layout when disabled.
- Corrected default navigation action precedence: Feed when enabled, otherwise Contacts.
- Run #264 successful; run #265 queued to validate the corrected source.

---

## 2026-11-11 — CompactNavPlus source integrity correction

- Discovered that the existing GitHub copy (81,107 characters, blob e7ae9d7f...) differs from the user's 82,583-byte Library upload (SHA-256 8d33b5c9...).
- The original remains preserved in Library; the GitHub copy is now classified as alternate/legacy and must not be treated as the exact source.
- Exact byte-for-byte repository archive remains pending.

---

## 2026-11-11 — Correct launcher icon selection

- Corrected the documented user selection to row 2, column 4 of 1000053938(2).png.
- Prepared a new 512×512 WebP crop (8,152 bytes; SHA-256 6e6ee44f854e522ef4ac2b60eb736c66a000eab09696b10d3e504f4128ebd4bd). The previous row-2/column-3 derivative must not be shipped.
- Repository replacement is pending current build #264 to avoid cancelling CI.

---


## 2026-11-11 — Corrected CI status, reference archive and second plugin audit

- Проверено полное дерево ветки `abysside/exteragram-base` через recursive Git tree: 43 entries, `truncated=false`. В active tree нет чужих клиентских каталогов; структура содержит только ExteraGram build config, Abysside docs/assets/overlay.
- HEAD до этой синхронизации: `44839ff13c8863dcf3b0a9ab3df79ef685df5bd5`.
- Run `42895042462` (#250) был ошибочно записан как in progress в старом STATUS; фактически он завершился SUCCESS. Gradle ARM64 build и Upload APK успешны.
- Artifact `abysside-branded-arm64-debug`, ID `13800253215`, ZIP 150,140,885 bytes, SHA-256 `c29a183074d6dce03bb8d9ca30f1062eac23dab49958d5b5e6d44729ffade245`, expiry 2026-11-17T20:36:55Z.
- Подтверждена компиляция `GlassTabView.setIconOnly(boolean)` и static Saved/Archive/Plugins icon types. Важно: API пока не вызывается из `MainTabsActivity`, routing/6-slot UI отсутствуют; не считать нижнюю панель готовой.
- Получен и исследован `LightDialogCards_v1_5_1.plugin`: 94,791 bytes, 2,620 lines, SHA-256 `0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5`; Python AST parse successful.
- Источник правильно классифицирован как dialog-card styling reference, отдельно от CompactNavPlus. Сохранён lossless bzip2 archive `assets/references/LightDialogCards_v1_5_1.plugin.bz2`; original remains in Library. Audit: `assets/references/LightDialogCards_AUDIT.md`.
- Архивный commit `82f993fb281e1a6c43231fd0da6ec8557288c35b`; audit commit `cf8574f5df102ac3acc83d2db91ad682cdd1a31e`.
- Plugin audit found DialogCell draw/update/isOnline hooks, Theme hooks, 90×90 avatar snapshots, two-worker background blur, bounded caches, and per-visible-cell vsync animation. Native port must preserve row behavior, recycle/lifecycle restoration and reduced-motion; do not port Python hooks/reflection/runtime.
- Next: implement the native six-action navigation architecture against exact 12.10.6 source, then separately port dialog card renderer after measuring frame cost. Keep plugin source references immutable.

---
## 2026-11-10 — Добавлено мелкое замечание workflow

- ISSUE-0026 P3: display name upload step пока говорит `Upload ExteraGram baseline APK`, тогда как artifact уже называется `abysside-branded-arm64-debug`.
- Исправить подпись в следующем workflow update, не отменяя текущую сборку.

---
## 2026-11-10 — Полная синхронизация STATUS и handoff

- `docs/STATUS.md` переписан по фактическому состоянию: successful branded run 42892227821, artifact metadata, package ID, debug certificate, открытые P1 blockers и current navigation API run 42895042462.
- Удалены устаревшие утверждения о том, что patcher отсутствует, и старые ссылки на baseline-only состояние как единственный текущий результат.
- Зафиксировано, что overlay пока не содержит Java/Kotlin feature code; icon-only API проходит patcher step, но Gradle compile ещё ожидается.
- В навигационном плане уточнены подтверждённые требования: icon-only, стеклянная панель с blur/depth, холодная серебристо-голубая окантовка, active highlight, синхронизация hide/show и hide-on-scroll. Точный default set из шести действий не придумывать.
- Последние commits: STATUS `79bd104d743e3320d6360c25a77b111a3bf4cfd5`; issue register `9d6354431e84a8b25a1384370e56e3d778700802`; navigation model `37c0b839e701de111750a273810d5e6e509bddbc`.

---
## 2026-11-10 — Icon-only API patcher step прошёл

- Corrected run `42895042462` успешно выполнил checkout, guarded patcher, resource guard и setup JDK; patcher добавил `GlassTabView.setIconOnly(boolean)` и Saved/Archive/Plugins static icon types.
- Intermediate run `42895006190` был отменён concurrency до выполнения patcher; ошибочный double-escaped anchor не попал в сборку.
- Android SDK setup/Gradle build ещё не завершены; Java compile остаётся обязательной проверкой API.

---
## 2026-11-10 — Начата реализация icon-only API для навигации

- Patcher расширен изменением GlassTabView: добавляет публичный `setIconOnly(boolean)` для скрытия подписи и центрирования иконки без reflection.
- В TabAnimation добавлены статические icon types Saved, Archive и Plugins, использующие проверенные drawable resources.
- Первая версия enum anchor имела double-escaped newline; ошибка обнаружена при проверке patcher и исправлена commit `98d5ddc5c1043cccef49bac4b6b297991543cbf9` до подтверждения CI.
- Run `42895006190` связан с промежуточным commit; corrected run `42895042462` должен проверить исправленный patcher и компиляцию. Не считать navigation API готовым до success.

---
## 2026-11-10 — Успешная сборка и инспекция Abysside-branded baseline

- Run `42892227821` завершился success; checkout, guarded patcher, Java compile, DEX, signing validation, ARM64 APK packaging и upload artifact прошли.
- Artifact `abysside-branded-arm64-debug`, ID `13798768850`, ZIP size `150142090` bytes, SHA-256 `7f31c7907351541515e6dcf8f18fee56d0ddd57b77182458b60320f525479326`, expiry `2026-11-17T20:17:43Z`.
- APK извлечён и проверен: 256225992 bytes, SHA-256 `3a33c32a7e9ede28c41d71349fc286a8085c2a3ef68b809036d768e95bc77757`; 27 DEX; ABI `arm64-v8a`.
- Binary manifest подтверждает package ID `com.exteragram.messenger`, label resource `exteraAppName`, icon resource `0x7f0800f5`. Resource table подтверждает label `عيون الهاوية` и icon path `res/drawable-nodpi-v4/abysside_obsidian_eye.webp`; extracted icon SHA-256 совпадает с исходником `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`.
- APK v2 signing certificate subject `CN=Android Debug, O=Android, C=US`, fingerprint `DF:49:E4:52:47:69:65:B5:C6:0D:92:FF:D7:CB:62:47:25:F6:11:6D:ED:47:06:11:CB:B9:12:21:4C:70:40:3E` — confirms the debug build no longer uses upstream release keystore.
- No physical-device install/launch test. Because package ID is unchanged, this is not a separate installable Abysside package and may conflict with an existing ExteraGram install.
- D8/R8 emitted 2739 Kotlin metadata warnings; the previous successful baseline had 2779. ISSUE-0025 retained as a non-blocking upstream warning.
- Updated ISSUE-0003, ISSUE-0007, ISSUE-0010, ISSUE-0013 and ISSUE-0025 with actual CI/artifact evidence.

---
## 2026-11-10 — Зафиксирован повторяющийся D8/R8 warning flood

- Текущий branded run `42892227821` выдал не менее 2,739 `WARNING: D8: Unexpected error during rewriting of Kotlin metadata` до последней доступной части лога.
- Предыдущий успешный baseline run `42888629423` содержал 2,779 таких предупреждений; значит, это существующее upstream поведение, а не новое доказательство ошибки patcher.
- Добавлена ISSUE-0025 P2. Итоговый статус текущей сборки ещё ожидается; после него проверить совместимость Kotlin metadata и R8 8.6.27, не меняя версии без регрессионной проверки.

---
## 2026-11-10 — Сохранена архитектура шести настраиваемых слотов

- Создан `docs/design/ABYSSIDE_NAVIGATION_MODEL.md` (commit `c65766dd9689e632e359f663cd99e0a1c241f29b`).
- Зафиксирован action registry из девяти возможных действий для шести пользовательских слотов; конкретный default preset не выбран без подтверждения.
- Предложен безопасный icon-only API для GlassTabView без reflection; сохранение штатных анимаций, counters, selected indicator, blur и insets.
- План отдельно фиксирует маршруты Saved/Archive/Plugins и проверки back stack/account switching/tablet layout. Реализация ещё не начата.

---
## 2026-11-10 — Проверен lifecycle загрузки Python-плагинов

- По ExteraGram 12.10.6 проверена цепочка `ExteraConfig.init()` → `PluginsController.init()` → `PythonPluginsEngine.init()` → `initSdk()` → `plugin_settings.init()` → `loadPlugins()`.
- Сканирование, validation и load `.py` выполняются на `pluginsQueue`; completion callback возвращается на UI thread.
- Таймер 5000ms относится к запланированному update check, а не к доказанной паузе загрузки плагинов. Имеющиеся `PYTHON_INIT` сообщения не дают длительности этапов.
- Обновлены upstream audit и ISSUE-0012: следующий корректный шаг — добавить monotonic timing и сравнить холодный старт с 0/1/5/10+ плагинами, не менять lifecycle без измерений.

---
## 2026-11-10 — Навигация ExteraGram: точная модель шести визуальных вкладок

- По commit `1ef789d2b3098d35f361988b86286bdfa3299dab` проверены `MainTabsActivity`, `MainTabsLayout` и `MainTabsUiHelper`.
- Выяснено: шесть `GlassTabView` — это шесть вариантов, а не шесть одновременно видимых независимых страниц. Contacts/Feed и Calls/Settings переключаются попарно; обычно видно четыре слота, а ViewPager содержит 3/4 destinations.
- `indexToPosition()` связывает несколько визуальных элементов с одной страницей; `onTabClicked()` только маршрутизирует в ViewPager. Для шести настраиваемых действий требуется отдельный action registry и selected-state model.
- Зафиксированы layout constraints: 64/72dp высота, FAB offset, blur/stroke, insets, скрытие вкладок и tablet behavior. Обновлены upstream audit и ISSUE-0011.

---
## 2026-11-10 — CI branding patcher started; package identity audit expanded

- Run `42892227821` (commit `a20e736a988f18fd2603881ece6e74d45ecf5cfb`) started for the branded ExteraGram baseline.
- Checkout, pinned-source verification, guarded branding patcher, resource guard, JDK and Android SDK setup all passed. Gradle ARM64 build is still in progress; no artifact from this run is confirmed yet.
- The `custom/**` push path was verified by the run trigger; ISSUE-0008 closed.
- Package audit found no Firebase app client for `com.abysside.messenger` in the upstream standalone Google Services config. Changing applicationId now would require a new Firebase config or a separately validated Firebase-disabled build; ISSUE-0024 added.
- Issue register now contains 24 records. ISSUE-0003 and ISSUE-0007 remain in progress until Gradle and artifact checks complete.

---
## 2026-11-10 — Первый guarded branding patcher Abysside

- Добавлен `custom/apply_abysside_patches.py`, закреплённый за точным upstream commit `1ef789d2b3098d35f361988b86286bdfa3299dab`.
- Patcher сверяет SHA-256 фирменной WebP-иконки, копирует её в drawable-nodpi, меняет `AppName` и standalone launcher label на `عيون الهاوية`, а также icon/roundIcon manifest references.
- Patcher проверяет точные anchor counts и прекращает работу при неожиданной версии исходников/ресурсов.
- Убран explicit debug signing config, который использовал upstream release keystore; debug variant должен использовать стандартный Android Gradle Plugin debug key. Собственный release signing ещё не реализован.
- Workflow вызывает patcher перед Gradle, artifact переименован в `abysside-branded-arm64-debug`, push path filter расширен на `custom/**`.
- CI run после интеграции пока не подтверждён; patcher и сборка остаются непроверенными. Не считать брендинг готовым до успешного CI и проверки APK.
- Обновлены ISSUE-0003, ISSUE-0007, ISSUE-0008, ISSUE-0009, ISSUE-0010, ISSUE-0013; добавлена ISSUE-0023.

---
## 2026-11-10 — Сверка реестра и успешной контрольной сборки

- Проверены workflow и реальные метаданные GitHub Actions: текущий workflow собирает официальный ExteraGram commit `1ef789d2b3098d35f361988b86286bdfa3299dab` (12.10.6).
- Run `42888629423` завершился `success`; checkout, resource guard, JDK, Android SDK, Gradle ARM64 build и upload artifact прошли.
- Artifact `exteragram-arm64-baseline`, ID `13798296287`, 150130503 bytes, SHA-256 `4bda9e8baaf23c3e50e38a3dc4d4d70f3d4354e1d6daa2a3e09f5fc252117835`; expires `2026-11-17T19:58:20Z`.
- Это ExteraGram baseline, не Abysside: overlay не применяется, package ID не изменён, установка/запуск на устройстве не проверены.
- Более новый commit `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480` остаётся failing: run `42885319247`, 721 Java errors в 17 файлах.
- ISSUE-0013 обновлена: P0 → P1, так как компилируемая контрольная база существует, но обновление upstream и собственная интеграция остаются незавершёнными.
- Реестр проблем уже содержит 22 записи; сохранён без дублирования и потери истории.

---
## 2026-11-10 — Успешная контрольная сборка fallback baseline

- Run 42888629423 завершился success на официальном ExteraGram commit 1ef789d2b3098d35f361988b86286bdfa3299dab (12.10.6).
- Все шаги workflow, Gradle build и upload artifact завершились успешно.
- Artifact: exteragram-arm64-baseline, ID 13798296287, 150,130,503 bytes, expires 2026-11-17 19:58 UTC.
- Это только чистый ExteraGram baseline: overlay Abysside не применяется, package ID остаётся com.exteragram.messenger, поэтому artifact не является готовым Abysside APK.
- ISSUE-0014 закрыта после повторной проверки; ISSUE-0013 остаётся открытой для более нового 13.1.1 upstream.

## 2026-11-10 — Аудит plugin reference

- Проверен 822-строчный CompactNavPlus reference.
- Обнаружены встроенный base64 DEX payload, reflection/dynamic proxy и runtime patching.
- Файл оставлен как статический reference; DEX loader не переносить. Нужные действия переписывать нативно.
- Добавлена запись ISSUE-0022.

## 2026-11-10 — Инвентаризация исторических исходников и изображений

- Из Library извлечены пять архивов старой панели, просмотрено содержимое всех архивов и сравнение поколений исходника.
- V3 исходник имеет отсутствующий import android.graphics.Path; patch MainTabsActivity.patch не проходит git apply --check из-за некорректных hunk headers.
- Зафиксированы проблемы синхронизации visibility/blur/insets/selected state и несоответствие семи исторических действий текущему требованию шести configurable slots.
- Проверена сигнатура исходной сетки иконок: файл с расширением .png фактически JPEG/JFIF; оригинал оставлен без изменений.
- Обнаружено расхождение в документации по выбранной позиции иконки; ресурс не менялся до подтверждения.
- Исправлено ложное утверждение, что панель уже присутствует в активном коде: Java/Kotlin реализации в overlay нет.

## 2026-11-10 — Повторная проверка чистоты активного дерева

- Проверено recursive Git tree: 39 entries, truncated=false.
- Проверены все 22 текстовых файла активного дерева, включая build workflow и plugin reference; совпадений по запрещённым названиям и старым путям не обнаружено.
- В активной ветке нет исходников или каталогов других Telegram-клиентов.
- ISSUE-0001, ISSUE-0002 и ISSUE-0005 закрыты после повторной проверки.
- Ветка содержит только проектную документацию Abysside, assets/references, custom overlay-заготовку и один workflow, который скачивает официальный ExteraGram отдельно.

## 2026-11-10 — Исправлена совместимость CI resource guard

- Fallback run 42888338477 остановился до Gradle, потому что старый upstream не содержит дубликат AnalyticsInfo.
- Step изменён: 0 совпадений допустимо, 1 удаляется, более 1 останавливает сборку; базовая строка по-прежнему проверяется.
- Создана запись ISSUE-0014.
- Повторная сборка fallback commit запущена: run 42888629423 (queued на момент записи).

## 2026-11-10 — Проверка резервного upstream commit

- После обнаружения 721 ошибок в ExteraGram 13.1.1 beta запущена отдельная контрольная сборка предыдущего официального commit 1ef789d2b3098d35f361988b86286bdfa3299dab (12.10.6).
- Run: 42888338477. На момент записи — queued.
- Ветка проекта не переводится на старую версию как на окончательную базу до успешной сборки и сравнения необходимых API/функций.

## 2026-11-10 — Реестр проблем и сверка исходной платформы

- Создан каталог docs/issues/ с правилами ведения и первичным журналом ISSUE-0001…ISSUE-0013.
- Добавлен подробный аудит закреплённого upstream ExteraGram: Gradle modules, навигация, plugin lifecycle, package ID и signing config.
- Исправлены устаревшие утверждения о ресурсах и реализации нижней панели.
- Удалены посторонние названия из проектных требований; собственный раздел настроек обозначен только как Abysside.
- Проверено полное дерево активной ветки: 39 entries, truncated=false. В активном дереве нет Android source tree; workflow загружает upstream отдельно.
- Зафиксировано, что выбранный upstream commit не компилируется: 721 Java errors в 17 файлах; см. ISSUE-0013.

## 2026-11-10 — Диагностика неудачной контрольной сборки

- Проверен GitHub Actions run 42885319247 и скачан полный job log.
- Checkout закреплённого ExteraGram commit, настройка JDK 17 и Android SDK прошли успешно.
- Сборка упала на :TMessagesProj:compileDebugJavaWithJavac: 721 ошибки в 17 Java-файлах; основные группы — FormattedTranslation.java (410) и ApiController.java (204).
- В исходниках найдены невалидные decompiler placeholders вида ?? r18; это требует отдельного разбора upstream, а не массовой замены.
- APK artifact не создан. Baseline build не считается успешным, Abysside overlay не применялся.
- Создана запись ISSUE-0013 в docs/issues/ISSUES.md.

# Abysside — журнал изменений

## 2026-11-10 — Очистка активного дерева и переход к чистой основе ExteraGram

- Пользователь подтвердил, что единственная допустимая исходная платформа проекта — ExteraGram.
- Основной Android workflow заменён на контрольную сборку официального upstream ExteraGram.
- Удалены дополнительные устаревшие workflows; в активной ветке оставлен один workflow.
- Удалён старый patch script, рассчитанный на несовместимое дерево исходников.
- Удалена старая Java/Kotlin overlay-реализация и прежние XML-ресурсы.
- Удалён целиком старый package directory и его helper/settings-классы.
- Сохранены пользовательские бинарные изображения и технический референс нижней панели.
- Удалены записи о сборках, которые не подтверждают целевую платформу.
- Переписаны START_HERE, PROJECT, STATUS, CHANGELOG, README, PROJECT_STATE и технические аудиты.
- Пользовательские функции сохранены как требования: стеклянная тема, нижняя панель, composer, Hidden Vault, замки аккаунтов, Ghost Mode и оптимизация плагинов.
- Контрольный workflow собирает только ExteraGram baseline. Он не накладывает Abysside overlay и не создаёт готовое приложение Abysside.

## Правила журнала

Каждая запись должна указывать дату, изменённые файлы, commit, результат проверки и незавершённые задачи. Не записывать предположения как факты. Не удалять историю пользовательских требований.


## 2026-11-10 — Проверка очищенного дерева и запуск baseline CI

- Полное дерево ветки проверено: запрещённых имён в путях нет.
- Все оставшиеся текстовые документы и сохранённый plugin reference проверены: старых названий в содержимом не найдено.
- В overlay оставлены только пользовательские WebP-изображения и инструкция; старые исходники/ресурсы удалены.
- В GitHub Actions запущен run `42885081677` для проверки чистого ExteraGram baseline. На момент записи checkout upstream выполнялся; Gradle build ещё не начался.

## 2026-11-10 — Повторная проверка чистоты проекта

- Проверено полное дерево активной ветки: посторонних каталогов и файлов других клиентов не обнаружено; посторонних упоминаний в доступных текстовых файлах также не найдено.
- Удалён лишний брендовый ресурс, не относящийся к Abysside; сохранён фирменный ресурс Abysside.
- Зафиксировано правило: единственная исходная платформа — официальный ExteraGram; в репозитории допустимы только исходники/ресурсы ExteraGram, собственные функции и оформление Abysside, документация и проверенные референсы, необходимые для разработки под ExteraGram.
- Не удалять пользовательские требования, референсы и историю решений только из-за того, что функции ещё не реализованы.


## 2026-11-12 — canonical identity and repository integrity checkpoint

- Added `docs/SECURITY_POLICY.md` defining the canonical product identity, prohibited-artifact quarantine, and pre-build verification gates.
- Added `docs/FILE_MAP.md` documenting all tracked files in the canonical branch.
- Updated `docs/START_HERE.md` and `README.md` to require integrity checks and use the file map before continuing work.
- Added ISSUE-0027: the canonical branch is clean, but the default branch and seven other remote refs still contain prohibited legacy files. Branch deletion is not available through the current integration; no deletion is claimed.
- The previously reported approximately 108 MB artifact is quarantined and is not accepted as an Abysside release because branch/workflow provenance and APK identity were not verified.
- No Android source changes or new build were made in this checkpoint.


## 2026-11-12 — recovered project archive

- Consolidated project specifications, engineering audits, issue/build history, plugin reference audits, compliance notes and recovered image into `docs/exteragram/`.
- Added full historical snapshots under `docs/exteragram/recovered/`; marked them historical and neutralized retired identity labels.
- Updated START_HERE and FILE_MAP. No Android source or build workflow changes.

## 2026-11-12 — исправлена рассинхронизация навигационного overlay

- Повторная проверка подтвердила, что action registry и six-slot config уже присутствуют в overlay и компилировались в run #264; ранее встречавшиеся формулировки «overlay содержит только WebP» больше неактуальны.
- Runs #265/#266 остановились до Gradle из-за неверной ожидаемой SHA-256 суммы config source. Константа в guarded patcher обновлена на фактический hash; commit `0e45734d782d6250422b9a6f99e9b878fc397e29`.
- Run #267 запущен для проверки исправления. До его завершения нет нового подтверждённого APK.
- Создана ISSUE-0028; детали, логи и критерии закрытия записаны в `docs/issues/ISSUES.md`.
