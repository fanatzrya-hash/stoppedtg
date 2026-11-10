# Abysside — текущий статус

Дата обновления: 2026-11-10
Репозиторий: fanatzrya-hash/stoppedtg
Ветка: abysside/exteragram-base

## Краткий статус

Первая branding-сборка Abysside-branded ExteraGram 12.10.6 успешно создана и проверена по содержимому APK. Это ещё не полноценный Abysside: package ID пока остаётся com.exteragram.messenger, пользовательские функции не реализованы, установка/запуск на физическом устройстве не проверены.

## Текущая исходная база

- Единственная платформа: официальный ExteraGram, upstream thebadinteger/exteraGram.
- Временная компилируемая версия: 12.10.6, commit 1ef789d2b3098d35f361988b86286bdfa3299dab.
- Более новый upstream 13.1.1, commit de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480, не компилируется: run 42885319247 завершился с 721 Java errors в 17 файлах. См. ISSUE-0013.
- Workflow .github/workflows/build-android.yml закреплён за 12.10.6 и вызывает custom/apply_abysside_patches.py перед Gradle.

## Подтверждённые сборки

### Branding baseline — успешно

- Run 42892227821 — success.
- Artifact abysside-branded-arm64-debug, ID 13798768850.
- ZIP size 150142090 bytes; ZIP SHA-256 7f31c7907351541515e6dcf8f18fee56d0ddd57b77182458b60320f525479326.
- APK size 256225992 bytes; APK SHA-256 3a33c32a7e9ede28c41d71349fc286a8085c2a3ef68b809036d768e95bc77757.
- Проверены binary manifest и resources.arsc: package ID com.exteragram.messenger; label exteraAppName разрешается в عيون الهاوية; icon resource 0x7f0800f5 разрешается в res/drawable-nodpi-v4/abysside_obsidian_eye.webp.
- SHA-256 извлечённой иконки совпадает с оригиналом: 851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953.
- ABI: arm64-v8a; 27 DEX files.
- APK v2 certificate subject CN=Android Debug, O=Android, C=US; fingerprint DF:49:E4:52:47:69:65:B5:C6:0D:92:FF:D7:CB:62:47:25:F6:11:6D:ED:47:06:11:CB:B9:12:21:4C:70:40:3E. Debug variant больше не использует upstream release keystore.
- Artifact expires 2026-11-17T20:17:43Z.
- Не тестировались установка и запуск на физическом устройстве. Из-за package ID APK не предназначен для установки рядом с существующим ExteraGram.

### Icon-only navigation API — CI выполняется

- Новый patcher commit 98d5ddc5c1043cccef49bac4b6b297991543cbf9 добавляет GlassTabView.setIconOnly(boolean) и static TabAnimation icon types SAVED, ARCHIVE, PLUGINS.
- Corrected run 42895042462: checkout, guarded patcher, resource guard, JDK и Android SDK setup прошли success; Gradle ARM64 build выполняется.
- Intermediate run 42895006190 отменён concurrency до выполнения patcher. Ошибка double-escaped newline anchor исправлена до corrected run.
- Не считать icon-only API готовым до успешного Gradle compile и artifact inspection.

## Состояние кода и overlay

- custom/overlay/ содержит один фирменный WebP и README; Java/Kotlin/XML feature code ещё не добавлен.
- custom/apply_abysside_patches.py существует. Сейчас он применяет branding, отключает upstream custom debug signing, добавляет icon-only API и статические иконки Saved/Archive/Plugins.
- Workflow отслеживает custom/** и вызывает patcher до Gradle.
- Полный action registry, шесть независимых destinations, editor порядка/действий и routing пока не реализованы.
- Архитектура панели: docs/design/ABYSSIDE_NAVIGATION_MODEL.md.
- В проектном реестре 26 проблем и рисков: docs/issues/ISSUES.md; правила: docs/issues/README.md.

## Открытые P1 блокеры

1. ISSUE-0003 / ISSUE-0007: полноценный feature patcher и функциональный overlay ещё не реализованы.
2. ISSUE-0009 / ISSUE-0024: целевой package ID com.abysside.messenger отсутствует в upstream Firebase/Google Services config. Для отдельного package нужна собственная Firebase app registration/config либо отдельно проверенный Firebase-disabled debug build; не подменять package_name в чужом JSON.
3. ISSUE-0010: debug signing исправлен и проверен, но собственный release keystore и release signing ещё не настроены.
4. ISSUE-0013: 13.1.1 не компилируется; 12.10.6 используется как временная контрольная база.

## Другие подтверждённые технические выводы

- Нижняя навигация ExteraGram 12.10.6 создаёт шесть GlassTabView, но Contacts/Feed и Calls/Settings взаимоисключающие; обычно одновременно видны четыре варианта. Для шести независимых слотов нужен action registry и отдельный selected-state model.
- Plugin lifecycle: ExteraConfig.init → PluginsController.init → PythonPluginsEngine.init → initSdk → plugin_settings.init → loadPlugins на pluginsQueue. Таймер 5000ms относится к отложенному update check, а не к доказанной задержке загрузки. Нужны monotonic profiling markers. См. ISSUE-0012.
- D8/R8 выдал 2739 Kotlin metadata warnings в branded run; предыдущая успешная baseline сборка имела 2779. Оба build run успешны/неблокирующие; см. ISSUE-0025 и ISSUE-0026.
- CompactNavPlus reference содержит DEX/reflection loader; использовать только как статический reference, не переносить runtime loader.
- Есть неразрешённое расхождение в описании позиции исходной иконки (второй ряд, третья/четвёртая колонка); текущую проверенную производную не менять без подтверждения пользователя.

## Матрица функций

| Функция | Реализация | Проверка |
|---|---|---|
| Арабское имя и launcher icon | Branding patcher; CI build success | APK resources проверены |
| Icon-only tab API | Patcher добавляет метод и icon types | Gradle compile run 42895042462 pending |
| Нижняя панель: шесть действий и редактор | Архитектура описана; routing/config ещё нет | Нет |
| Стеклянная тема и composer | Требование/roadmap | Нет |
| Скрытие и замок аккаунтов / Hidden Vault | Требование/roadmap; нужен security design | Нет |
| Ghost Mode и журнал приватности | Требование/roadmap; нужен API audit | Нет |
| Профили и безопасный режим плагинов | Требование/roadmap | Нет |
| Диагностика старта плагинов | Lifecycle audit готов; instrumentation не добавлена | Нет |
| Собственный package ID и release signing | Заблокировано Firebase config / keystore | Нет |

## Ближайшие действия

1. Дождаться результата run 42895042462 и проверить compile/artifact.
2. После успешной проверки реализовать action registry и шесть независимых destinations, не меняя штатный layout/insets/blur lifecycle.
3. Не фиксировать default set из шести действий до выбора пользователя; список доступных действий включает Chats, Contacts, Feed, Calls, Settings, Profile, Saved, Archive, Plugins.
4. Решить Firebase config для com.abysside.messenger и собственный release signing.
5. Продолжить функции по приоритету; каждую ошибку, проверку и commit записывать в issue register/changelog.

## Правила

- Не объявлять функцию готовой без подтверждённого кода, CI, проверки APK и, где требуется, device test.
- Baseline build не равен полной сборке Abysside.
- Не переносить чужие Telegram-клиенты, DEX или runtime loaders.
- Не переписывать Git history.
- После каждого значимого шага обновлять STATUS, CHANGELOG, PROJECT_STATE и docs/issues/ISSUES.md.
