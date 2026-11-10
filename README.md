Новый чат: прочитай docs/START_HERE.md

# Abysside — عيون الهاوية

Abysside — отдельный Android-клиент на единственной исходной платформе **ExteraGram**.

## Обязательное начало работы

При каждом новом диалоге, даже после очистки истории, сначала прочитать [`docs/START_HERE.md`](docs/START_HERE.md). Затем прочитать `docs/PROJECT.md`, `docs/STATUS.md`, `docs/CHANGELOG.md` и проверить текущую ветку, коммиты и GitHub Actions.

## Репозиторий

- Владелец/репозиторий: `fanatzrya-hash/stoppedtg`
- Рабочая ветка: `abysside/exteragram-base`
- Единственная исходная платформа: [ExteraGram](https://github.com/thebadinteger/exteraGram)
- Application ID: `com.abysside.messenger`
- Арабское имя приложения: `عيون الهاوية`

## Папки проекта

- `docs/` — требования, правила, состояние, журнал и дорожная карта.
- `custom/overlay/` — место для собственных изменений, создаваемых непосредственно под проверенный ExteraGram.
- `custom/` — инструкции по overlay и сборке.
- `.github/workflows/build-android.yml` — контрольная сборка исходной платформы.
- `assets/branding/` — выбранная иконка и фирменные материалы.
- `assets/references/` — оригинальные технические референсы пользователя.

## Текущий статус

Сейчас репозиторий очищается до чистой основы ExteraGram и проектных требований. Старые несовместимые исходники не используются. Контрольная сборка собирает только ExteraGram baseline; это ещё не готовый Abysside APK и не реализация пользовательских функций.

## Главные документы

- [Начни здесь](docs/START_HERE.md)
- [Полные требования](docs/PROJECT.md)
- [Текущий статус](docs/STATUS.md)
- [История изменений](docs/CHANGELOG.md)
- [Функции и дорожная карта](docs/features/FEATURES_AND_ROADMAP_2026-11-10.md)
