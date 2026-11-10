# Abysside — STATUS

## Важное правило восстановления контекста
При новом/очищенном диалоге первым читать `docs/START_HERE.md`; он объясняет, что это репозиторий проекта Abysside на ExteraGram, где искать требования и как продолжать. Затем сверять PROJECT, STATUS, CHANGELOG, HEAD и CI. Не воспринимать эти папки как случайные файлы и не создавать проект заново.


## Блокирующее расхождение основы — подтверждение пользователя 2026-11-10

- Пользователь подтвердил: Abysside должен быть основан на **ExteraGram**.
- Фактический `.github/workflows/build-android.yml` на проверенном HEAD всё ещё клонирует `exteraless/exteraless` commit `c83765c4151d50ba514325ddf0a3262769729dc6`.
- Поэтому run `42868731335` и artifact `13789790888` — успешная Debug ARM64 сборка текущего exteraless upstream с overlay-патчами, **не сборка на базе ExteraGram**.
- Ранее пробовавшийся ExteraGram commit `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480` отмечен в истории как не собирающийся (сотни Java ошибок); не переключать workflow на него вслепую.
- До следующего APK: найти и проверить актуальный ExteraGram upstream/commit, сделать совместимость overlay и guarded-патчера, обновить workflow на ExteraGram, запустить CI и подтвердить сборку.
- Все предыдущие результаты и файлы сохранить; не выдавать временный upstream за требуемую базу.



Последнее обновление: 2026-11-10 (после проверки artifact 13789790888)

## Источник истины

## Важное уточнение идентичности — 2026-11-10
- Исходная платформа проекта — исключительно ExteraGram.
- Продукт называется исключительно Abysside / عيون الهاوية.
- Обнаружен технический долг: в именах нескольких внутренних Java-классов, патчера и ключах preferences сохранились старые рабочие обозначения. Они не являются названием продукта, но должны быть переименованы после проверки всех ссылок.
- В workflow остаются устаревшие триггеры/имена скриптов и upstream resource keys. Это требует отдельной безопасной миграции.
- В APK предыдущей проверки правильное арабское launcher label было подтверждено CI; сырой поиск обнаружил остаточные строки в ресурсах. Пока не выполнен аудит точного ресурса и места отображения, нельзя утверждать, что все старые подписи удалены из интерфейса.
- Следующая задача по идентичности: инвентаризировать видимые resource strings и все внутренние legacy identifiers; разделить на безопасные к переименованию и требующие миграции. Затем переименовать в Abysside и запустить сборку.

- Репозиторий: https://github.com/fanatzrya-hash/stoppedtg
- Рабочая ветка: `abysside/exteragram-base`
- Code commit checked by combined build: `36b77bad6a90f66ba9748dc7bd7438e301397683`; latest confirmed branch HEAD before this documentation batch: `5a1a7bfcfdd7676bbb93860005030df2d7773368`.
- Перед работой читать `docs/PROJECT.md`, этот файл, `docs/CHANGELOG.md`, `PROJECT_STATE.md`, затем проверять HEAD и Actions.
- После каждого значимого этапа сохранять исходники, идеи, файлы, решение, тесты и CI в GitHub. Не начинать заново.

## Последняя успешная сборка (иконка + перестановка вкладок)

- Run: [42868731335](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335), commit `36b77bad6a90f66ba9748dc7bd7438e301397683` — **SUCCESS**.
- Все шаги CI завершились успешно: checkout pinned upstream, overlay, patch validation/application, Gradle Debug build, APK identity verification, artifact upload.
- Artifact: `abysside-debug-arm64-v8a`, ID `13789790888`, 105,031,694 bytes; expires 2026-11-24 17:59:02 UTC.
- APK is Debug ARM64. Successful CI does not prove physical-device installation, launcher icon rendering or navigation runtime behavior; those tests remain pending.

## Аудит расширения шести кнопок

- Создан [NAVIGATION_ACTIONS_AUDIT.md](NAVIGATION_ACTIONS_AUDIT.md) после повторного чтения `MainTabsUiHelper.java`, `AureliaSettingsActivity.java` и guarded-патча `MainTabsActivity`.
- Зафиксировано важное различие: шесть native-вкладок и три отдельные плавающие кнопки Saved/Archive/Plugins — сейчас это два разных механизма.
- Нельзя просто добавить ID быстрых действий в `nav_tab_order`: текущий код трактует значения как индексы массива из шести native-вкладок (0..5).
- Для объединения нужен общий стабильный ID действия, native item factory/dispatcher в `MainTabsActivity`, миграция старой настройки, устранение дубликатов быстрых кнопок и тестирование back stack/account/folder semantics.
- Выбор произвольных действий и индивидуальный размер кнопок пока НЕ реализованы; аудит — подготовительный этап, не готовая функция.

## Проверка скачанного APK и точной иконки

- Artifact `13789790888` скачан из GitHub Actions и проверен локально.
- Архив: 105,031,694 bytes; SHA-256 `5fc4ec57ca1b9b0cc01cbbda2684bf0499c0a090e5fb0c6c3e43e8b8438c474b` — совпадает с digest GitHub.
- APK внутри: `exteraless-v13.1.1(1261)-debug.apk`, 112,911,794 bytes; SHA-256 `7a77c8669556e3c5d4ee3824e732274442076b07af591736f6ea61c2c5126975`.
- В APK присутствует только `lib/arm64-v8a/`; это ARM64 Debug, не универсальная и не Release-сборка.
- Извлечённый `res/drawable-nodpi-v4/abysside_obsidian_eye.webp` имеет SHA-256 `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`, то есть полностью совпадает с выбранной иконкой в исходниках.
- Проверка подтверждает включение выбранного файла в APK, но не визуальный результат adaptive icon на устройстве.
- Binary manifest не был независимо декодирован; package/version подтверждаются успешными workflow assertions и предыдущей locale-проверкой.
- Сырой поиск строк в APK всё ещё находит `Nagram X` в некоторых встроенных localized/channel-related строках. Это не доказывает ошибку launcher label; нужна отдельная точечная проверка реально отображаемых строк.
- Физическая установка, запуск, вид иконки и поведение навигации на устройстве остаются НЕ ПРОВЕРЕНЫ.
- Полный протокол и хеши: [BUILD_ARTIFACT_13789790888.md](../assets/references/BUILD_ARTIFACT_13789790888.md).

## Предыдущая успешная сборка и проверка арабского имени

- Run: [42865984996](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42865984996), commit `42dedce4848bfe3d95fe54c1365fc10d0cd2f4fd`.
- Result: **SUCCESS**, Gradle build `BUILD SUCCESSFUL in 7m 46s`, APK identity assertions and upload passed.
- Artifact: `abysside-debug-arm64-v8a`, ID `13786953985`, 105,025,296 bytes; expires 2026-11-24 17:43 UTC.
- Artifact ZIP SHA-256: `b1e42d3d762bbe75b12a1c1aa80360ff2477fb603e2e02122db90e030b4993b8`.
- APK package `com.abysside.messenger`, versionCode 1261, versionName 13.1.1.
- Verified all launcher labels from `aapt dump badging`: default, Arabic, German, Spanish, Farsi, Indonesian, Italian, Japanese, Korean, Dutch, Polish, Portuguese, Russian, Turkish, Ukrainian, Vietnamese, Chinese and regional variants all equal `عيون الهاوية`. No `Nagram X` remained.
- This is Debug ARM64, not release. No device installation/runtime test yet.

## Current implementation in progress

### Exact selected launcher icon
- Recovered explicit selection: second row, third column in `1000053938(2).png`, Library ID `file_0000000069b481f4bb756531402eb2fc`.
- Replaced `custom/overlay/TMessagesProj/src/main/res/drawable-nodpi/abysside_obsidian_eye.webp` with a 512×512 derivative of that exact tile (source crop x=630..935, y=330..615, padded to square).
- Resource SHA-256: `851850ba409787b939fcf29c4d9bf46448b7d751283ac54b542f3a0ba1815953`; 10,286 bytes.
- Adaptive foreground XML references this resource.
- Commit: `36b77bad6a90f66ba9748dc7bd7438e301397683`.
- CI run [42868731335](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42868731335) succeeded. Inspect the uploaded APK's launcher icon/resources and test tab ordering on a device before claiming runtime verification.
- Separate cracked-obsidian PNG is a different asset and remains in Library; do not substitute it for the selected grid tile.

### Six-button navigation
- Added persistent six-slot order preference and validation to `MainTabsUiHelper.java`.
- Updated the guarded patch to map saved order onto the six existing native tabs (Chats, Feed, Contacts, Settings, Calls, Profile).
- Added Arabic settings row `ترتيب أزرار التنقل` and an up/down reorder dialog with save/reset.
- Commits: helper `622c05a3f698a4fab7e8a474cae3503bffa014ef`; settings `0787dc39ffced8e9d4f32964e547df9c06944b77`; upstream wiring `147dc62e7ff3d690f2fffa74f8a5b10a3feb2b1f`; row view-type fix `bd23697d8b00fff888be21f50bf8497cc2567519`.
- All are included in current run `42868731335`.
- This is the first stage: reordering the six existing tabs. Arbitrary selection from a larger action pool and per-button size control are not yet implemented.
- Existing hide-on-scroll threshold behavior was previously added to the scroll listener; device behavior still needs verification.

## Recovered project assets and historical outputs

- Exact CompactNavPlus Python plugin source (822 lines, 82,583 bytes, SHA-256 `8d33b5c953d614ff5809d69c36d0942b3c531f80dab23b4952dfd543e184c82c`) is committed at `assets/references/CompactNavPlus_Standalone_1.0.7.plugin`, commit `7190fb757de7a90c6f00f8068cb623fd930a8084`.
- Five older glass-navigation source ZIPs remain preserved in Library and are catalogued in `assets/references/LEGACY_PANEL_ARCHIVES.md`. They use seven actions and old unverified integration patches; current target is six configurable buttons. Do not apply them blindly.
- Previous APKs `Abysside-13.1.1.apk` and `Abysside-13.1.1-Arabic.apk` were recovered in Library. Their sizes, SHA-256 and different signing certificate fingerprints are documented in `assets/references/PRIOR_APK_ARTIFACTS.md`. Binaries remain in Library, not committed to GitHub.
- The older APKs are signed with different certificates; do not assume they can update one another in place.
- Current native navigation helper already had a floating capsule and three quick actions (Saved/Archive/Plugins); no full six-action editor yet.
- Existing composer `AureliaChatSurface.java` and old composer branch are retained; current branch already contains the history, so do not cherry-pick blindly.
- Upstream passcode APIs provide per-account passcodes, hide flags, panic code and app-wide passcode. Abysside `AbyssideHiddenVaultActivity` is currently only a titled wrapper; `hideAllAccounts()` requires passcode on every active account. See `docs/SECURITY_AND_VAULT_AUDIT.md`. The mechanism uses salted SHA-256 in SharedPreferences and does not encrypt account data/cache at rest. A bespoke Vault UX and device tests remain incomplete.

## Plugin startup audit

- Confirmed Python engine startup and plugin loads run on a single-thread executor; enabled plugins are loaded synchronously one-by-one after asynchronous engine startup. This explains why the normal UI can appear before all plugin effects are applied.
- Existing Abysside patch already sorts UI/native plugins first with dependency ordering and records per-plugin and total startup timings. This is prioritization/diagnostics, not parallel loading or a proven 5-second fix.
- Do not parallelize Python plugin imports; interpreter and hook registration are serialized. Need device cold-start logs to identify the actual slow plugins. Full audit: `docs/PLUGIN_STARTUP_AUDIT.md`.

## Documentation and asset-preservation protocol

- GitHub is the canonical project handoff and durable working record. At each meaningful step, update `docs/STATUS.md`, append `docs/CHANGELOG.md`, and update `PROJECT_STATE.md`; update `docs/PROJECT.md` when a requirement or architecture decision changes.
- Every user-supplied project photo, screenshot, icon, archive, source file, APK, generated asset and derived file must receive an inventory entry with exact filename, Library/attachment ID when available, byte size/dimensions, SHA-256 when bytes are accessible, purpose, source/derived relationship, GitHub path or explicit reason it remains in Library, and verification status. Never silently replace an original with a derivative.
- Preserve original uploads unchanged in Library; commit project-relevant source/reference files and derived implementation assets to the appropriate GitHub folder when licensing/size/secrets permit. For large binaries or private originals, retain in Library and record immutable identifiers/hashes in the inventory.
- For each meaningful implementation step, record timestamp, exact paths changed, behavior, commit SHA, CI run/artifact, tests and known limitations. Do not claim background work or runtime validation that did not happen.
- Before every new session, read `README.md`, `docs/PROJECT.md`, `docs/STATUS.md`, `docs/CHANGELOG.md`, `PROJECT_STATE.md`, asset inventories and relevant audit documents, then inspect current branch HEAD and Actions.

## Next actions

1. Провести точечный аудит оставшихся `Nagram X` строк в APK resources и определить, какие из них реально видимы пользователю.
2. Установить ARM64 Debug APK на физическое устройство и проверить запуск, adaptive icon, порядок вкладок, сохранение настроек и реальные переходы.
3. Реализовать смешанную модель шести слотов по плану `NAVIGATION_ACTIONS_AUDIT.md`: IDs действий, миграция старого порядка, выбор действий, размер и защита от дубликатов.
4. Отдельно проверить hide-on-scroll и продолжить арабский Hidden Vault на существующих upstream API.
4. Продолжить отдельный арабский Hidden Vault поверх проверенных upstream passcode API; не заявлять шифрование локальных данных.
5. Complete Hidden Vault, per-account locks, global lock and recovery.
6. Reconcile composer, three separate settings sections, theme controls and plugin profiles.
7. Measure cold-start plugin delay; no claim of a five-second fix until measured on device.

## Non-negotiable project rules

- Entire visible UI and product copy must be Arabic.
- Preserve Telegram/ExteraGram structure and the user's dark glass / silver-blue iridescent style; no wholesale redesign.
- Keep all ideas, uploaded references, code changes, commits, builds, test results and blockers in GitHub.
- A successful build is not device/runtime verification; Debug is not Release.
- Do not commit secrets, signing keys or private Firebase credentials.
- End every user-facing message with an explicit status: can continue, or exact blocker. A running build does not prevent independent safe work.


## Аудит названий и восстановление после очистки чата — 2026-11-10

- Добавлена обязательная точка входа `docs/START_HERE.md`: при каждом новом/очищенном диалоге первым читать её, затем PROJECT/STATUS/CHANGELOG, проверять HEAD и CI.
- Создан `docs/IDENTITY_AUDIT.md` с инвентарём NagramX/Nagram X, Aurelia, exteraless, старых веток и workflow, плюс безопасным планом очистки.
- Единственный продукт — Abysside / `عيون الهاوية`; единственная допустимая исходная платформа — ExteraGram.
- Основной workflow `build-android.yml` пока клонирует `exteraless/exteraless`; это реальный блокер соответствия, не просто текстовое упоминание.
- Отдельный `build-exteragram-base.yml` клонирует ExteraGram commit `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480`, но не применяет overlay и исторически давал сотни Java ошибок. Успешная ExteraGram-сборка Abysside не подтверждена.
- `NagramX` — технический resource key; прежний APK scan обнаруживал старые `Nagram X` строки в localized/channel-related ресурсах. Требуется точечная проверка реального UI, не только launcher label.
- `Aurelia` — историческое внутреннее кодовое имя. Старый UI spec помечен архивным; путь patcher оставлен неизменным по требованию пользователя. Классы и ресурсы пока не переименовывались, чтобы не сломать ссылки.
- Следующий этап: проверить актуальный ExteraGram upstream, адаптировать overlay/patcher, перевести основной workflow; затем провести resource audit и безопасное переименование внутренних символов.


### Уточнение точности handoff — 2026-11-10
- Исправлено неверное обобщение: не весь текущий overlay можно считать ExteraGram-based. Часть наработок была создана на несовпадающем upstream и требует портирования.
- В README явно указано, что успешные runs `42865984996` и `42868731335` были собраны с `exteraless/exteraless`, поэтому они не подтверждают ExteraGram-сборку.
- `custom/README.md` переписан по фактическому дереву overlay; старые имена и namespace не маскируются под уже переименованные.


### Уточнение Nagram X / Nagram API — 2026-11-10
- В overlay найдено явное user-visible значение `XChannel = Nagram X Channel` в `strings_nax.xml`.
- В исходном `NekoAboutActivity` старого upstream экран About содержит переходы на `@NagramX`, `@nagram_channel`, `@NagramTips`, Crowdin `NagramX` и GitHub `risin42/NagramX`. Это не ресурсы Abysside; удалить/заменить при переносе About на ExteraGram, не оставлять чужие ссылки.
- В `AureliaSettingsActivity.java` есть compile-time import `xyz.nextalone.nagram.NaConfig`, используемый для deleted messages, edit history и regex filters. При портировании заменить на ExteraGram/AyuGram config API, сохранив функции.
- Эти кодовые изменения пока не внесены: текущая основа build workflow уже признана неверной, поэтому сначала портировать соответствующие экраны/настройки на настоящий ExteraGram, а не чинить старый upstream.
