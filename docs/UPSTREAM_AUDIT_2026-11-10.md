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

Предыдущий commit `1ef789d2b3098d35f361988b86286bdfa3299dab` — версия 12.10.6 от 2026-10-02. В нём присутствуют MainTabsActivity, MainTabsUiHelper и plugin engine, но отсутствуют некоторые новые файлы текущей версии. Предварительно проверенные ApiController и IconShapeHelper в предыдущем commit не содержат текущих `??`-placeholder ошибок. Это только кандидат для контрольной проверки, не утверждение об успешной сборке.

Upstream main указывает на тот же commit, поэтому простая смена названия ветки не решает проблему. Родительский commit 1ef789d2b3098d35f361988b86286bdfa3299dab относится к версии 12.10.6; предварительная проверка двух файлов показала отсутствие части текущих placeholder-проблем, но этот commit ещё не собран. Временный workflow baseline теперь использует этот commit, поскольку run 42888629423 подтвердил сборку. Перед окончательным выбором всё равно сравнить функции/регрессии относительно 13.1.1.

Для проверки кандидата workflow временно закреплён на предыдущем официальном commit `1ef789d2b3098d35f361988b86286bdfa3299dab`. Первый run 42888338477 остановился до Gradle из-за слишком строгого guard для AnalyticsInfo; guard исправлен. Повторный run 42888629423 завершился success, собрал ARM64 debug APK и загрузил artifact exteragram-arm64-baseline (150,130,503 bytes; ID 13798296287; expiry 2026-11-17 19:58 UTC). Этот baseline можно использовать для дальнейшей интеграции, но не выдавать за Abysside.

## 7. Правила создания overlay/patcher

- Перед патчем сверить точный pinned commit и SHA каждого изменяемого файла.
- Каждый патч должен проверять точное число совпадений/anchor и завершаться ошибкой при неожиданном состоянии.
- Не применять глобальные regex замены package ID без анализа manifest authorities, provider paths, permissions, deep links, Firebase и Gradle.
- Сначала создать минимальный брендинг-патч и проверить APK metadata.
- Затем реализовывать UI небольшими независимыми этапами.
- Не переносить plugin DEX/runtime reference в приложение; использовать его только как описание поведения.
- После каждого изменения запускать CI и проверять конкретный APK artifact.

## 8. Открытые вопросы

- Проверить точный момент вызова ExteraConfig.init() относительно первого кадра Activity.
- Проверить все callbacks и условия видимости шести tab views.
- Определить минимальный набор package-bound строк/ресурсов/authority для отдельной установки.
- Проверить, требуется ли собственная Firebase конфигурация или её можно отключить для standalone build.
- Проверить upstream signing task configuration и заменить её для Abysside до release build.

