Новый чат: прочитай docs/START_HERE.md

# Abysside — عيون الهاوية

Abysside — отдельный Android-клиент на единственной исходной платформе **ExteraGram**.

## Обязательное начало работы

При каждом новом диалоге, даже после очистки истории, сначала прочитать [`docs/START_HERE.md`](docs/START_HERE.md). Затем прочитать `docs/PROJECT.md`, `docs/STATUS.md`, `docs/CHANGELOG.md` и проверить текущую ветку, коммиты и GitHub Actions.

## Репозиторий

- Владелец/репозиторий: `fanatzrya-hash/stoppedtg`
- Рабочая ветка: `abysside/exteragram-base`
- Единственная исходная платформа: [ExteraGram](https://github.com/thebadinteger/exteraGram)
- Target application ID: `com.abysside.messenger` (not yet present in the verified baseline APK; current verified APK still uses `com.exteragram.messenger`).
- Арабское имя приложения: `عيون الهاوية`

## Папки проекта

- `docs/` — требования, правила, состояние, журнал и дорожная карта.
- `docs/issues/` — полный журнал проблем, рисков и проверок.
- `docs/SECURITY_POLICY.md` — политика целостности проекта и карантина запрещённых артефактов.
- `docs/FILE_MAP.md` — карта всех файлов канонической ветки.
- `custom/overlay/` — место для собственных изменений, создаваемых непосредственно под проверенный ExteraGram.
- `custom/` — инструкции по overlay и сборке.
- `.github/workflows/build-android.yml` — контрольная сборка исходной платформы.
- `assets/branding/` — выбранная иконка и фирменные материалы.
- `assets/references/` — оригинальные технические референсы пользователя.

## Текущий статус

В репозитории создан guarded branding patcher и подключён к workflow. Run `42892227821` успешно собрал ARM64 debug APK с названием `عيون الهاوية` и выбранной иконкой. Это пока ExteraGram 12.10.6 baseline с брендингом: package ID остаётся `com.exteragram.messenger`, пользовательские функции Abysside не реализованы, физическая установка не проверена.

## Главные документы

- [Начни здесь](docs/START_HERE.md)
- [Полные требования](docs/PROJECT.md)
- [Текущий статус](docs/STATUS.md)
- [История изменений](docs/CHANGELOG.md)
- [Функции и дорожная карта](docs/features/FEATURES_AND_ROADMAP_2026-11-10.md)
- [Рабочий журнал](docs/WORK_LOG.md)
- [Реестр проблем и ошибок](docs/issues/ISSUES.md)
- [Модель нижней навигации](docs/design/ABYSSIDE_NAVIGATION_MODEL.md)
- [Аудит исходников ExteraGram](docs/UPSTREAM_AUDIT_2026-11-10.md)

## Правило состава проекта

В активной ветке используется только официальный **ExteraGram** как исходная платформа. Не добавлять файлы, каталоги, код, зависимости или workflows других клиентов/форков. Посторонний каталог удалять целиком. При этом сохранять собственные функции и требования Abysside, документацию, выбранный брендинг и проверенные референсы, необходимые для разработки под ExteraGram. Перед изменениями проверять дерево и зависимости. Историю Git не переписывать без отдельного запроса.


## Контроль целостности проекта

Работа ведётся только в `abysside/exteragram-base`. Перед сборкой проверяются ветка, HEAD, полный Git tree, идентичность APK и происхождение артефакта. Посторонние старые ветки и артефакты находятся в карантине и не используются. Подробные правила: [политика безопасности](docs/SECURITY_POLICY.md), [карта файлов](docs/FILE_MAP.md), [журнал проблем](docs/issues/ISSUES.md).
