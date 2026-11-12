# START HERE — обязательная инструкция проекта

> Это постоянная точка входа в проект Abysside. Если история диалога очищена или открыт новый чат, не спрашивай, что это за файлы. Сразу восстанови контекст по этой инструкции и продолжай с актуального состояния репозитория.

## 1. Идентичность проекта

- Продукт: **Abysside**.
- Арабское название: **عيون الهاوية**.
- Единственная исходная платформа: **ExteraGram** — https://github.com/thebadinteger/exteraGram
- Android package: `com.abysside.messenger`.
- Это отдельное приложение со своими данными, устанавливаемое рядом с оригинальным приложением.
- Не подключать и не использовать исходники других Telegram-клиентов.

## 2. Единственный источник проектной памяти

- Репозиторий: `fanatzrya-hash/stoppedtg`.
- Ветка: `abysside/exteragram-base`.
- `docs/PROJECT.md` — полные требования, решения и ограничения.
- `docs/STATUS.md` — фактическое состояние, блокеры и ближайшие действия.
- `docs/CHANGELOG.md` — история изменений и решений.
- `docs/features/` — реестр функций и дорожная карта.
- `docs/UPSTREAM_AUDIT_2026-11-10.md` — проверенные пути исходников, Gradle-модули, package ID, signing и plugin lifecycle.
- `docs/issues/` — отдельный реестр всех проблем, рисков, несоответствий и мелких замечаний.
- `docs/SECURITY_POLICY.md` — обязательные правила идентичности, карантина посторонних артефактов и проверок перед сборкой.
- `docs/FILE_MAP.md` — полный список файлов канонической ветки и назначение каждого файла.
- `docs/design/ABYSSIDE_NAVIGATION_MODEL.md` — архитектура шести настраиваемых icon-only slots; пока это план, не готовая функция.
- `docs/WORK_LOG.md` — пошаговый журнал работы и handoff между диалогами.
- `PROJECT_STATE.md` — краткий handoff для восстановления работы.
- `custom/overlay/` — собственные ресурсы и будущие исходники; сейчас в нём один WebP и README.
- `custom/apply_abysside_patches.py` — существующий guarded-patcher для первого branding layer: Arabic label и launcher icon. Он закреплён за ExteraGram 12.10.6 commit `1ef789d2b3098d35f361988b86286bdfa3299dab`.
- `.github/workflows/build-android.yml` — единственная основная сборка.
- `assets/branding/` и `assets/references/` — изображения, оригиналы и технические референсы.
- `docs/exteragram/` — единый архив всей полезной информации, восстановленной из временных веток: требования, инженерные аудиты, журнал ошибок/сборок, аудиты плагинов и сохранённый визуальный reference asset. Перед удалением временных веток сверять, что нужные материалы уже есть в этой папке.

## 3. Обязательный порядок при каждом новом чате

1. Прочитай этот файл полностью.
2. Прочитай `docs/PROJECT.md`, `docs/STATUS.md`, `docs/CHANGELOG.md`.
3. Проверь HEAD именно ветки `abysside/exteragram-base`.
4. Проверь дерево файлов и последние GitHub Actions runs.
5. Прочитай `docs/SECURITY_POLICY.md` и `docs/FILE_MAP.md`; проверь, что работа ведётся только в канонической ветке.
6. Проверь все остальные remote branches на посторонние деревья. Не собирай и не сливай их.
7. Сверь фактические исходники ExteraGram с текущим overlay, если он уже создан.
8. Продолжай с последнего подтверждённого шага. Не начинай проект заново и не полагайся только на память диалога.

## 4. Жёсткие правила

- Единственная исходная платформа — ExteraGram.
- Не добавляй исходники, зависимости, package paths, workflow или ресурсы других Telegram-клиентов.
- Не объявляй функцию готовой по наличию макета или строки: отдельно отмечай «запланировано», «код написан», «собралось», «APK проверен», «проверено на устройстве».
- Любой код сначала сверяй с актуальным ExteraGram API и Gradle-модулями.
- Все патчи должны быть guarded: проверять ожидаемый исходный фрагмент и останавливать сборку при несовпадении.
- Не делать массовые замены без проверки ссылок.
- Сохранять пользовательские оригиналы фотографий и файлов; производные хранить отдельно, фиксируя происхождение и SHA-256.
- Все идеи, требования, решения, отклонённые варианты, исходники, изображения, ошибки, логи, проверки и сборки записывать в GitHub. Для проблем использовать `docs/issues/ISSUES.md`, для правил ведения реестра — `docs/issues/README.md`.
- После каждого значимого этапа обновлять STATUS и CHANGELOG; устойчивые требования — PROJECT; handoff — PROJECT_STATE.
- Не сохранять секреты, токены, пароли, keystore и приватные ключи в репозитории.
- Не менять узнаваемую структуру интерфейса пользователя ради глобального редизайна.
- В конце каждого ответа сообщать, можно ли продолжать работу или что именно блокирует продолжение.

## 5. Фактический статус на 2026-11-10

Первый branded baseline успешно собран: GitHub Actions run `42892227821`, artifact `abysside-branded-arm64-debug` ID `13798768850`. В APK подтверждены арабское название и выбранная иконка; debug signing использует стандартный Android Debug key. Это не готовый Abysside: package ID остаётся `com.exteragram.messenger`, функциональный overlay не реализован, установка/запуск на устройстве не проверены.

Компилируемая временная база — ExteraGram 12.10.6 commit `1ef789d2b3098d35f361988b86286bdfa3299dab`. Более новый commit 13.1.1 (`de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480`) не компилируется: 721 Java errors. Следующие P1 шаги: решить Firebase app registration для отдельного package ID, подготовить собственный release signing и начать функциональный overlay по одному проверяемому этапу.

## Правило состава проекта

В активной ветке используется только официальный **ExteraGram** как исходная платформа. Не добавлять файлы, каталоги, код, зависимости или workflows других клиентов/форков. Посторонний каталог удалять целиком. При этом сохранять собственные функции и требования Abysside, документацию, выбранный брендинг и проверенные референсы, необходимые для разработки под ExteraGram. Перед изменениями проверять дерево и зависимости. Историю Git не переписывать без отдельного запроса.


## Latest continuation checkpoint — 2026-11-11

- Read docs/PROJECT.md, docs/STATUS.md, docs/CHANGELOG.md, docs/issues/ISSUES.md, docs/WORK_LOG.md, PROJECT_STATE.md, docs/design/ABYSSIDE_NAVIGATION_MODEL.md, assets/references/ASSET_CATALOG.md and plugin audits before continuing.
- Run #264 SUCCESS; APK artifact inspected. Run #265 queued on commit 54e326cd6ad22c80a855f15ed058fa45095d2b37.
- Correct icon selection is row 2, column 4; overlay replacement is committed, build pending.
- Six-slot data model is in overlay and compiled by #264; actual six-page UI/editor/routing remain unfinished.
- CompactNavPlus exact source remains in Library; GitHub copy mismatch is tracked in ASSET-003.


## Recovered project archive — 2026-11-12

- Consolidated the useful requirements, engineering findings, composer/account-security audits, plugin reference findings, historical build/issue records and one recovered image into `docs/exteragram/`.
- The original supplied plugin reference files remain in `assets/references/`; the archive documents how they differ and how to port them safely.
- The recovered image is stored under `docs/exteragram/reference-assets/` and is reference-only, not an active app resource.
- The temporary source branches can be deleted only after the user confirms this archive is sufficient. Do not copy old source overlays or workflows from those branches.

## Integrity checkpoint — 2026-11-12

- Canonical branch: `abysside/exteragram-base`.
- Recursive tree and all text files on the canonical branch were scanned. No blocked legacy identity strings or corresponding file paths were found at the audited revision.
- The default branch and seven other remote branches still contain prohibited legacy paths/files. Treat all of them as untrusted: do not build, merge, cherry-pick, or import from them.
- Branch deletion is not available through the current GitHub integration. Never claim those branches were deleted. A repository administrator must remove the stale refs through GitHub's Branches page after preserving any genuinely required work.
- The previously reported approximately 108 MB artifact is quarantined: its source branch/workflow provenance was not approved for Abysside. It is not a release, not a verified product build, and must not be installed or distributed.
- Before any future APK success notice, verify branch name and HEAD, workflow run commit SHA, Gradle task, Upload APK step, artifact download, APK manifest package ID, and expected product features.
- Every new issue or interruption must be recorded in `docs/issues/ISSUES.md` and `docs/WORK_LOG.md` before continuing implementation.
