# Abysside — handoff проекта

**Новый чат или очищенная история: первым делом полностью прочитать `docs/START_HERE.md`.**

## Постоянные координаты

- Репозиторий: `fanatzrya-hash/stoppedtg`
- Ветка: `abysside/exteragram-base`
- Продукт: Abysside
- Арабское имя: `عيون الهاوية`
- Единственная исходная платформа: ExteraGram — https://github.com/thebadinteger/exteraGram
- Package ID: `com.abysside.messenger` (перепроверить при сборке).

## Порядок старта

1. Прочитать `docs/START_HERE.md`.
2. Прочитать `docs/PROJECT.md`, `docs/STATUS.md`, `docs/CHANGELOG.md`.
3. Проверить HEAD ветки, последние commits и GitHub Actions.
4. Проверить актуальное дерево исходников ExteraGram и Gradle task.
5. Прочитать `docs/issues/README.md` и `docs/issues/ISSUES.md`; сверить открытые проблемы.
6. Продолжать с последнего подтверждённого состояния.

## Требования пользователя

- Сохранять текущую структуру интерфейса; не делать глобальный редизайн.
- Стиль: тёмная основа, стеклянные/прозрачные поверхности, серебристо-голубые детали, мягкие переливы.
- Добавлять новые интегрированные детали сверху и снизу, не просто усиливать существующее мерцание.
- Нижняя панель: шесть настраиваемых кнопок только с иконками.
- Поле ввода: стеклянная капсула, четыре управляющих элемента около 44dp, reply/edit внутри.
- Отдельный раздел настроек Abysside; штатные настройки ExteraGram остаются частью платформы и не смешиваются с собственными настройками.
- Скрытие одного/всех аккаунтов, индивидуальные блокировки, общий замок, Hidden Vault, безопасное восстановление, цель — до десяти аккаунтов.
- Ghost Mode: контроль прочтения, online, typing и просмотров историй.
- Сохранение удалённых сообщений и истории редактирования — только если поддерживается проверенными API.
- Плагины: замер загрузки, оптимизация старта, безопасный режим и профили без молчаливого пропуска плагинов.
- Пользовательский интерфейс преимущественно на арабском.
- Сохранить выбранную иконку: второй ряд, третья колонка исходной сетки.

## Состояние активного дерева

Активная ветка очищена до чистой основы ExteraGram, документов и пользовательских референсов. Старые несовместимые исходники, patcher и дополнительные workflows удалены. Сохранены изображения брендинга и оригинальный референс панели.

Текущий `.github/workflows/build-android.yml` закреплён за компилируемым ExteraGram 12.10.6 и вызывает `custom/apply_abysside_patches.py`. Первый patcher меняет только launcher label/icon; функции Abysside и отдельный package ID ещё не реализованы. Это не готовый Abysside APK; CI-проверка нового patcher пока не подтверждена.

## Правила постоянной памяти

Все идеи, уточнения, решения, изображения, исходники, изменения, ошибки, логи, проверки и сборки записывать в соответствующие папки GitHub. Не заявлять о сохранении до подтверждённого commit. Оригиналы не перезаписывать производными. Не хранить секреты.

## Завершение каждого ответа

В конце каждого сообщения указывать:
- **Можно продолжать работу**; или
- **Пока нельзя продолжать изменения: [точная причина]**.

## Строгое правило состава репозитория (2026-11-10)

- Единственная исходная платформа проекта — **ExteraGram** (официальный upstream: https://github.com/thebadinteger/exteraGram).
- Не добавлять и не сохранять в активном дереве код, каталоги, ресурсы, workflows, зависимости или инструкции от других Telegram-клиентов/форков.
- Если целый каталог относится к постороннему клиенту или форку — удалять каталог целиком; если отдельный файл — удалять файл.
- Сохранять все собственные требования Abysside, идеи пользователя, выбранный брендинг, актуальные референсы и журнал решений, если они нужны для разработки именно под ExteraGram.
- Перед каждым коммитом проверять полное дерево ветки, названия путей, содержимое текстовых файлов, зависимости и workflow на посторонние источники. Не путать упоминание официального ExteraGram с запрещёнными посторонними проектами.
- Историю Git-коммитов не переписывать без отдельного запроса; очистка относится к активному дереву ветки.

Подробный upstream audit: `docs/UPSTREAM_AUDIT_2026-11-10.md`.

Последняя проверка дерева: 2026-11-10. В полном дереве активной ветки не найдено каталогов или файлов исходников других клиентов. В текстовых документах обнаружены и исправлены устаревшие упоминания посторонних названий и удалённых ресурсов. В overlay пока нет Java/Kotlin-кода Abysside: сохранены только структура-заготовка и один фирменный WebP-ресурс. Функциональный код ещё предстоит реализовать и проверить.

## Последняя техническая проверка (2026-11-10)

- Более новый официальный upstream commit `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480` (13.1.1) не компилируется: run `42885319247` завершился failure с 721 Java errors в 17 файлах. См. ISSUE-0013.
- Временная компилируемая база: официальный ExteraGram commit `1ef789d2b3098d35f361988b86286bdfa3299dab` (12.10.6), успешно собран run `42888629423`; все 9 основных шагов прошли, artifact `exteragram-arm64-baseline` ID `13798296287` загружен (150,130,503 bytes; SHA-256 `4bda9e8baaf23c3e50e38a3dc4d4d70f3d4354e1d6daa2a3e09f5fc252117835`).
- Это только ExteraGram baseline: overlay Abysside не применяется, package ID остаётся `com.exteragram.messenger`, APK не проверен через aapt/apkanalyzer и не тестировался на устройстве.
- Открыты риски signing config и отсутствующего patcher/overlay integration. См. `docs/UPSTREAM_AUDIT_2026-11-10.md` и `docs/issues/ISSUES.md`.
- Следующий этап: проверить состав baseline APK и провести API/source audit версии 12.10.6; затем создать guarded patcher и подключить только проверенные изменения Abysside.

- Дополнительный аудит CompactNavPlus reference: найден встроенный DEX/runtime loader; использовать только как статический источник поведения, не переносить DEX.

## Журнал проблем и последний подтверждённый прогресс

- Постоянный журнал: `docs/issues/README.md` и `docs/issues/ISSUES.md` (22 зарегистрированные проблемы/риска).
- ISSUE-0013 обновлена с P0 до P1 после успешной контрольной сборки 12.10.6; проблема 13.1.1 остаётся зафиксирована.
- Последняя документационная синхронизация: реестр commit `25a98b8eea7d3ff268194389db813ac3961fa6ae`; STATUS `2b7e5dbec1be4c4c77966166b3be946c7551874e`; CHANGELOG `88af3014a477a2e26fec26f2966c2c49393e8fda`.

## Последняя работа с patcher (2026-11-10)

- `custom/apply_abysside_patches.py` создан: commit `e213e6b4fbe56c673478de3346cd75bc96d1ed52`; hardening debug signing: `a20e736a988f18fd2603881ece6e74d45ecf5cfb`.
- Workflow integration: `b3fb3e62d3a523c09bb4f511a06c0a6e44185b34`; patcher runs before Gradle and `custom/**` is included in push paths.
- Upstream source audit correction: `c9cd9178b491b76a8b492dc1f9dca9b023659ed9`.
- Issue register: 23 records; latest update commit `27727a09999dd1d0562cb2ab1a80777cd2da8bb0`.
- Run `42892227821` is active: checkout, pinned-source check, branding patcher, resource guard, JDK and SDK steps passed; Gradle build is still running. No artifact from this run is confirmed yet.
- Additional blocker: upstream Firebase/Google Services config has no client for `com.abysside.messenger`; see ISSUE-0024. Do not change applicationId until separate Firebase config is available or a Firebase-disabled debug build is explicitly chosen and validated.

- Navigation audit expanded: six `GlassTabView` instances are not six independent visible destinations; Contacts/Feed and Calls/Settings are mutually exclusive, and the custom six-slot design needs an action registry. See `docs/UPSTREAM_AUDIT_2026-11-10.md` and ISSUE-0011.
- Latest issue register commit: `a9c657bf1747007ee4ea71b84c06da428db1bb14`; latest upstream audit commit: `ccb5a951b8d00c89d07e9cd2c2ba491ce45e10fb`.

- Plugin startup audit updated: lifecycle runs through `pluginsQueue`; 5000ms is a delayed update check, not proven plugin-load delay. ISSUE-0012 now specifies monotonic profiling markers and cold-start matrix. Latest issue register commit: `cc4ae793976e140ee79a48175b4704993a779b2f`.

- Six-slot navigation architecture plan: `docs/design/ABYSSIDE_NAVIGATION_MODEL.md` (commit `c65766dd9689e632e359f663cd99e0a1c241f29b`); implementation not started. It defines nine candidate actions for six configurable slots and a separate action registry/selected-state model.

## Branded baseline artifact verification (2026-11-10)

- Run `42892227821` completed successfully; artifact `abysside-branded-arm64-debug` ID `13798768850`.
- APK SHA-256 `3a33c32a7e9ede28c41d71349fc286a8085c2a3ef68b809036d768e95bc77757`, 256225992 bytes; ZIP SHA-256 `7f31c7907351541515e6dcf8f18fee56d0ddd57b77182458b60320f525479326`.
- APK manifest package remains `com.exteragram.messenger`; Arabic app label and selected icon verified inside resources. APK uses standard Android Debug signing cert; no device install/launch test.
- This proves the first branding patcher and baseline build work, not the full Abysside feature set. Next P1 blockers: separate package/Firebase registration, own release signing, and functional overlay.
- Latest issue register commit: `bf95a81c59561c591dbea22a0f9faac47e2cbd2b`.