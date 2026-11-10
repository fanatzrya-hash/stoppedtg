# Abysside — STATUS

Последнее обновление: 2026-11-10 UTC

## Документация проекта
- [PROJECT.md](PROJECT.md) — создан, commit `45881b15bc9b234c9b963002922c0923bbcdcae9`.
- [STATUS.md](STATUS.md) — создан, commit `1380b7f59c2cd08760fca96f1ddd36cd0efbb936`.
- [CHANGELOG.md](CHANGELOG.md) — создан, commit `84a18dd958b3ebef7190668ed8bb4a38d91416e7`; позднее дополнен точными SHA.
- Handoff-ссылки добавлены в `PROJECT_STATE.md` (commit `035a55d1f1948213ce76d5112d6f52353e65e1b0`) и `README.md` (commit `c20b04986d0cce466132dba9059bda1957e6af7b`).
- Последнее обновление журнала: commit `4ab998f860c5c7b2f9af0cd26c11447dd80dfeda`.
Репозиторий: [fanatzrya-hash/stoppedtg](https://github.com/fanatzrya-hash/stoppedtg)
Ветка: `abysside/exteragram-base`

## Кратко

Проект существует и развивается в текущей ветке на базе закреплённого ExteraGram/exteraless. Не начинать заново. Последняя попытка CI прошла проверку workflow, применение патчей и подготовку окружения, но упала на Java-компиляции трёх ссылок на `R.drawable` в `MainTabsUiHelper.java`. APK для этого коммита не создан.

## Сделано в исходниках (не означает runtime-проверку)

- Настроено отдельное имя приложения `عيون الهاوية` и Application ID `com.abysside.messenger` в workflow.
- В workflow мигрируются package-scoped ресурсы аккаунтов/контактов/shortcuts; companion media bridge остаётся `com.exteraless.app.mediabridge`.
- Добавлена проверка итогового APK через `aapt dump badging` на package ID и арабский label.
- Добавлены отдельные карточки/переходы настроек AyuGram, Extera и Abysside; арабские подписи: `أيوغرام`, `إكستيرا`, `عيون الهاوية`.
- Переведены видимые custom labels Extera и часть AyuGram на арабский в default и ru-RU ресурсах.
- Существуют нативная плавающая навигация `MainTabsUiHelper`, стеклянная поверхность composer, экран управления Abysside, контроллер иконок, стили и вспомогательные эффекты.
- Добавлены быстрые настройки нижней панели (Saved / Archive / Plugins) и связанные preference controls; CI выявила ошибки ресурсов для этих трёх иконок.
- Добавлены начальные действия Hidden Vault: глобальная блокировка, скрыть все аккаунты при условии индивидуального пароля для каждого, показать все аккаунты. Используются upstream `PasscodeHelper` API и `NotificationCenter.mainUserInfoChanged`.
- В guarded patch исправлен лимит видимых слотов аккаунтов до 10; проверить все UI-пути добавления/переключения.
- Добавлены UI-first приоритет загрузки плагинов, dependency-first обход и диагностические тайминги; пятисекундное улучшение ещё не доказано.

## В процессе / требует проверки

- Исправить ошибки ресурсов в `MainTabsUiHelper.java`: текущие компиляторные ошибки:
  - строка 330: `R.drawable.msg_saved`;
  - строка 331: `R.drawable.msg_archive`;
  - строка 332: `R.drawable.msg_plugins`.
  Компилятор сообщает `package R does not exist`. Проверить правильный пакет R/import и наличие ресурсов в pinned upstream. Использовать существующие подтверждённые ресурсы либо корректный импорт `org.telegram.messenger.R`; не подставлять случайные ресурсы.
- После исправления запустить CI, проверить сборку и APK identity assertions.
- Получить APK artifact, изучить manifest/package/label/icon/ABI/signature.
- Проверить точную пользовательскую иконку и адаптивные launcher assets.
- Сверить нижнюю панель с последними пользовательскими изображениями и исходником CompactNavPlus.
- Восстановить и выборочно интегрировать composer-коммиты из исторических веток.
- Довести Hidden Vault: отдельный UX, индивидуальные/общий замки, защита от потери доступа, реальные проверки аутентификации и тестирование account switching.
- Проверить Firebase/FCM для нового package ID: google-services.json унаследован от upstream; простая замена package_name не подтверждает push.
- Сохранить точные оригиналы пользовательского изображения глаза, CompactNavPlus и скриншотов в GitHub; пока attachment binaries остаются в исходном чате.
- Убрать оставшиеся пользовательские строки Aurelia/Exteraless и полностью проверить арабский UI.
- Проверить холодный запуск и тайминги плагинов.
- Настроить стабильную release signing только через защищённые секреты, не коммитить keystore.

## Последняя сборка

- GitHub Actions run: [42856816387](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42856816387)
- Commit: `9376bbde33c971924d2bf6dc9f3fcf70ad2cfb1b`
- Result: **FAILURE**.
- Успешно: checkout upstream, package/Arabic overrides, Python syntax validation, source patch application, установка JDK/Python/SDK/NDK.
- Упало: `:TMessagesProj:compileDebugJavaWithJavac`.
- Причина: три ссылки `R.drawable.msg_saved/msg_archive/msg_plugins` в `MainTabsUiHelper.java` не разрешаются.
- APK identity verification и upload пропущены; artifact для этого запуска отсутствует.
- Не путать с более ранней успешной baseline-сборкой [42844693913](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42844693913) (commit `d0b79fb5846cbaad049000a315098cf7dc21b33c`, ARM64 Debug artifact `aurelia-debug-arm64-v8a`, artifact ID `13778926676`, 105,008,813 bytes). Это старый baseline, он не подтверждает последние изменения и package identity.
- Предыдущий APK `Abysside-13.1.1.apk` (~125 MB, universal, package `com.abysside.messenger`) упоминался в истории предыдущего чата, но файл не найден в текущем Library search. Не считать его текущим CI artifact.

## Следующие шаги (порядок)

1. Исправить R resource references в `MainTabsUiHelper.java`, сверив upstream resource package и imports.
2. Повторно запустить CI; убедиться, что Java compilation проходит.
3. Получить APK, проверить package ID, Arabic app label, icon resources, ABI и certificate.
4. Продолжить аудит нижней панели и composer, сверяя с файлами пользователя.
5. Завершить Hidden Vault с корректными recovery/safety сценариями.
6. Проверить плагины на холодном запуске по логам.
7. После каждого этапа обновлять STATUS и CHANGELOG; PROJECT/PROJECT_STATE обновлять при изменении решений.

## Протокол сессии

В новом чате сначала прочитать `docs/PROJECT.md`, этот файл и `docs/CHANGELOG.md`, затем `PROJECT_STATE.md` и referenced docs. Сообщить пользователю краткий handoff. Каждый значимый этап сохранять в GitHub. В конце каждого ответа указывать, можно ли продолжать работу, или конкретный блокер.


## Новые требования пользователя — 2026-11-10

Полная спецификация: [FEATURES_AND_ROADMAP_2026-11-10.md](features/FEATURES_AND_ROADMAP_2026-11-10.md).

Зафиксированы: маскировка иконки/имени (пример — калькулятор); собственная тема/интерфейс Abysside; журнал приватности; профили плагинов; каталог «Бездна» с рекомендациями из канала пользователя; индивидуальные правила приватности по чатам; регуляторы прозрачности стекла/свечения/цвета обводки; настройка шести кнопок нижней панели, порядка, размера и скрытия при прокрутке. Все восемь направлений пока являются требованиями, не готовыми функциями.

## Последний кодовой коммит и CI

- Commit: 2ceb3c5018cfd748b1d1358e282975917f91b8ca.
- Изменён файл: custom/overlay/TMessagesProj/src/main/java/app/exteraless/appearance/MainTabsUiHelper.java.
- Исправлены R import и три drawable ID по ресурсам закреплённого upstream.
- CI run: [42862500897](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42862500897), статус на момент записи: in progress.
- APK artifact ещё не создан/не подтверждён.
