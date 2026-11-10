# Аудит закреплённой исходной платформы ExteraGram

Дата проверки: 2026-11-10  
Официальный upstream: https://github.com/thebadinteger/exteraGram  
Последний upstream main на момент проверки: de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480.  
Временный commit, закреплённый в workflow для контрольной сборки: 1ef789d2b3098d35f361988b86286bdfa3299dab.  
Commit message: update to 13.1.1 beta 20261026.  
Recursive tree: 37,680 entries; truncated=false.

## 1. Подтверждённая структура сборки

Корневые Gradle modules:
- :TMessagesProj
- :TMessagesProj_App
- :TMessagesProj_AppHuawei
- :TMessagesProj_AppHockeyApp
- :TMessagesProj_AppStandalone
- :TMessagesProj_AppTests

Текущий workflow использует:
- :TMessagesProj_AppStandalone:assembleArm64Debug
- ARM64 ABI
- JDK 17
- Android compile SDK 36
- Android build tools 35.0.0
- NDK 27.2.12479018

Значения последнего upstream main (13.1.1 beta):
- APP_VERSION_CODE=72379
- APP_VERSION_NAME=13.1.1
- APP_PACKAGE=com.exteragram.messenger

Значения временного workflow baseline (12.10.6):
- APP_VERSION_CODE=71129
- APP_VERSION_NAME=12.10.6
- APP_PACKAGE=com.exteragram.messenger

Следствие: контрольный APK пока не является отдельным пакетом Abysside. Application ID должен быть безопасно изменён на com.abysside.messenger в рамках отдельного проверенного патча, включая связанные authorities, permissions, manifest, Firebase и другие package-bound настройки.

## 2. Точки входа для нижней навигации

- MainTabsActivity: TMessagesProj/src/main/java/org/telegram/ui/MainTabsActivity.java
- MainTabsLayout: TMessagesProj/src/main/java/org/telegram/ui/MainTabsLayout.java
- MainTabsUiHelper: TMessagesProj/src/main/java/com/exteragram/messenger/utils/ui/MainTabsUiHelper.java

В MainTabsActivity создаётся массив из шести GlassTabView, а в layout добавляются шесть визуальных контролов. Однако getTabsCount() возвращает 3 или 4 страницы ViewPager в зависимости от включённости Contacts/Feed. indexToPosition() отображает несколько табов на одну позицию. Поэтому шесть существующих view нельзя считать шестью независимыми страницами или свободными action slots.

MainTabsUiHelper управляет высотой панели, отступами, стилем Material 3, inset и геометрией FAB. Перед изменением панели необходимо проверить весь navigation/click callback path, ViewPager mapping, скрытие Contacts/Feed/Calls, account switching и tablet layout.

Подробная проверка 12.10.6 source (commit `1ef789d2b3098d35f361988b86286bdfa3299dab`):
- `MainTabsActivity.createView()` создаёт шесть `GlassTabView` в массиве, но добавляет их в порядке `[0, 5, 1, 2, 3, 4]`.
- `checkUi_contactsOrFeedTabVisible()` показывает либо Feed (`tabs[5]`), либо Contacts (`tabs[1]`); `checkUi_callTabVisible()` показывает либо Calls (`tabs[3]`), либо Settings (`tabs[2]`). Следовательно, одновременно отображаются не все шесть, а обычно четыре варианта/слота: Chats, Contacts-or-Feed, Calls-or-Settings, Profile.
- `getTabsCount()` возвращает 3 или 4 страницы. `indexToPosition()` связывает Contacts и Feed с одной страницей, Calls и Settings — с другой; `selectTab()` выделяет все визуальные tab views, у которых совпадает page position.
- `onTabClicked()` не является универсальным action router: он переводит индекс в ViewPager position, а повторное нажатие прокручивает текущий `TabFragmentDelegate` наверх.
- `createBaseFragmentAt()` создаёт `DialogsActivity`, `FeedActivity`/`ContactsActivity`, `CallLogActivity`/`SettingsActivity` и `ProfileActivity` в этих трёх/четырёх позициях.
- `MainTabsLayout` сам измеряет ширину по текстовым метрикам, использует три прохода размеров текста и отступов; `MainTabsUiHelper` задаёт высоту 64dp для Material 3 или 72dp для legacy, FAB offset 64dp, bottom inset и blur/stroke геометрию.
- Вывод для Abysside: шесть настраиваемых иконок должны иметь отдельный action registry и selected-state model; нельзя просто переставить существующие `tabs[]` или изменить `indexToPosition()`. Нужно сохранить ViewPager lifecycle, callbacks видимости, blur host, insets, FAB/bulletin offsets, account switching и tablet behavior. Дополнительные действия (Saved, Archive, Plugins) должны иметь собственные безопасные маршруты и тесты.

## 3. Плагины и задержка запуска

Подтверждённые файлы:
- TMessagesProj/src/main/java/com/exteragram/messenger/ExteraConfig.java
- TMessagesProj/src/main/java/com/exteragram/messenger/plugins/PluginsController.java
- TMessagesProj/src/main/java/com/exteragram/messenger/plugins/PythonPluginsEngine.java
- TMessagesProj/src/main/java/com/exteragram/messenger/plugins/utils/PluginsWatchdog.java
- TMessagesProj/src/main/java/com/exteragram/messenger/plugins/ui/PluginsActivity.java

Подтверждённый lifecycle:
1. ExteraConfig.init() вызывает PluginsController.init(...).
2. PluginsController проверяет, включён ли engine, готовит plugin directory/preferences/watchdog и запускает engine init через plugins queue.
3. PythonPluginsEngine.init() инициализирует Python SDK.
4. При выключенном safe mode выполняется инициализация plugin_settings, затем вызывается loadPlugins().
5. loadPlugins() получает список файлов .py, последовательно проходит по ним, валидирует и регистрирует плагины; завершение передаётся обратно на UI thread.
6. Проверка обновлений планируется через 5000 мс. Это отдельная операция и само по себе не доказывает, что именно она вызывает задержку интерфейса.

Вывод: есть конкретная точка для профилирования, но пока нет замеров, позволяющих заявить, что первый кадр блокируется именно плагинами. Не менять lifecycle на lazy/deferred до снятия baseline и проверки зависимостей.

Дополнительная сверка точного call path в 12.10.6:
- `ExteraConfig.init()` вызывает `PluginsController.init(getPluginsSafeMode(), callback)` после загрузки config.
- `PluginsController.init()` проверяет поддержку/включение engine, поднимает watchdog и preferences, создаёт plugin directory и вызывает каждый engine через `pluginsQueue`.
- `PythonPluginsEngine.init()` вызывает `getPython()` и `initSdk()`, затем при выключенном safe mode планирует `Updater.checkUpdates()` через `AndroidUtilities.runOnUIThread(..., 5000L)`. Это задержанный update check, а не доказанная пауза перед загрузкой плагинов.
- После initSdk выполняется `plugin_settings.init(...)`, затем `PipController.cleanup()` и `loadPlugins(callback)`. `loadPlugins()` снова ставит задачу в `pluginsQueue`, перечисляет `.py`, валидирует и загружает каждый файл по очереди, затем callback возвращается на UI thread.
- В исходнике уже есть `PYTHON_INIT` log messages, но они не содержат монотонных timestamp/duration и не измеряют первый кадр, каждый plugin validation/load или UI callback.
- Профилирование должно поставить monotonic markers: app process start, ApplicationLoader init, ExteraConfig.init start/end, first Activity frame, plugins queue start, Python SDK ready, plugin directory scan start/end, per-plugin validate/load/on_load start/end, callback UI. Сравнить cold start с 0/1/5/10+ plugins и safe mode on/off. Не предполагать, что 5 секунд — это причина видимой задержки.

## 4. Signing и безопасность

В upstream tree присутствует TMessagesProj/config/release.keystore. В gradle.properties закреплённого upstream также присутствуют открытые значения release signing password/alias. Standalone build.gradle ссылается на этот keystore в signingConfigs debug/release.

Правило Abysside:
- не копировать этот keystore и пароли в собственный репозиторий;
- не использовать upstream signing identity для релизной подписи Abysside;
- создать отдельный keystore и хранить его только в защищённых секретах;
- debug/release signing для Abysside явно разделить;
- проверить package ID и подпись итогового APK до установки.

## 5. Ресурсы и upstream patch points

В закреплённом upstream найдены:
- gradle.properties
- settings.gradle
- TMessagesProj/build.gradle
- TMessagesProj_AppStandalone/build.gradle
- TMessagesProj/src/main/AndroidManifest.xml
- TMessagesProj/src/main/res/values/strings.xml
- TMessagesProj/src/main/res/values/strings_extera.xml

Workflow удаляет одну дублирующую строку AnalyticsInfo из strings_extera.xml и проверяет, что базовая строка остаётся ровно одна. Это отдельная baseline compatibility workaround; её не следует путать с патчами Abysside.

## 6. Результат контрольной компиляции

GitHub Actions run 42885319247 checkout-ил этот commit и прошёл setup JDK/SDK, но упал на :TMessagesProj:compileDebugJavaWithJavac. Job log фиксирует 721 ошибки в 17 Java-файлах. Крупнейшие группы: FormattedTranslation.java (410) и ApiController.java (204). В исходниках присутствуют невалидные decompiler placeholders вида `?? r18`, `?? r1`, а также некорректные выражения. APK не создан.

Предыдущий официальный commit `1ef789d2b3098d35f361988b86286bdfa3299dab` — версия 12.10.6 от 2026-10-02. В нём присутствуют MainTabsActivity, MainTabsUiHelper и plugin engine, но часть файлов более новой версии отсутствует. Временный workflow закреплён на этом commit; run `42888629423` подтвердил успешную сборку ARM64 debug APK и загрузку artifact `exteragram-arm64-baseline` (150,130,503 bytes; ID `13798296287`; SHA-256 `4bda9e8baaf23c3e50e38a3dc4d4d70f3d4354e1d6daa2a3e09f5fc252117835`; expiry 2026-11-17 19:58 UTC). Это компилируемая контрольная база, но не Abysside APK и не доказательство установки на устройстве.

Run `42888338477` остановился до Gradle из-за слишком строгого guard для AnalyticsInfo. Guard исправлен commit `54c3160d8bf405f0909eaf939cb9d18536bbc79a`; повторный run `42888629423` прошёл Gradle и upload artifact. Перед окончательным выбором базы всё равно сравнить API, функции и регрессии 12.10.6 относительно 13.1.1.
## 7. Правила создания overlay/patcher

- Перед патчем сверить точный pinned commit и SHA каждого изменяемого файла.
- Каждый патч должен проверять точное число совпадений/anchor и завершаться ошибкой при неожиданном состоянии.
- Не применять глобальные regex замены package ID без анализа manifest authorities, provider paths, permissions, deep links, Firebase и Gradle.
- Сначала создать минимальный брендинг-патч и проверить APK metadata.
- Затем реализовывать UI небольшими независимыми этапами.
- Не переносить plugin DEX/runtime reference в приложение; использовать его только как описание поведения.
- После каждого изменения запускать CI и проверять конкретный APK artifact.

## 9. Первичная интеграция брендинга (2026-11-10)

- В репозитории создан `custom/apply_abysside_patches.py`; patcher закреплён за точным upstream commit `1ef789d2b3098d35f361988b86286bdfa3299dab` и проверяет SHA-256 исходной иконки перед копированием.
- Первый слой меняет только launcher label на `عيون الهاوية`, `AppName`, launcher icon и round icon. Функциональные возможности, package ID и навигация пока не изменяются.
- Workflow вызывает patcher перед baseline resource guard/build, а push path filter теперь включает `custom/**`.
- Patcher убирает явную привязку debug build к upstream `release.keystore`; debug build должен использовать стандартный debug signing key Android Gradle Plugin. Release/standalone signing ещё не переведён на собственный ключ и остаётся открытой задачей.
- Изменения patcher/workflow закоммичены, но новый CI run с patcher пока не подтверждён. Не объявлять слой брендинга проверенным до прохождения patcher + Gradle build + artifact inspection.

### Package ID и manifest audit

- `TMessagesProj_AppStandalone/build.gradle` задаёт `defaultConfig.applicationId = APP_PACKAGE`; `gradle.properties` сейчас содержит `APP_PACKAGE=com.exteragram.messenger`.
- Standalone manifest использует `${applicationId}` для части permission/authority значений, однако основной `TMessagesProj/src/main/AndroidManifest.xml` содержит hardcoded package-bound permission names, taskAffinity и provider authorities под `com.exteragram.messenger`.
- Некоторые `com.exteragram.messenger.*` строки в manifest являются именами реальных Java component classes и не должны механически переименовываться вместе с application ID.
- Перед изменением package ID нужно разделить реальные class names и package-bound authorities/permissions, проверить merged manifest, provider authorities, deep links, Firebase/Google Services config и app-specific storage. Текущий patcher намеренно не меняет application ID.
- Проверены `TMessagesProj/google-services.json` и `TMessagesProj_AppStandalone/google-services.json`: clients есть для `com.exteragram.messenger` и Telegram package IDs, но нет для `com.abysside.messenger`. Standalone module применяет Google Services и Crashlytics plugins. Без отдельной Firebase app registration/config или отдельно проверенного Firebase-disabled build package rename может сломать сборку, push и crash reporting.

## 8. Открытые вопросы

- Проверить точный момент вызова ExteraConfig.init() относительно первого кадра Activity.
- Проверить все callbacks и условия видимости шести tab views.
- Определить минимальный набор package-bound строк/ресурсов/authority для отдельной установки.
- Проверить, требуется ли собственная Firebase конфигурация или её можно отключить для standalone build.
- Проверить upstream signing task configuration и заменить её для Abysside до release build.

