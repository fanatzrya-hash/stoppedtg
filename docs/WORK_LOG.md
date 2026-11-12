# Abysside — рабочий журнал

Этот журнал дополняет CHANGELOG: здесь фиксируются конкретные действия, проверки, промежуточные результаты и следующие шаги. Записи не удалять; добавлять новые разделы по датам.

## 2026-11-10 — Полная повторная сверка репозитория и исходников

### Состояние ветки до аудита

- Repository: fanatzrya-hash/stoppedtg
- Branch: abysside/exteragram-base
- Начальный commit tree: 47117e6175da3f33da697d5cbdeb1b6e38230384
- Рабочая схема: конфигурация и overlay Abysside хранятся в этом репозитории; workflow отдельно скачивает закреплённый официальный ExteraGram.

### Очистка и проверка состава

1. Проверено recursive Git tree активной ветки.
2. Удалён один лишний брендовый бинарный ресурс, не относящийся к Abysside; фирменный WebP Abysside оставлен.
3. Исправлены устаревшие записи в PROJECT_STATE.md, README.md, docs/PROJECT.md, docs/STATUS.md, docs/CHANGELOG.md и docs/features/FEATURES_AND_ROADMAP_2026-11-10.md.
4. Убраны посторонние названия из требований и описаний настроек; штатная платформа обозначается как ExteraGram, собственный слой — Abysside.
5. Повторно проверено текущее дерево: 39 entries, truncated=false. В активной ветке нет исходников или каталогов других Telegram-клиентов.
6. Проверены все 22 текстовых файла активного дерева, включая workflow и plugin reference; совпадений по запрещённым названиям/путям нет.
7. Проверены содержимое пяти архивов старой панели и их извлечённые текстовые файлы; совпадений по запрещённым названиям нет.
8. ISSUE-0001, ISSUE-0002 и ISSUE-0005 закрыты после повторной проверки.

### Журнал проблем

- Создан каталог docs/issues/.
- Созданы правила ведения реестра в docs/issues/README.md.
- Создан docs/issues/ISSUES.md.
- По итогам аудита зарегистрированы ISSUE-0001…ISSUE-0021. Открытые проблемы и риски остаются в реестре; не закрывать их без повторной проверки.
- Все новые ошибки и даже мелкие несоответствия добавлять с постоянным ID, приоритетом, доказательством, решением и commit SHA.

### Upstream ExteraGram

- Проверен официальный репозиторий thebadinteger/exteraGram.
- Новый commit de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480 (13.1.1 beta) совпадал с upstream main на момент аудита.
- Проверены Gradle modules, MainTabsActivity, MainTabsLayout, MainTabsUiHelper, plugin lifecycle, APP_PACKAGE и signing config.
- Обнаружено: APP_PACKAGE исходной платформы равен com.exteragram.messenger; отдельный package ID Abysside не внедрён.
- Обнаружено: upstream содержит общий signing keystore и открытые signing values; не копировать их в проект и не использовать для релизной подписи Abysside.
- В MainTabsActivity есть шесть визуальных GlassTabView, но только 3/4 страницы ViewPager; это не шесть независимых action slots.
- Plugin lifecycle проходит через ExteraConfig.init → PluginsController.init → PythonPluginsEngine.init/loadPlugins. Причину задержки первого кадра нельзя утверждать без профилировочных замеров.

### Сборки

- Run 42885319247 на commit de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480 завершился failure.
- Job 130072138901: 721 Java errors в 17 файлах; самые крупные группы — FormattedTranslation.java (410), ApiController.java (204), PluginAnalyzer.java (27), ReplaceIconBottomSheet.java (22).
- Найдены невалидные decompiler placeholders вида ?? r18 и некорректные выражения; APK не создан.
- Предыдущий официальный commit 1ef789d2b3098d35f361988b86286bdfa3299dab (12.10.6) проверяется как диагностический fallback, не как утверждённая новая база.
- Run 42888338477 остановился до Gradle из-за строгого guard для AnalyticsInfo (в старом commit дубликат отсутствует).
- Guard исправлен в commit 54c3160d8bf405f0909eaf939cb9d18536bbc79a: 0 совпадений допустимо, 1 удаляется, более 1 вызывает ошибку; базовая строка проверяется.
- Повторный run 42888629423 запущен; на момент последней записи выполняется Gradle build. APK и результат пока не подтверждены.

### Архивы и референсы панели

- В Library найдены и извлечены пять архивов: abysside_glass_panel_source.zip, abysside_exteragram_integration.zip, abysside_exteragram_panel_refined.zip, abysside_exteragram_panel_refined_v2.zip, abysside_exteragram_panel_v3.zip.
- Все пять оригиналов оставлены в Library; file IDs, размеры и SHA-256 зафиксированы в assets/references/LEGACY_PANEL_ARCHIVES.md.
- Архивы содержат несколько поколений AbyssideGlassNavigationView.java, MainTabsActivity.patch и поясняющие документы.
- V3 source использует Path без import android.graphics.Path.
- MainTabsActivity.patch содержит некорректные @@ hunk markers; git apply --check возвращает "patch with only garbage at line 4".
- Интеграционные заметки правильно отмечают необходимость синхронизации visibility/alpha/clickability, blur host bounds, wrapper height, bottom inset, FAB/bulletin offsets и selected action.
- Историческая панель содержит семь действий, тогда как актуальная дорожная карта требует шесть configurable icon-only slots. Не копировать старую версию напрямую.
- В assets/references/LEGACY_PANEL_ARCHIVES.md исправлено ложное утверждение, что панель уже есть в активном коде: Java/Kotlin реализации в overlay нет.

### Изображения и пользовательские материалы

- Выбранная сетка иконок 1000053938(2).png имеет JPEG/JFIF сигнатуру, несмотря на расширение .png; оригинал в Library не изменён.
- Производный ресурс custom/overlay/.../abysside_obsidian_eye.webp сохранён.
- Найдено расхождение в документации по выбранной плитке (второй ряд, третья или четвёртая колонка). Производную не менять до подтверждения.
- Скриншоты домашнего экрана и крупные APK остаются в Library; не добавлять в Git нерелевантные личные изображения или большие APK. Их метаданные и проектное назначение фиксировать отдельно.
- UI-фото 1000053891.jpg проверено как исторический визуальный референс, не live screenshot.

### Текущее дерево и handoff

- Полное дерево: 39 entries, truncated=false.
- Ветка остаётся ExteraGram-only по исходной платформе; приложение не содержит полного исходного Android дерева — workflow скачивает upstream отдельно.
- custom/overlay пока содержит только README/.gitkeep и фирменный WebP, функциональная реализация Abysside отсутствует.
- Рабочий patcher Abysside отсутствует; создать его только после выбора компилируемого upstream commit и точной проверки patch anchors.
- Последний проверенный head на момент записи: 1f5b8f35820effef6644f815a2bef148f5130073.

## Следующие шаги

1. Получить результат run 42888629423 и полный log.
2. Если fallback compile succeeds, проверить version/features/Gradle tasks/package/signing и только затем решить, подходит ли он как временная база.
3. Если fallback compile fails, сравнить его ошибки с 13.1.1 и определить официальный компилируемый commit/способ восстановления source.
4. Создать guarded patcher Abysside и добавить overlay application step в workflow.
5. Реализовать branding/package ID/signing безопасно, затем bottom navigation как шесть configurable slots.
6. Профилировать plugin startup с измерением first frame и этапов Python engine.
7. Реализовать account hide/lock после проверки хранения данных и security model.
8. После каждого шага обновлять docs/issues/ISSUES.md, docs/STATUS.md, docs/CHANGELOG.md и этот журнал.

### Дополнение — аудит CompactNavPlus reference

- В 822 строках plugin reference найден base64 DEX payload, reflection/dynamic proxy и runtime module patching.
- Файл остаётся только статическим источником поведения: Saved, Archive, Plugins и search controls.
- DEX payload и runtime loader запрещено переносить; нужные действия переписывать нативно в Abysside.

### Результат fallback CI

- Run 42888629423 завершился success на официальном commit 1ef789d2b3098d35f361988b86286bdfa3299dab (ExteraGram 12.10.6).
- Build step и upload artifact прошли.
- Artifact exteragram-arm64-baseline, ID 13798296287, размер 150,130,503 bytes, срок хранения до 2026-11-17 19:58 UTC.
- Это чистая baseline сборка, package ID com.exteragram.messenger, без overlay Abysside; не финальный APK.
- ISSUE-0014 закрыта. ISSUE-0013 остаётся открытой для восстановления/обновления до более нового upstream.


## 2026-11-11 — Corrected CI status, reference archive and second plugin audit

- Проверено полное дерево ветки `abysside/exteragram-base` через recursive Git tree: 43 entries, `truncated=false`. В active tree нет чужих клиентских каталогов; структура содержит только ExteraGram build config, Abysside docs/assets/overlay.
- HEAD до этой синхронизации: `44839ff13c8863dcf3b0a9ab3df79ef685df5bd5`.
- Run `42895042462` (#250) был ошибочно записан как in progress в старом STATUS; фактически он завершился SUCCESS. Gradle ARM64 build и Upload APK успешны.
- Artifact `abysside-branded-arm64-debug`, ID `13800253215`, ZIP 150,140,885 bytes, SHA-256 `c29a183074d6dce03bb8d9ca30f1062eac23dab49958d5b5e6d44729ffade245`, expiry 2026-11-17T20:36:55Z.
- Подтверждена компиляция `GlassTabView.setIconOnly(boolean)` и static Saved/Archive/Plugins icon types. Важно: API пока не вызывается из `MainTabsActivity`, routing/6-slot UI отсутствуют; не считать нижнюю панель готовой.
- Получен и исследован `LightDialogCards_v1_5_1.plugin`: 94,791 bytes, 2,620 lines, SHA-256 `0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5`; Python AST parse successful.
- Источник правильно классифицирован как dialog-card styling reference, отдельно от CompactNavPlus. Сохранён lossless bzip2 archive `assets/references/LightDialogCards_v1_5_1.plugin.bz2`; original remains in Library. Audit: `assets/references/LightDialogCards_AUDIT.md`.
- Архивный commit `82f993fb281e1a6c43231fd0da6ec8557288c35b`; audit commit `cf8574f5df102ac3acc83d2db91ad682cdd1a31e`.
- Plugin audit found DialogCell draw/update/isOnline hooks, Theme hooks, 90×90 avatar snapshots, two-worker background blur, bounded caches, and per-visible-cell vsync animation. Native port must preserve row behavior, recycle/lifecycle restoration and reduced-motion; do not port Python hooks/reflection/runtime.
- Next: implement the native six-action navigation architecture against exact 12.10.6 source, then separately port dialog card renderer after measuring frame cost. Keep plugin source references immutable.


## 2026-11-11 — branding source selection corrected

- Re-opened the original 5×5 image sheet 1000053938(2).png from Library and visually verified the user's selection: row 2, column 4 (hooded figure with one glowing eye).
- Found repository branding documentation and current derived WebP described row 2, column 3. This was an asset-selection mismatch; the user's selection did not change.
- Prepared correct 512×512 WebP from crop x=920..1225, y=320..625. Size 8,152 bytes; SHA-256 6e6ee44f854e522ef4ac2b60eb736c66a000eab09696b10d3e504f4128ebd4bd.
- Pending: replace overlay icon and patcher expected hash after build #264 finishes, then run a new Android build.


## 2026-11-11 — CompactNavPlus source integrity discrepancy

- Compared the user's mounted CompactNavPlus upload with the file in the repository. The upload is 82,583 bytes / SHA-256 8d33b5c953d614ff5809d69c36d0942b3c531f80dab23b4952dfd543e184c82c; the repository copy is 81,107 text characters / blob SHA e7ae9d7f5fb01d0b6019382600b0e213da480992.
- These files are not byte-identical. The uploaded original remains safely in Library (file ID file_00000000b4ac824384646f0840bd22fb); the repository file is now classified as alternate/legacy, not authoritative.
- Do not implement from the old repo copy when the exact original differs. Exact byte-for-byte GitHub archive is still pending.


## 2026-11-11 — run #264 artifact inspection and navigation/branding corrections

- Run #264 (`43058516454`) SUCCESS; extracted artifact ZIP `abysside-branded-arm64-debug` (ID `13873900908`). APK size 256,242,376 bytes; SHA-256 `a0b48eaad7eb4d10e491339f648321b78ef39212fb28bb6ac11b953a2e3076aa`. Device installation not tested.
- The build validates the six-slot action/config model compilation, but not a visible panel or action routing.
- Found and corrected the icon source selection: user chose row 2, column 4, not column 3. New 512×512 WebP quality 85, 3,962 bytes, SHA-256 `749de078a1bebce0f6e121390da9a994123023919988cf8122fc7363039934c3`.
- Commit `54e326cd6ad22c80a855f15ed058fa45095d2b37` replaces overlay icon, updates patcher hash, makes icon-only state reversible/measurable by clearing hidden label text and storing later setText updates, and gives Feed precedence over Contacts in default action selection.
- Run #265 (`43061326109`) queued on this commit. No additional custom/** commits until it completes.
- Verified Light Dialog Cards bzip2 archive integrity; 16,104 bytes, Git blob SHA `1d93cb6baa43c6598c4e8fdcc384db62fc3812d1`.
- CompactNavPlus exact original is still only in Library; existing repository copy differs and is classified as alternate/legacy.


## 2026-11-11 — run #264 artifact inspection and navigation/branding corrections

- Run #264 (`43058516454`) SUCCESS; extracted artifact ZIP `abysside-branded-arm64-debug` (ID `13873900908`). APK size 256,242,376 bytes; SHA-256 `a0b48eaad7eb4d10e491339f648321b78ef39212fb28bb6ac11b953a2e3076aa`. Device installation not tested.
- The build validates the six-slot action/config model compilation, but not a visible panel or action routing.
- Found and corrected the icon source selection: user chose row 2, column 4, not column 3. New 512×512 WebP quality 85, 3,962 bytes, SHA-256 `749de078a1bebce0f6e121390da9a994123023919988cf8122fc7363039934c3`.
- Commit `54e326cd6ad22c80a855f15ed058fa45095d2b37` replaces overlay icon, updates patcher hash, makes icon-only state reversible/measurable by clearing hidden label text and storing later setText updates, and gives Feed precedence over Contacts in default action selection.
- Run #265 (`43061326109`) queued on this commit. No additional custom/** commits until it completes.
- Verified Light Dialog Cards bzip2 archive integrity; 16,104 bytes, Git blob SHA `1d93cb6baa43c6598c4e8fdcc384db62fc3812d1`.
- CompactNavPlus exact original is still only in Library; existing repository copy differs and is classified as alternate/legacy.


## 2026-11-12 — project integrity audit and recovery rules

- Reconfirmed the only working product is **Abysside — عيون الهاوية**, based on the official ExteraGram Android source. Canonical repository: `fanatzrya-hash/stoppedtg`; canonical branch: `abysside/exteragram-base`.
- Audited the canonical branch recursively (54 tree entries) and scanned every text file. No prohibited legacy identity strings or matching legacy paths were found in this branch at the audited HEAD.
- Audited remote branch trees. The default branch and seven other remote branches still contain prohibited legacy paths/resources/workflows. Marked these refs untrusted in ISSUE-0027; do not build, merge, cherry-pick, or import from them.
- The GitHub integration exposes file updates and ref updates but no branch-delete operation. No branch refs were falsely reported as deleted. Manual branch deletion by a repository administrator remains required after any needed work is preserved.
- Quarantined the previously reported approximately 108 MB artifact. Its provenance was not verified against the canonical branch, product package ID, or feature state; it is not an Abysside release and must not be distributed or installed.
- Added `docs/SECURITY_POLICY.md` with blocked-artifact policy and mandatory pre-build gates.
- Added `docs/FILE_MAP.md` listing every tracked file in the canonical branch and its purpose.
- Updated `docs/START_HERE.md` and `README.md` so every future session must read the policy/file map and verify branch provenance before work.
- Added ISSUE-0027 to `docs/issues/ISSUES.md`; this issue remains open until stale remote refs are removed and the release provenance gate is enforced.
- No Android source code was changed. No new Android build was started. No APK is being presented as ready.
- Next: remove stale remote refs via GitHub Branches UI after preserving any unique required work; then audit the canonical workflow's package ID and implement the next Abysside feature from the documented roadmap. Update this journal and ISSUE-0027 with every result.


## 2026-11-12 — consolidate all recovered project information

- Confirmed GitHub default branch is `abysside/exteragram-base`; `main` has been removed by the repository owner.
- Recovered project requirements, engineering audits, issue/work logs, handoff notes, plugin audits, source/license warnings and a preview image from the two temporary branches.
- Created the single archive folder `docs/exteragram/` with a navigation index, consolidated current-use summaries, full historical snapshots under `docs/exteragram/recovered/`, and a reference-only image under `docs/exteragram/reference-assets/`.
- Preserved the recovered 14,811-byte WebP atlas byte-for-byte (Git blob SHA `edd33103df08171da7fe56a7b8f18e044a726f88`). It is not an active app resource.
- Preserved full issue log, work log, two UI-spec snapshots, composer audit, plugin audit, resume/handoff, identity migration and third-party notices. Legacy identity labels were neutralized in these historical copies; historical records are explicitly marked as non-current and not proof of implementation.
- Existing original plugin reference files remain in `assets/references/`; the archive documents their separate roles and porting risks.
- Updated `docs/START_HERE.md` and `docs/FILE_MAP.md` to point to and inventory the archive.
- No Android source code or build workflow was changed; no APK build was started.
- Current branch list after owner action: canonical branch plus two temporary archive branches. Both temporary branches can be deleted after the user confirms the archive is sufficient.

## 2026-11-12 — новый аудит кода, CI и исправление hash drift

- Повторно проверены каноническая ветка, актуальное дерево, patcher, overlay Java-классы, workflow, issue register и навигационная архитектура.
- Live branch listing: одна ветка `abysside/exteragram-base`; recursive tree 76 entries, truncated=false.
- Важное исправление старой документации: overlay уже содержит `AbyssideNavigationAction.java` и `AbyssideNavigationConfig.java`; patcher переносит их в pinned upstream. Они задают action registry и хранение шести уникальных слотов, но не создают видимую панель/editor/routing.
- Run #264 (`43058516454`) реально прошёл guarded patcher, Gradle ARM64 `assembleArm64Debug` и upload artifact ID `13873900908`; log confirms `BUILD SUCCESSFUL in 8m 56s`. Установка/запуск на устройстве не проверены.
- Runs #265 и #266 упали до Gradle на stale expected SHA-256 config source. Run #266 log подтвердил actual hash `d442fa601c91d22ef46282a63e463e56437c4218bc77e5dc16dc692900901e46` против старой константы patcher.
- Обновлена константа в `custom/apply_abysside_patches.py`, commit `0e45734d782d6250422b9a6f99e9b878fc397e29`; run #267 (`43263306114`) выполняется. Создана ISSUE-0028. Исправление пока ожидает CI подтверждения.
- Новый просмотр upstream MainTabsActivity выявил ключевое ограничение: шесть GlassTabView создаются, но indexToPosition() связывает пары вкладок с одними и теми же ViewPager destinations. Простая перестановка иконок не создаст шесть независимых страниц. Нужен action dispatcher и отдельный route/state design; extra routes должны сохранять штатный fragment stack, account switching и нижнюю панель без разрушения lifecycle.
- Следующий этап — дождаться #267, затем сделать минимальный безопасный vertical slice для реального UI/routing. Не расширять feature scope и не менять package ID до решения Firebase config.
