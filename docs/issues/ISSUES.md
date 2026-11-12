# Abysside — журнал проблем и рисков

Дата первичной сверки: 2026-11-10  
Репозиторий: fanatzrya-hash/stoppedtg  
Ветка: abysside/exteragram-base

## Сводка

| ID | Приоритет | Область | Статус |
|---|---|---|---|
| ISSUE-0001 | P2 | Устаревшая документация о ресурсах и overlay | Закрыто — проверка пройдена |
| ISSUE-0002 | P2 | Посторонние названия в проектных требованиях | Закрыто — проверка пройдена |
| ISSUE-0003 | P1 | Отсутствует полный patcher Abysside | В работе — branding build успешен, функциональный overlay отсутствует |
| ISSUE-0004 | P1 | В репозитории нет исходного дерева Android-платформы | Подтверждено как текущая архитектура; контроль overlay не выполнен |
| ISSUE-0005 | P1 | Устаревший статус нижней панели и старый CI run | Закрыто — проверка пройдена |
| ISSUE-0006 | P2 | Оригиналы части изображений находятся только в Library | Обнаружено |
| ISSUE-0007 | P1 | CI workflow не применяет полный feature overlay | Частично закрыто — branding overlay собран, функции не применены |
| ISSUE-0008 | P3 | CI push-trigger не отслеживает изменения custom/** | Закрыто — custom/** запустил run 42892227821 |
| ISSUE-0009 | P1 | APK baseline использует package ID исходной платформы | Обнаружено |
| ISSUE-0010 | P1 | Upstream содержит общий signing key/password | Debug исправлен; release signing открыт |
| ISSUE-0011 | P2 | Шесть tab views не равны шести независимым страницам/действиям | Обнаружено |
| ISSUE-0012 | P2 | Нужен измеряемый аудит последовательной загрузки Python-плагинов | В работе |
| ISSUE-0013 | P1 | Новый upstream не компилируется: 721 Java errors; fallback 12.10.6 собирается | Частично разблокировано — branded baseline build успешен |
| ISSUE-0014 | P2 | CI resource guard был слишком строгим для старого upstream | Закрыто — проверка пройдена |
| ISSUE-0015 | P1 | V3 navigation view не импортирует android.graphics.Path | Обнаружено |
| ISSUE-0016 | P1 | MainTabsActivity.patch имеет некорректные unified-diff hunks | Обнаружено |
| ISSUE-0017 | P1 | Интеграционный черновик не синхронизирует видимость, blur и insets | Обнаружено |
| ISSUE-0018 | P2 | Исторический panel draft содержит семь действий, текущая цель — шесть | Обнаружено |
| ISSUE-0019 | P3 | Исходная сетка иконок имеет неверное расширение файла | Исправлено в документации; оригинал не изменён |
| ISSUE-0020 | P2 | Есть расхождение в записанной позиции выбранной иконки | Требуется подтверждение |
| ISSUE-0021 | P2 | В LEGACY_PANEL_ARCHIVES.md указано, что панель уже есть в активном коде | Исправлено — требуется повторная проверка |
| ISSUE-0022 | P2 | Behavioral reference plugin содержит встроенный DEX и reflection loader | Обнаружено; изолировать как reference only |
| ISSUE-0023 | P2 | Upstream audit содержал противоречивый статус контрольной сборки | Исправлено — требуется повторная проверка |
| ISSUE-0024 | P1 | Для отдельного package ID отсутствует Firebase app config Abysside | Обнаружено |
| ISSUE-0025 | P2 | D8/R8 выдаёт массовые предупреждения Kotlin metadata | Подтверждено non-blocking: run 42892227821 success |
| ISSUE-0026 | P3 | Название upload step не соответствует branded artifact | Обнаружено; исправить в следующем workflow update |
| ISSUE-0027 | P0 | Загрязнённые remote branches и неподтверждённый APK artifact | Каноническая ветка проверена; остальные refs в карантине, удаление refs заблокировано отсутствием API |
| ISSUE-0028 | P1 | Patcher / navigation source integrity | Исправлено в коде; CI #267 выполняется |

---

## ISSUE-0001 — Устаревшая документация о ресурсах и overlay

- Дата: 2026-11-10
- Приоритет: P2
- Область: docs/STATUS.md, PROJECT_STATE.md
- Наблюдение: документы утверждали, что в overlay сохранено два WebP-изображения, хотя в текущем полном дереве есть только один ресурс Abysside. Также оставалось устаревшее упоминание удалённого графического файла.
- Влияние: документация не соответствовала реальному составу репозитория и могла привести к повторному поиску/восстановлению несуществующего ресурса.
- Проверка: recursive Git tree активной ветки, truncated=false; в custom/overlay/ найден один WebP.
- Решение: обновлены docs/STATUS.md и PROJECT_STATE.md, удалённая запись заменена нейтральным описанием.
- Коммиты исправления: 69e6d1dd71bbc48f8d7440cb846f4c20fa119f2d, cce06b85171ab5c59b6c8186fc566625a55b83a8.
- Статус: Закрыто — проверка пройдена.

## ISSUE-0002 — Посторонние названия в проектных требованиях

- Дата: 2026-11-10
- Приоритет: P2
- Область: docs/PROJECT.md, docs/features/FEATURES_AND_ROADMAP_2026-11-10.md, PROJECT_STATE.md
- Наблюдение: в требованиях и roadmap оставались названия стороннего клиента/форка и отдельной секции настроек, не соответствующие правилу «только ExteraGram + Abysside».
- Влияние: путаница в архитектуре и риск вернуть посторонние названия/интеграции в проект.
- Решение: собственный раздел настроек описан как Abysside; штатные настройки ExteraGram обозначены как часть исходной платформы. Посторонние названия убраны из активных документов.
- Коммиты исправления: f0ef1c57bf215c735359c370f66902783816e9ca, 42401d6c7eed4e29b3b5efbccef88798b102bde5, cce06b85171ab5c59b6c8186fc566625a55b83a8.
- Статус: Закрыто — проверка пройдена. Все 22 текстовых файла активного дерева, включая workflow и plugin reference, а также содержимое пяти исторических ZIP-архивов повторно просмотрены; совпадений по запрещённым названиям не найдено.

## ISSUE-0003 — Отсутствует рабочий patcher Abysside

- Дата: 2026-11-10
- Приоритет: P1
- Область: custom/
- Наблюдение: старый patcher отсутствует. 2026-11-10 создан `custom/apply_abysside_patches.py` (commit `e213e6b4fbe56c673478de3346cd75bc96d1ed52`), затем добавлена защита от использования upstream keystore в debug signing (commit `a20e736a988f18fd2603881ece6e74d45ecf5cfb`). Patcher закреплён за upstream commit 12.10.6 и пока реализует только первый слой брендинга: Arabic launcher label и выбранную иконку.
- Влияние: пока нет механизма, который накладывает собственные изменения Abysside на исходники ExteraGram; контрольный workflow не интегрирует пользовательские функции.
- Решение: продолжить guarded patcher по этапам. Первый branding patch проверяет upstream commit и SHA-256 иконки, затем обновляет две строки и launcher icon; перед расширением patcher требуется CI-проверка.
- Проверка CI: run `42892227821` завершился success. Patcher step и ARM64 Gradle build прошли; artifact ID `13798768850` загружен. Проверка APK подтвердила Arabic label и выбранную иконку.
- Ошибка при расширении patcher: первая версия enum anchor была записана с двойным escaping `\\n`, из-за чего строка не совпадала бы с upstream source. Исправлено до принятия результата в commit `98d5ddc5c1043cccef49bac4b6b297991543cbf9`; первый CI run `42895006190` использует промежуточный commit `b059411...`, corrected run `42895042462` ожидает выполнения.
- Run `42895042462`: corrected patcher успешно выполнил новый step, добавив `GlassTabView.setIconOnly(boolean)` и enum icons Saved/Archive/Plugins. Gradle compile этого изменения ещё не завершён.
- Статус: В работе. Первый branding patcher работает; полноценный patcher для навигации, настроек и функций ещё не реализован.
- Последние связанные коммиты: `e213e6b4fbe56c673478de3346cd75bc96d1ed52`, `a20e736a988f18fd2603881ece6e74d45ecf5cfb`.

## ISSUE-0004 — Исходное дерево Android-платформы не хранится в активном репозитории

- Дата: 2026-11-10
- Приоритет: P1
- Область: архитектура сборки, .github/workflows/build-android.yml
- Наблюдение: корень репозитория содержит только конфигурацию Abysside, документацию, assets и custom overlay. Исходники Android-приложения клонируются workflow отдельно из официального ExteraGram.
- Влияние: любые изменения исходного приложения должны вноситься через проверенный overlay/patcher или отдельную управляемую интеграцию. Нельзя считать текущий Git tree полным исходным кодом APK.
- Решение: это допустимая текущая схема, но требуется документированная проверка закреплённого upstream commit и воспроизводимое применение overlay.
- Статус: Подтверждено как текущая архитектура; контроль overlay не выполнен.

## ISSUE-0005 — Устаревший статус нижней панели и старый CI run

- Дата: 2026-11-10
- Приоритет: P1
- Область: docs/features/FEATURES_AND_ROADMAP_2026-11-10.md
- Наблюдение: roadmap утверждал, что reorder UI частично реализован, и ссылался на старый run, хотя активное дерево очищено от прежнего кода.
- Влияние: можно ошибочно принять функцию за реализованную и продолжить работу от несуществующего кода.
- Решение: статус изменён на «не реализовано в активном дереве», указано требование новой реализации под закреплённый ExteraGram.
- Коммит исправления: 42401d6c7eed4e29b3b5efbccef88798b102bde5.
- Статус: Закрыто — проверка пройдена.

## ISSUE-0006 — Оригиналы части изображений находятся только в Library

- Дата: 2026-11-10
- Приоритет: P2
- Область: assets/branding/, assets/references/, пользовательская Library
- Наблюдение: в Git сохранены метаданные, SHA-256 и производный WebP выбранной иконки, а некоторые оригиналы и исторические архивы описаны как находящиеся в Library. Они не все представлены отдельными файлами в активном Git tree.
- Влияние: для воспроизводимости и независимого восстановления проекта нужно проверить, какие оригиналы и скриншоты должны быть скопированы в репозиторий, а какие лучше оставить в Library из-за размера/дублирования. Инвентаризация Library проведена: найдены два больших исторических APK, пять ZIP-архивов панели, три побайтно идентичные копии сетки иконок, концептуальные изображения и девять снимков домашнего экрана.
- Решение: провести инвентаризацию Library/вложений, сверить каждый файл с docs/UPLOADED_REFERENCE_ASSETS_2026-11-10.md, сохранить нужные оригиналы без изменений и записать SHA-256. Не добавлять личные/случайные изображения, не относящиеся к проекту.
- Статус: В работе; полный список и SHA-256 добавлены в docs/UPLOADED_REFERENCE_ASSETS_2026-11-10.md. Бинарные оригиналы сохранены в Library; большие APK и снимки домашнего экрана намеренно не дублируются в Git.

## ISSUE-0007 — Workflow не применяет overlay

- Дата: 2026-11-10
- Приоритет: P1
- Область: .github/workflows/build-android.yml
- Наблюдение: изначально workflow собирал только официальный baseline. Теперь добавлен вызов `custom/apply_abysside_patches.py` перед resource guard и Gradle build; он применяет брендинг-слой, а не все пользовательские функции.
- Влияние: успешный APK этого workflow будет только контрольной сборкой ExteraGram, а не Abysside.
- Решение: получить CI run после интеграции, проверить patcher output, APK artifact и package metadata. Затем расширять overlay по одному функциональному этапу.
- Проверка: run `42892227821` success; branding overlay применён, ARM64 debug APK собран и artifact загружен. Это только branding layer — feature overlay (navigation/settings/privacy) всё ещё отсутствует.
- Статус: Частично закрыто; требуется интегрировать и тестировать функциональные изменения.

## ISSUE-0008 — Push-trigger не отслеживает изменения custom/**

- Дата: 2026-11-10
- Приоритет: P3
- Область: .github/workflows/build-android.yml
- Наблюдение: path filter для push содержит только файл workflow. Изменения overlay/patcher не запускают контрольную сборку автоматически.
- Влияние: можно внести изменение кода и не получить CI-проверку, если workflow не менялся.
- Решение: добавлен `custom/**` в push path filter workflow.
- Статус: Закрыто — push по изменению `custom/**` подтвердил запуск run `42892227821`.

---

## Журнал следующих проверок

Добавлять сюда дату, commit SHA, список проверенных областей и результаты. Каждый новый дефект получает следующий свободный ID.

## ISSUE-0009 — APK baseline использует package ID исходной платформы

- Дата: 2026-11-10
- Приоритет: P1
- Область: upstream gradle.properties, TMessagesProj_AppStandalone/build.gradle, build workflow
- Наблюдение: закреплённый upstream задаёт APP_PACKAGE=com.exteragram.messenger. Standalone build.gradle напрямую использует APP_PACKAGE как applicationId. Наше требование Abysside — отдельный пакет com.abysside.messenger — пока не внедрено.
- Дополнительная проверка 2026-11-10: `APP_PACKAGE` используется как `applicationId`, но основной manifest содержит package-bound permissions, taskAffinity и authorities с `com.exteragram.messenger`. Часть `com.exteragram.messenger.*` значений — имена Java component classes, их нельзя механически заменять. Требуется раздельный аудит и проверка merged manifest.
- Дополнительная проверка 2026-11-10: `TMessagesProj/google-services.json` и `TMessagesProj_AppStandalone/google-services.json` содержат clients для `com.exteragram.messenger` и Telegram package IDs, но не для `com.abysside.messenger`. Standalone build применяет Google Services и Crashlytics Gradle plugins. Переименование `APP_PACKAGE` без новой Firebase app registration/config либо отдельного безопасного режима без Firebase может сорвать сборку или отключить push/crash services.
- Влияние: baseline APK будет иметь идентификатор исходного приложения и может конфликтовать с установленным оригинальным клиентом; отдельная установка Abysside не подтверждена.
- Решение: при создании патчера переопределить package/applicationId и проверить все provider authorities, permissions, deep links, manifest placeholders, Firebase конфигурацию и app-specific paths. После этого проверить APK package через aapt/apkanalyzer и установку рядом с оригиналом.
- Статус: Обнаружено.

## ISSUE-0010 — Upstream содержит общий signing key/password

- Дата: 2026-11-10
- Приоритет: P1
- Область: upstream gradle.properties, TMessagesProj/config/release.keystore, TMessagesProj_AppStandalone/build.gradle
- Наблюдение: публичный закреплённый upstream содержит release.keystore и открытые значения signing password/alias. Standalone debug/release signing config ссылается на этот keystore.
- Дополнительная проверка: patcher удалил custom debug signing block и explicit debug signing assignment. В APK из run `42892227821` сертификат имеет subject `CN=Android Debug, O=Android, C=US`, SHA-256 fingerprint `DF:49:E4:52:47:69:65:B5:C6:0D:92:FF:D7:CB:62:47:25:F6:11:6D:ED:47:06:11:CB:B9:12:21:4C:70:40:3E`; значит, debug variant использовал стандартный debug key, а не upstream release keystore. Собственный release keystore и защищённое release signing ещё не настроены.
- Влияние: подпись APK этим ключом не обеспечивает уникальную идентичность Abysside и не должна использоваться для собственного релиза. Ключ не должен копироваться в наш репозиторий.
- Решение: для Abysside создать собственный keystore вне Git и подключать его только через защищённые GitHub Secrets/локальные секреты. Для CI debug использовать отдельную безопасную debug signing config. Никогда не коммитить keystore или пароли.
- Статус: Частично исправлено — debug signing проверен по сертификату; release signing остаётся открытым.

## ISSUE-0011 — Шесть tab views не равны шести независимым страницам/действиям

- Дата: 2026-11-10
- Приоритет: P2
- Область: upstream MainTabsActivity.java, MainTabsLayout.java
- Наблюдение: MainTabsActivity создаёт шесть GlassTabView и добавляет их в порядке [0, 5, 1, 2, 3, 4], но Contacts/Feed взаимоисключающие, Calls/Settings тоже взаимоисключающие. Одновременно показывается четыре варианта/слота. getTabsCount() возвращает 3 или 4 страницы; indexToPosition() связывает Contacts с Feed и Calls с Settings через общие ViewPager positions. onTabClicked() просто переводит индекс в позицию и не маршрутизирует независимые действия.
- Влияние: нельзя считать, что простая перестановка шести view автоматически меняет маршрутизацию шести независимых действий. Нужен отдельный контракт для Saved/Archive/Plugins и штатных вкладок.
- Решение: изучить полный click/navigation path и модель MainTabsLayout; спроектировать шесть пользовательских слотов с явным типом действия и callback, сохранив native account/folder semantics.
- Статус: Обнаружено.

## ISSUE-0012 — Нужен измеряемый аудит последовательной загрузки Python-плагинов

- Дата: 2026-11-10
- Приоритет: P2
- Область: PluginsController.java, PythonPluginsEngine.java, ExteraConfig.java
- Наблюдение: ExteraConfig.init() вызывает PluginsController.init(); PythonPluginsEngine.init() инициализирует Python SDK, затем вызывает loadPlugins(). Загрузка перебирает файлы .py в каталоге плагинов и валидирует/регистрирует их на plugins queue. В init также планируется проверка обновлений с задержкой 5000 мс; сама задержка проверки обновлений не доказывает причину наблюдаемой задержки интерфейса.
- Влияние: последовательная работа может объяснять часть задержки, но пока нет замеров, доказывающих блокировку первого кадра или вклад каждого плагина.
- Решение: добавить временные метки для старта приложения, первого кадра, старта/готовности Python SDK, сканирования каталога, валидации каждого плагина, его on_load и завершения engine. Сравнить холодный старт с 0/1/5/10+ плагинами. Не менять порядок/асинхронность до получения baseline.
- Дополнительная сверка commit 12.10.6: `ExteraConfig.init()` → `PluginsController.init()` → `PythonPluginsEngine.init()` → `initSdk()` → `plugin_settings.init()` → `loadPlugins()` на `pluginsQueue`; plugin files валидируются/загружаются последовательно, completion callback возвращается на UI thread. 5000ms относится к отложенному update check, не к гарантированной задержке загрузки.
- В работе: добавить monotonic timing markers и измерить cold start с разным числом плагинов; текущие `PYTHON_INIT` logs не измеряют duration.

## ISSUE-0013 — Закреплённый upstream не компилируется

- Дата: 2026-11-10
- Приоритет: P1
- Область: официальный ExteraGram commit de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480; задача :TMessagesProj:compileDebugJavaWithJavac
- Наблюдение: GitHub Actions run 42885319247 завершился failure. Checkout upstream, удаление дублирующего AnalyticsInfo, установка JDK и Android SDK прошли успешно. Gradle завершился на compileDebugJavaWithJavac с 721 ошибкой в 17 Java-файлах. Наиболее крупные группы: FormattedTranslation.java — 410; ApiController.java — 204; PluginAnalyzer.java — 27; ReplaceIconBottomSheet.java — 22. В логах и исходниках видны невалидные токены вида ?? r18, ?? r1, а также некорректные выражения/типовые заглушки.
- Влияние: baseline APK не создан, overlay ещё не применялся. Нельзя считать выбранный commit рабочей базой для дальнейшей разработки.
- Доказательства: run https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42885319247; job 130072138901; задача :TMessagesProj:compileDebugJavaWithJavac; BUILD FAILED.
- Дополнительная проверка: upstream main на момент аудита указывает на тот же commit. Родительский commit 1ef789d2b3098d35f361988b86286bdfa3299dab имеет версию 12.10.6; две проверенные проблемные области там отличаются/не содержат тех же ??-заглушек, но сборка родителя ещё не запускалась и считать его исправным нельзя.
- Решение: не маскировать ошибки массовыми regex заменами. Сравнить 17 файлов с родительским commit и официальными исходниками/байткодом, сгруппировать первопричины; проверить альтернативную версию upstream отдельной контрольной сборкой; выбрать базу только после успешной CI.
- Дополнительный эксперимент: workflow временно переключён на предыдущий официальный commit `1ef789d2b3098d35f361988b86286bdfa3299dab`. Run 42888338477 завершился до Gradle: guard ожидал один AnalyticsInfo duplicate, но в этой версии найдено 0. Это не является результатом компиляции. Исправление guard и новый run 42888629423 запущены.
- Дополнительная проверка 2026-11-10: текущий workflow закреплён на официальном commit `1ef789d2b3098d35f361988b86286bdfa3299dab` (12.10.6). Run `42888629423` завершился `success`; все 9 основных шагов, включая `:TMessagesProj_AppStandalone:assembleArm64Debug` и upload artifact, прошли. Artifact `exteragram-arm64-baseline`, ID `13798296287`, размер `150130503` bytes, SHA-256 `4bda9e8baaf23c3e50e38a3dc4d4d70f3d4354e1d6daa2a3e09f5fc252117835`, срок хранения до `2026-11-17T19:58:20Z`.
- Важно: это подтверждает компиляцию и упаковку baseline APK, но не проверяет содержимое APK через `aapt` и не подтверждает установку/запуск на устройстве. Overlay Abysside не применяется.
- Более новый commit `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480` остаётся проблемным: run `42885319247` завершился failure на `compileDebugJavaWithJavac` с 721 Java errors.
- Дополнительная проверка: branded run `42892227821` на commit `a20e736a988f18fd2603881ece6e74d45ecf5cfb` завершился success; patcher, Java compile, DEX, signing validation и artifact upload прошли.
- Artifact `abysside-branded-arm64-debug`, ID `13798768850`, ZIP size `150142090` bytes, ZIP SHA-256 `7f31c7907351541515e6dcf8f18fee56d0ddd57b77182458b60320f525479326`, expires `2026-11-17T20:17:43Z`.
- APK size `256225992` bytes; SHA-256 `3a33c32a7e9ede28c41d71349fc286a8085c2a3ef68b809036d768e95bc77757`; manifest package `com.exteragram.messenger`; label resource `exteraAppName` resolves to `عيون الهاوية`; icon resource `0x7f0800f5` resolves to `res/drawable-nodpi-v4/abysside_obsidian_eye.webp`; ABI `arm64-v8a`; 27 DEX files; debug certificate confirmed.
- APK metadata was inspected, but no device install/launch test was performed. Package ID remains the ExteraGram package, so it is not a side-by-side Abysside install.
- Статус: Частично разблокировано. 12.10.6 branded baseline now builds successfully; update to 13.1.1, own package ID/Firebase registration and feature implementation remain open. Приоритет снижен с P0 до P1, так как компилируемая контрольная база теперь существует.

## ISSUE-0014 — CI resource guard был слишком строгим для старого upstream

- Дата: 2026-11-10
- Приоритет: P2
- Область: .github/workflows/build-android.yml
- Наблюдение: step удаления дублирующего AnalyticsInfo требовал ровно одну запись в strings_extera.xml. В предыдущем официальном commit 12.10.6 таких записей нет, поэтому fallback run 42888338477 завершился до установки JDK/SDK и до Gradle.
- Влияние: проверка несовместима с upstream версиями, где дубликат уже отсутствует.
- Решение: guard теперь удаляет запись только при ровно одном совпадении, принимает 0 совпадений как нормальное состояние и останавливается при более чем одном; базовый strings.xml по-прежнему должен содержать ровно одну запись.
- Коммит исправления: 54c3160d8bf405f0909eaf939cb9d18536bbc79a.
- Повторная проверка: run 42888629423 queued на момент записи.
- Статус: Закрыто — проверка пройдена. Повторный run 42888629423 прошёл resource guard и полностью собрал baseline APK.

## ISSUE-0015 — V3 navigation view не импортирует android.graphics.Path

- Дата: 2026-11-10
- Приоритет: P1
- Область: Library archive abysside_exteragram_panel_v3.zip, AbyssideGlassNavigationView.java
- Наблюдение: исходник объявляет поле Path и вызывает new Path(), но среди import отсутствует android.graphics.Path.
- Влияние: Java compiler выдаст cannot find symbol для Path; файл не может считаться готовым к интеграции.
- Решение: добавить точный import в рабочую копию и проверить javac/Gradle после интеграции. Оригинальный архив не изменять.
- Статус: Обнаружено.

## ISSUE-0016 — MainTabsActivity.patch имеет некорректные unified-diff hunks

- Дата: 2026-11-10
- Приоритет: P1
- Область: Library archive abysside_exteragram_integration.zip и panel_v3.zip, MainTabsActivity.patch
- Наблюдение: diff содержит голые маркеры @@ без диапазонов строк. Проверка git apply --check завершилась сообщением "patch with only garbage at line 4".
- Влияние: патч нельзя безопасно применить штатным git apply; его нельзя запускать в CI как есть.
- Решение: пересоздать patch против точного checkout и получить обычные unified diff hunk headers; проверить git apply --check на чистом checkout. Не менять оригинальный архив.
- Статус: Обнаружено.

## ISSUE-0017 — Интеграционный черновик не синхронизирует видимость, blur и insets

- Дата: 2026-11-10
- Приоритет: P1
- Область: MainTabsActivity.patch, INTEGRATION_FIX_NOTES.md
- Наблюдение: сам patch скрывает stock tabsView и добавляет custom view, но не передаёт новой панели изменения alpha/visibility/clickability из checkUi_tabsPosition(); blur drawable создавался относительно старого tabsView; высота панели 88dp отличается от штатной геометрии; не обновлены нижние insets/FAB/bulletin offsets и selected state.
- Влияние: панель может оставаться видимой/кликабельной при скрытии, blur будет обрезан/неправильно измерен, контент и FAB могут перекрываться, активная кнопка может показывать неверное состояние.
- Решение: сохранить stock navigation model, но синхронизировать custom view со всеми штатными state/visibility callbacks; создать blur host с правильными bounds; согласованно пересчитать wrapper height, bottom inset, FAB и bulletin offsets; обновлять selected action при смене destination.
- Статус: Обнаружено.

## ISSUE-0018 — Исторический panel draft содержит семь действий, текущая цель — шесть

- Дата: 2026-11-10
- Приоритет: P2
- Область: все версии AbyssideGlassNavigationView.java и MainTabsActivity.patch в Library
- Наблюдение: архивный компонент содержит семь действий: Contacts, Plugins, Calls, Saved, Archive, Settings, Profile. Текущая дорожная карта Abysside требует шесть настраиваемых иконок.
- Дополнительное уточнение: подтверждены шесть настраиваемых icon-only slots, прозрачное стекло с blur/depth, холодная серебристо-голубая окантовка, подсветка активной кнопки и синхронное скрытие с системной навигацией. Hide-on-scroll присутствует в требованиях. Точный набор шести действий и их стартовый порядок не подтверждены — не hardcode без решения пользователя.
- Влияние: прямое копирование исторического компонента не соответствует текущему требованию.
- Решение: использовать архив только как источник геометрии/рисования; спроектировать шесть пользовательских slots и согласовать, какое действие объединяется/убирается, не удаляя функции без решения пользователя.
- Статус: Обнаружено.

## ISSUE-0019 — Исходная сетка иконок имеет неверное расширение файла

- Дата: 2026-11-10
- Приоритет: P3
- Область: Library file 1000053938(2).png
- Наблюдение: имя заканчивается на .png, но сигнатура содержимого и file(1) определяют JPEG/JFIF, 1536×1536, 257112 bytes.
- Влияние: если использовать оригинал как PNG-ресурс, тип файла и метаданные будут противоречить фактическому содержимому.
- Решение: оригинал в Library оставить неизменным; в документации отметить фактический MIME/signature. Для Android использовать проверенную производную WebP, не копировать файл с ложным расширением в drawable.
- Статус: Исправлено в документации; оригинал не изменён.

## ISSUE-0020 — Есть расхождение в записанной позиции выбранной иконки

- Дата: 2026-11-10
- Приоритет: P2
- Область: assets/branding/README.md, docs/UPLOADED_REFERENCE_ASSETS_2026-11-10.md
- Наблюдение: проектная документация фиксирует второй ряд, третью колонку, тогда как более ранняя инструкция пользователя указывала второй ряд, четвёртое изображение.
- Влияние: существующая WebP-производная может быть сделана не из той плитки, которую пользователь окончательно выбрал.
- Решение: не заменять текущий ресурс автоматически. Сверить оригинальную сетку и окончательный выбор пользователя, после подтверждения пересоздать производную и записать crop/hash.
- Статус: Требуется подтверждение.

## ISSUE-0021 — В LEGACY_PANEL_ARCHIVES.md указано, что панель уже есть в активном коде

- Дата: 2026-11-10
- Приоритет: P2
- Область: assets/references/LEGACY_PANEL_ARCHIVES.md
- Наблюдение: заголовок описания утверждал, что в текущей кодовой базе уже есть floating capsule и три quick actions. Recursive tree показывает, что custom/overlay содержит только README, .gitkeep и фирменный WebP; Java/Kotlin panel code отсутствует.
- Влияние: неверный статус мог заставить продолжить разработку от кода, которого нет в активной ветке.
- Решение: текст исправлен: архивы — исторические Library-референсы, активная реализация панели ещё не интегрирована.
- Статус: Исправлено — требуется повторная проверка.

## ISSUE-0022 — Behavioral reference plugin содержит встроенный DEX и reflection loader

- Дата: 2026-11-10
- Приоритет: P2
- Область: assets/references/CompactNavPlus_Standalone_1.0.7.plugin
- Наблюдение: исходник содержит base64 DEX payload, reflection/dynamic proxy и runtime module patching; также добавляет Saved, Archive, Plugins и search controls.
- Влияние: прямой перенос DEX/runtime injection создаёт ненужный риск совместимости, безопасности и диагностики; это не должно стать зависимостью Abysside.
- Решение: оставить файл только как статический behavioral reference. Переносить лишь понятную логику действий и настройки, переписав её нативно на Java/Kotlin в overlay; DEX_B64, runtime loader и чужой plugin lifecycle не переносить.
- Статус: Обнаружено; reference изолирован документацией.


## ISSUE-0023 — Upstream audit содержал противоречивый статус контрольной сборки

- Дата: 2026-11-10
- Приоритет: P2
- Область: docs/UPSTREAM_AUDIT_2026-11-10.md
- Наблюдение: после успешного run `42888629423` отдельные абзацы продолжали утверждать, что fallback commit 12.10.6 ещё не собран.
- Влияние: неверная handoff-информация могла блокировать дальнейшую разработку и вызывать повторные проверки.
- Решение: раздел 6 синхронизирован с реальными run metadata и artifact; добавлены сведения о первом branding patcher и package-bound manifest references.
- Коммит исправления: `c9cd9178b491b76a8b492dc1f9dca9b023659ed9`.
- Статус: Исправлено — требуется повторная проверка.


## ISSUE-0024 — Для отдельного package ID отсутствует Firebase app config Abysside

- Дата: 2026-11-10
- Приоритет: P1
- Область: `TMessagesProj/google-services.json`, `TMessagesProj_AppStandalone/google-services.json`, `TMessagesProj_AppStandalone/build.gradle`
- Наблюдение: Google Services JSON содержит clients для `com.exteragram.messenger` и Telegram package IDs, но не для `com.abysside.messenger`; standalone module применяет Google Services и Crashlytics Gradle plugins.
- Влияние: простая замена `APP_PACKAGE` может остановить Gradle на Google Services task либо нарушить Firebase initialization, push notifications и crash reporting. Нельзя подменять package_name в JSON без регистрации приложения в Firebase.
- Решение: получить отдельный Firebase Android app config для `com.abysside.messenger` либо отдельно спроектировать и проверить debug build без Firebase/Crashlytics. Не переносить ключи/конфиги upstream как будто они принадлежат Abysside.
- Статус: Обнаружено; package ID не менялся.


## ISSUE-0025 — D8/R8 выдаёт массовые предупреждения Kotlin metadata

- Дата: 2026-11-10
- Приоритет: P2
- Область: Android Gradle build, D8/R8 Kotlin metadata rewriting
- Наблюдение: в текущем run `42892227821` зафиксировано не менее 2,739 строк `WARNING: D8: Unexpected error during rewriting of Kotlin metadata`; в предыдущем успешном baseline run `42888629423` — 2,779 таких предупреждений.
- Влияние: очень большой build log затрудняет поиск реальных ошибок; вероятно несовпадение версии Kotlin metadata и R8 8.6.27. Это предупреждения, не Java compile errors. Run `42892227821` завершился success, поэтому на данном baseline они non-blocking.
- Решение: дождаться итогового результата; если сборка успешна, зафиксировать как non-blocking upstream warning. Затем сверить Kotlin/AGP/R8 versions и проверить безопасное обновление без изменения runtime.
- Статус: Наблюдается как non-blocking upstream warning; не блокирует ARM64 debug build.

## ISSUE-0026 — Название upload step не соответствует branded artifact

- Дата: 2026-11-10
- Приоритет: P3
- Область: .github/workflows/build-android.yml
- Наблюдение: artifact name уже изменён на `abysside-branded-arm64-debug`, но display name upload step всё ещё `Upload ExteraGram baseline APK`.
- Влияние: вводит в заблуждение в GitHub Actions UI; на содержимое APK не влияет.
- Решение: переименовать step в `Upload Abysside-branded baseline APK` при следующем изменении workflow, чтобы не отменять текущую сборку.
- Статус: Обнаружено; косметическое несоответствие.

## 2026-11-11 — Corrected run #250 and reference archive

- Run `42895042462` (#250) completed SUCCESS; Gradle ARM64 build and artifact upload passed. Artifact ID `13800253215`, ZIP digest `c29a183074d6dce03bb8d9ca30f1062eac23dab49958d5b5e6d44729ffade245`.
- `GlassTabView.setIconOnly(boolean)` and Saved/Archive/Plugins icon enum values compile. The method is not yet invoked by `MainTabsActivity`; no complete six-action panel or routing exists.
- `LightDialogCards_v1_5_1.plugin` audited and archived losslessly as `assets/references/LightDialogCards_v1_5_1.plugin.bz2`. SHA-256 `0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5`; Python AST parse successful. Audit `assets/references/LightDialogCards_AUDIT.md`.
- Distinguish references: CompactNavPlus = bottom navigation; Light Dialog Cards = dialog list cards.
- Remaining: inspect artifact contents/device behavior; implement six-slot action registry and native dialog-card renderer; package ID/Firebase/release signing blockers remain.


## NAV-004 — icon-only GlassTabView still measures hidden label text

- Приоритет: P1 (layout correctness; обнаружено до включения API в UI).
- Файл upstream: TMessagesProj/src/main/java/org/telegram/ui/Components/glass/GlassTabView.java; layout: TMessagesProj/src/main/java/org/telegram/ui/MainTabsLayout.java.
- Причина: GlassTabView.measureTextWidth() measures textView.getText() regardless of TextView visibility. Existing setIconOnly(boolean) only sets GONE and changes icon layout params, so MainTabsLayout continues assigning widths based on hidden labels.
- Дополнительный риск: setText() called after enabling icon-only must update a saved label rather than reveal/measure text; disabling icon-only must restore the latest label.
- Fix: add iconOnly flag and saved label field; setText() stores the value while icon-only; setIconOnly(true) saves current label, clears measured TextView text, hides label and centers icon/avatar; setIconOnly(false) restores saved label and standard icon layout.
- Status: identified during source review; do not claim icon-only UI acceptance. Fix will be applied after current build #264 completes to avoid cancelling the active build.


## ASSET-002 — launcher icon crop did not match user's selected tile

- Приоритет: P1 branding correctness.
- Source: Library image 1000053938(2).png, 1536×1536, file ID file_0000000069b481f4bb756531402eb2fc.
- User's explicit selection: row 2, column 4. The repository README/crop described row 2, column 3; the existing WebP SHA-256 851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953 is therefore not the selected image.
- Correct tile visually verified: hooded figure with one glowing eye. Crop x=920..1225, y=320..625, resize 512×512 WebP.
- Correct derivative prepared: 8,152 bytes, SHA-256 6e6ee44f854e522ef4ac2b60eb736c66a000eab09696b10d3e504f4128ebd4bd.
- Status: correction prepared locally; replace overlay drawable and patcher expected hash after current build #264 finishes. Do not ship the old crop.


## ASSET-003 — CompactNavPlus repository copy differs from user's uploaded source

- Приоритет: P1 (reference integrity; предотвращение переноса не той версии панели).
- User's authoritative Library file: file_00000000b4ac824384646f0840bd22fb, 82,583 bytes, SHA-256 8d33b5c953d614ff5809d69c36d0942b3c531f80dab23b4952dfd543e184c82c.
- Existing GitHub file at assets/references/CompactNavPlus_Standalone_1.0.7.plugin: 81,107 text characters, blob SHA e7ae9d7f5fb01d0b6019382600b0e213da480992. It is not byte-identical to the upload.
- The Library original remains intact. Keep the GitHub copy as an alternate/legacy reference and do not use it as the exact plugin source. A lossless archive of the exact upload is still pending.


## 2026-11-11 — follow-up verification and fixes

- Run #264 `43058516454` SUCCESS; artifact ID `13873900908`; extracted APK SHA-256 `a0b48eaad7eb4d10e491339f648321b78ef39212fb28bb6ac11b953a2e3076aa`. Device install remains untested.
- ASSET-002: corrected crop from row 2, column 4 committed in `54e326cd6ad22c80a855f15ed058fa45095d2b37`; correct 512×512 WebP SHA-256 `749de078a1bebce0f6e121390da9a994123023919988cf8122fc7363039934c3`. Status: source corrected, run #265 compile pending.
- NAV-004: patcher now adds saved-label/iconOnly state; `setText` updates saved label while icon-only, `setIconOnly` clears measured text, hides label and centers image/avatar, false restores label and normal layout. Status: source patch committed, compile pending run #265.
- NAV-005: default action selection must prioritize Feed over Contacts because native tab visibility gives Feed precedence. Config corrected; run #265 will compile it.
- ASSET-003 remains open: uploaded CompactNavPlus file differs from existing GitHub copy; original remains in Library, exact repository archive still pending.


## 2026-11-11 — follow-up verification and fixes

- Run #264 `43058516454` SUCCESS; artifact ID `13873900908`; extracted APK SHA-256 `a0b48eaad7eb4d10e491339f648321b78ef39212fb28bb6ac11b953a2e3076aa`. Device install remains untested.
- ASSET-002: corrected crop from row 2, column 4 committed in `54e326cd6ad22c80a855f15ed058fa45095d2b37`; correct 512×512 WebP SHA-256 `749de078a1bebce0f6e121390da9a994123023919988cf8122fc7363039934c3`. Status: source corrected, run #265 compile pending.
- NAV-004: patcher now adds saved-label/iconOnly state; `setText` updates saved label while icon-only, `setIconOnly` clears measured text, hides label and centers image/avatar, false restores label and normal layout. Status: source patch committed, compile pending run #265.
- NAV-005: default action selection must prioritize Feed over Contacts because native tab visibility gives Feed precedence. Config corrected; run #265 will compile it.
- ASSET-003 remains open: uploaded CompactNavPlus file differs from existing GitHub copy; original remains in Library, exact repository archive still pending.


## ISSUE-0027 — загрязнённые remote branches и неподтверждённый APK artifact

- Дата: 2026-11-12.
- Приоритет: P0 — целостность проекта и достоверность поставки.
- Каноническая ветка: `abysside/exteragram-base`.
- Проверка: recursive Git tree и все текстовые файлы канонической ветки проверены. На проверенном HEAD нет запрещённых старых идентификаторов или соответствующих им путей.
- Историческое наблюдение на дату первичной проверки: default branch и семь других remote branches содержали запрещённые старые каталоги, классы, ресурсы и/или workflow-файлы. Эти refs впоследствии удалены владельцем репозитория; актуальный результат указан в финальном обновлении ниже.
- Артефакт около 108 MB, упомянутый в предыдущем уведомлении, связан с непроверенным контекстом ветки/workflow. Не доказано, что это Abysside, его package ID и набор функций не подтверждены. Артефакт не является релизом, не распространять и не устанавливать.
- Причина повторения: предыдущая проверка следила не за канонической веткой и не проверяла происхождение APK до объявления успеха.
- Меры: добавлены `docs/SECURITY_POLICY.md` и `docs/FILE_MAP.md`; обновлены правила `docs/START_HERE.md` и README. Перед каждым build-success сообщением требуется проверить repository, branch, HEAD SHA, workflow commit, Gradle step, Upload APK, загруженный artifact, manifest package ID и функциональный состав.
- На момент первичной проверки интеграция не позволяла удалить refs самостоятельно; пользователь выполнил удаление вручную. Актуальный результат подтверждён live branch listing в финальном обновлении ниже.
- Статус: очистка remote refs закрыта; карантин ранее неподтверждённого APK остаётся открытым до отдельной проверки.


### ISSUE-0027 update — 2026-11-12

- Default branch is now confirmed as `abysside/exteragram-base`; `main` has been removed by the repository owner.
- Useful project records and the recovered preview image from the two temporary branches have been consolidated into `docs/exteragram/`, including full historical logs/specifications under `docs/exteragram/recovered/`.
- The two temporary branches have now been deleted by the user; the live GitHub branch listing contains only `abysside/exteragram-base`.
- The canonical branch is the only branch approved for development. The recovered project knowledge is retained under `docs/exteragram/`.
- Remote branch cleanup is complete; the unverified APK provenance check remains separate.


### ISSUE-0027 final update — 2026-11-12

- Live GitHub branch listing now contains exactly one branch: `abysside/exteragram-base`, which is also the default branch.
- The user deleted `main`, `abysside/identity-cleanup` and `abysside/plugin-imports`; none appears in the current branch listing.
- Project information recovered from the two temporary branches is preserved under `docs/exteragram/`.
- **Remote branch cleanup portion: closed — live branch listing verified.**
- **Unverified ~108 MB artifact portion: remains quarantined** until provenance/package/feature checks can be completed. Do not distribute or install it.


## ISSUE-0028 — рассинхронизация SHA-256 navigation config в guarded patcher

- Дата обнаружения: 2026-11-12.
- Приоритет: P1 для CI; не влияет на APK, уже собранный run #264.
- Область: `custom/apply_abysside_patches.py`, `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/abysside/AbyssideNavigationConfig.java`.
- Наблюдение: run #266 (`43061831524`, commit `16abfc462bf378a70ccb67677662c74762ead86e`) остановился на шаге guarded patcher до JDK/Gradle. Лог показал ожидаемую SHA `1c87ddab17e7cae90296e9769e5065f2545a29f86a00f0b35dddd7fd38ad306c` против фактической `d442fa601c91d22ef46282a63e463e56437c4218bc77e5dc16dc692900901e46` для config source.
- Повторная проверка run #264 (`43058516454`) подтвердила, что overlay с action/config model, icon-only API и типами иконок прошёл patcher, Gradle `assembleArm64Debug` и upload APK: `BUILD SUCCESSFUL in 8m 56s`. Artifact ID `13873900908`; это compile validation модели и API, не готовая панель и не отдельный package ID.
- Исправление: commit `0e45734d782d6250422b9a6f99e9b878fc397e29` синхронизировал ожидаемую SHA-256 с фактическим содержимым config source. Новый CI run #267 (`43263306114`) выполняется; до его завершения исправление не считать проверенным.
- Статус: кодовая причина исправлена; ожидается подтверждение run #267. Если он пройдёт, проверить patcher, Gradle и artifact; если нет — разобрать следующий конкретный лог до изменения исходников.
