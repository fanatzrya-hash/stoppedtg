# Aurelia

Персональный сторонний Telegram-клиент для Android. **Aurelia** — выбранное рабочее название проекта; фирменная иконка и окончательное оформление будут разработаны отдельно.

## Выбранная исходная база

На старте используем [exteraless](https://github.com/exteraless/exteraless) — развиваемый форк NagramX на базе Telegram for Android 13.1.1 с функциями exteraGram и совместимостью с его плагинами.

Официальный исходный репозиторий exteraGram архивирован, поэтому не используем его старую ветку как единственную основу без дополнительной проверки.

## План разработки

1. Закрепить исходную базу и добиться воспроизводимой сборки APK.
2. Проверить установку и запуск APK на реальном Android-устройстве.
3. Оформить Aurelia: название, собственный package ID, иконка и фирменные ресурсы.
4. Составить проверенный список функций AyuGram и переносить их поэтапно.
5. Разработать собственные функции и визуальные изменения интерфейса.
6. Настроить собственную подпись и подготовить релизные сборки.

## Важные условия

- Это неофициальный сторонний клиент; он не связан с Telegram.
- Не добавлять API ID, API hash, Firebase-конфигурации, keystore или пароли в Git.
- Для сборки и распространения использовать собственные Telegram API credentials и собственную подпись APK.
- До распространения сборок сохранить требуемые лицензии, copyright notices и исходный код согласно лицензиям всех используемых компонентов.
- Текущий кандидат exteraless распространяется по GPL-3.0; это нужно учитывать при распространении производной сборки.
- На первом этапе сохраняем исходный package ID `com.exteraless.app`: Firebase-конфигурация upstream привязана к нему. Переход на собственный ID требует отдельной настройки Firebase и проверки push-уведомлений.

## Текущий статус

- [x] Приватный репозиторий создан и доступен для чтения/записи.
- [x] Исходные проекты проверены.
- [x] Добавлен GitHub Actions workflow для сборки APK из закреплённого upstream-коммита.
- [x] Исправлена передача Android SDK path и Telegram API credentials через `local.properties`.
- [x] Добавлено кэширование C/C++-компиляции через ccache.
- [x] Подготовлен `custom/overlay` для собственных изменений поверх upstream.
- [ ] Первая APK-сборка завершена и проверена (компиляция выполняется).
- [x] Базовое название Aurelia подключено через overlay и шаг сборки.
- [ ] Собственная иконка Aurelia подготовлена и подключена.
- [ ] Собственные функции и изменения интерфейса реализованы.
- [ ] APK установлена и проверена на Android-устройстве.

### Initial source audit

The pinned upstream already contains a substantial AyuGram code area (`com.radolyn.ayugram`), including message history/deleted-message storage, ghost-mode state and message-read tracking. These features will be audited and tested before deciding what needs to be ported separately; their presence in source is not yet proof that every feature works.

### Account-capacity audit

The pinned upstream has capacity for 10 account slots (`MAX_ACCOUNT_COUNT = 10`; controller instances are allocated separately with `MAX_INSTANCE_COUNT = 16`). The account UI is inconsistent: `getMaxAccountCount()` reports 3/5 depending on Premium, while `MAX_ACCOUNT_DEFAULT_COUNT` and the account limit sheet both currently use 10. The 3/5 helper is used for explanatory Premium text; account creation paths calculate available slots from the two 10-slot constants. This means the current code does not express one consistent account policy.

Aurelia's intended hard cap is **8 active accounts**, regardless of Premium status. Before enabling it, all add-account entry points, account switching, login slot selection, and limit-sheet text must use the same 8-account policy. The backing arrays can remain larger than the user-facing cap if required for compatibility. The first build is intentionally left unchanged while it completes.

## Автоматическая сборка

Вкладка **Actions** → **Build Android APK** → **Run workflow** запускает сборку. По умолчанию собирается APK для `arm64-v8a`; можно выбрать `universal` для двух ABI. Результат публикуется как артефакт `aurelia-debug-*` на 14 дней.

Перед сборкой workflow накладывает файлы из `custom/overlay/` поверх исходников upstream и заменяет отображаемое имя приложения на `Aurelia`. Исходный код exteraless берётся на закреплённом commit `c83765c4151d50ba514325ddf0a3262769729dc6` и не копируется автоматически в историю этого репозитория. Если заданы GitHub Actions secrets `TELEGRAM_APP_ID` и `TELEGRAM_APP_HASH`, они передаются через `local.properties`; если нет, upstream использует встроенные резервные значения. Для собственного распространения обязательно задать свои API credentials и проверить остальные сторонние ключи/конфигурации.
