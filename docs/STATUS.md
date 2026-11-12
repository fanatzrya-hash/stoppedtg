# Abysside — текущий статус

Дата обновления: 2026-11-11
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

### Icon-only navigation API — CI успешно завершён

- Кодовый commit: `98d5ddc5c1043cccef49bac4b6b297991543cbf9`.
- Run `42895042462` (#250) — SUCCESS; job `130105988801`; checkout, guarded patcher, resource guard, JDK/SDK, Gradle ARM64 `assembleArm64Debug` и Upload APK прошли.
- Artifact `abysside-branded-arm64-debug`, ID `13800253215`, ZIP size `150140885` bytes, digest `sha256:c29a183074d6dce03bb8d9ca30f1062eac23dab49958d5b5e6d44729ffade245`, expires `2026-11-17T20:36:55Z`.
- Это подтверждает компиляцию добавленного `GlassTabView.setIconOnly(boolean)` и статических `SAVED`, `ARCHIVE`, `PLUGINS` TabAnimation types. APK этого run отдельно не скачивался/не инспектировался; физическое устройство не тестировалось.
- Важное ограничение: `setIconOnly(true)` пока нигде не вызывается из `MainTabsActivity`; текущая панель визуально/функционально не заменена. Шесть native views по-прежнему используют взаимно исключающие destinations. Не называть панель готовой.
- Intermediate run `42895006190` был отменён concurrency; ошибка double-escaped newline anchor исправлена до corrected run.

## Состояние кода и overlay

- `custom/overlay/` содержит выбранный фирменный WebP и README; Java/Kotlin/XML feature code пока не добавлен. Patcher добавляет только методы/enum API в checkout во время CI.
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
- CompactNavPlus reference сохранён в `assets/references/`; содержит DEX/reflection loader. Использовать только как статический reference, не переносить runtime loader.
- Light Dialog Cards source сохранён в Library и lossless bzip2 archive `assets/references/LightDialogCards_v1_5_1.plugin.bz2`; SHA-256 original `0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5`; Python AST parse successful. Это отдельный диалоговый визуальный reference, не navigation.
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

1. Реализовать отдельный action registry и модель шести настраиваемых destinations, сохраняя штатные layout/insets/blur lifecycle.
2. Проверить полный native routing для Chats, Contacts, Feed, Calls, Settings, Profile, Saved, Archive и Plugins; не угадывать preset из шести действий.
3. Подключить реальный `setIconOnly(true)` только в корректной новой навигационной реализации, а не просто скрыть подписи у взаимоисключающих stock tabs.
4. Отдельно спроектировать нативный renderer карточек диалогов по аудиту Light Dialog Cards.
5. Решить Firebase config для `com.abysside.messenger` и собственный release signing.
6. Продолжить функции по приоритету; каждую ошибку, проверку и commit записывать в issue register/changelog.

## Правила

- Не объявлять функцию готовой без подтверждённого кода, CI, проверки APK и, где требуется, device test.
- Baseline build не равен полной сборке Abysside.
- Не переносить чужие Telegram-клиенты, DEX или runtime loaders.
- Не переписывать Git history.
- После каждого значимого шага обновлять STATUS, CHANGELOG, PROJECT_STATE и docs/issues/ISSUES.md.


## Последнее подтверждённое обновление — 2026-11-11

- Run #264 (`43058516454`) SUCCESS на SHA `d428da4792e194ef67ba54cfed316071f4d63fd5`. Gradle ARM64 assemble и Upload APK завершились успешно.
- Artifact ID `13873900908`, имя `abysside-branded-arm64-debug`, ZIP 150,140,300 bytes, SHA-256 `356beb1d2074b969fc862db0dbae85010f9e52b574bcee425b9a54db88e32ab1`, expiry `2026-11-18T16:38:22Z`. Архив скачан и распакован; APK 256,242,376 bytes, SHA-256 `a0b48eaad7eb4d10e491339f648321b78ef39212fb28bb6ac11b953a2e3076aa`. Установка на устройство не выполнялась.
- Run #264 включает только action/config model; UI/routing ещё отсутствуют. В нём была предыдущая производная иконки и первоначальный icon-only method.
- Commit `54e326cd6ad22c80a855f15ed058fa45095d2b37` заменил иконку на правильный tile (row 2, column 4), поправил `setIconOnly` так, чтобы очищать измеряемый текст, сохранять/восстанавливать подпись и центрировать icon/avatar; исправил default action precedence (Feed wins over Contacts when Feed enabled).
- Run #265 `43061326109` queued на SHA `54e326cd6ad22c80a855f15ed058fa45095d2b37`; ожидается Android compile и artifact upload. Не делать новые commits в custom/** пока run #265 не завершится.
- Light Dialog Cards archive verified: 16,104 bytes, blob SHA `1d93cb6baa43c6598c4e8fdcc384db62fc3812d1`; source SHA `0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5`.
- CompactNavPlus mismatch remains open: Library original is authoritative; current repo copy is an alternate and not byte-identical. Do not use it as exact source.


## Последнее подтверждённое обновление — 2026-11-11

- Run #264 (`43058516454`) SUCCESS на SHA `d428da4792e194ef67ba54cfed316071f4d63fd5`. Gradle ARM64 assemble и Upload APK завершились успешно.
- Artifact ID `13873900908`, имя `abysside-branded-arm64-debug`, ZIP 150,140,300 bytes, SHA-256 `356beb1d2074b969fc862db0dbae85010f9e52b574bcee425b9a54db88e32ab1`, expiry `2026-11-18T16:38:22Z`. APK скачан и распакован; размер 256,242,376 bytes, SHA-256 `a0b48eaad7eb4d10e491339f648321b78ef39212fb28bb6ac11b953a2e3076aa`. Установка на устройство не выполнялась.
- Run #264 включает только action/config model; UI/routing ещё отсутствуют. В нём была предыдущая производная иконки и первоначальный icon-only method.
- Commit `54e326cd6ad22c80a855f15ed058fa45095d2b37` заменил иконку на правильный tile (row 2, column 4), поправил `setIconOnly` так, чтобы очищать измеряемый текст, сохранять/восстанавливать подпись и центрировать icon/avatar; исправил default action precedence (Feed wins over Contacts when Feed enabled).
- Run #265 `43061326109` queued на SHA `54e326cd6ad22c80a855f15ed058fa45095d2b37`; ожидается Android compile и artifact upload. Не делать новые commits в custom/** пока run #265 не завершится.
- Light Dialog Cards archive verified: 16,104 bytes, blob SHA `1d93cb6baa43c6598c4e8fdcc384db62fc3812d1`; source SHA `0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5`.
- CompactNavPlus mismatch remains open: Library original is authoritative; current repo copy is an alternate and not byte-identical. Do not use it as exact source.


## Historical integrity recovery status — 2026-11-12 (superseded)

At the time of this initial audit, stale remote branches remained. The repository owner subsequently removed them. The live verification is recorded in the final section below. The historical quarantine of the unverified approximately 108 MB APK remains in force.

## Current implementation checkpoint

- Confirmed product: Abysside — عيون الهاوية.
- Platform source: official ExteraGram only.
- Target application ID: `com.abysside.messenger`; any APK with a different manifest ID is not a release-ready Abysside package.
- Current CI workflow is a branded baseline build, not proof that the full product or requested features are implemented.
- Next priority: finish repository ref cleanup; then verify the actual manifest/package ID and workflow provenance before feature work or any build-success claim.


## Archive consolidation update — 2026-11-12

- The repository owner switched the default branch to `abysside/exteragram-base` and removed `main`.
- All reviewed project requirements, engineering findings, historical issue/work logs, UI specs, plugin audits, compliance notes and the recovered preview image have been consolidated under `docs/exteragram/`.
- Full historical documents are retained under `docs/exteragram/recovered/`; these are evidence/history only, not current status or approved source code.
- The archive index is `docs/exteragram/README.md`. The active continuation instructions and file map link to it.
- Two temporary source branches remain solely as the original recovery sources. The user may delete them after confirming the archive is sufficient.
- No Android source change, build workflow change or new APK build occurred during this archive operation.


## Live repository verification — 2026-11-12 (supersedes earlier cleanup status)

- GitHub API rechecked after the user's deletion: exactly one remote branch exists, `abysside/exteragram-base`; it is also the repository default branch.
- `main`, `abysside/identity-cleanup` and `abysside/plugin-imports` are no longer present in the branch listing.
- Recursive tree fetched from the live canonical HEAD: 76 entries, not truncated; 51 tracked file paths.
- The recovered project information from the two temporary branches is retained under `docs/exteragram/` (including full historical documents and one reference-only image). Historical copies are not current implementation status.
- The old statements in this document about seven stale branches, two remaining archive branches, or branch deletion being blocked are obsolete and superseded by this live check.
- APK/package status remains unchanged: the verified branded baseline APK uses `com.exteragram.messenger`; target package `com.abysside.messenger` is not yet achieved. No new APK build or device test was performed in this cleanup verification.
- Next work: reconcile any remaining historical documentation drift, then resume implementation from the current verified source/CI state. Do not start a build merely for repository cleanup.

## Актуальная инженерная сверка — 2026-11-12 (заменяет устаревшие checkpoint выше)

- Live HEAD после исправления patcher: `0e45734d782d6250422b9a6f99e9b878fc397e29` (документальные коммиты могут идти поверх него).
- Единственная remote branch: `abysside/exteragram-base`; recursive tree последнего проверенного HEAD: 76 entries, не truncated.
- Фактическое содержимое overlay: выбранная WebP-иконка + `AbyssideNavigationAction.java` + `AbyssideNavigationConfig.java`. Эти Java-классы реально копируются guarded patcher-ом в upstream source.
- Run #264 (`43058516454`) прошёл patcher, Gradle ARM64 `assembleArm64Debug` и artifact upload. Это подтверждает компиляцию action/config model и icon-only API, но не готовый UI, routing или device install.
- Runs #265 (`43061326109`) и #266 (`43061831524`) завершились failure на patcher до Gradle из-за stale SHA-256 для NavigationConfig. Исправлено в commit `0e45734d782d6250422b9a6f99e9b878fc397e29`; run #267 (`43263306114`) запущен и на момент записи выполняется. Не считать исправление проверенным до завершения.
- Следующие приоритеты: (1) подтвердить #267; (2) реализовать/проверить UI и маршрутизацию шести действий, сохранив native ViewPager lifecycle, blur, insets и account switching; (3) отдельно разблокировать package ID `com.abysside.messenger` через Firebase registration/config или обоснованный Firebase-disabled debug вариант; (4) только затем готовить release signing.
- Важно: предыдущие фразы в этом файле, где говорится, что overlay содержит только WebP или что первым шагом остаётся удаление веток, устарели и заменены этой сверкой. Установка на физическом устройстве всё ещё не подтверждена.
