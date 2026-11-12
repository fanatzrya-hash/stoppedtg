# Abysside — handoff проекта

**Новый чат или очищенная история: первым делом полностью прочитать `docs/START_HERE.md`.**

## Постоянные координаты

- Репозиторий: `fanatzrya-hash/stoppedtg`
- Ветка: `abysside/exteragram-base`
- Продукт: Abysside
- Арабское имя: `عيون الهاوية`
- Единственная исходная платформа: ExteraGram — https://github.com/thebadinteger/exteraGram
- Целевой package ID: `com.abysside.messenger`; фактический package ID последнего проверенного branded APK: `com.exteragram.messenger`. Отдельная установка Abysside ещё не подтверждена; Firebase app config отсутствует (ISSUE-0024).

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

Активная ветка содержит официальную базу ExteraGram, документы, пользовательские референсы, один WebP брендинга и guarded patcher. Старые несовместимые исходники и дополнительные workflows удалены. В `custom/overlay/` пока нет Java/Kotlin/XML функций — только WebP и README; patcher находится в `custom/apply_abysside_patches.py`.

Текущий `.github/workflows/build-android.yml` закреплён за ExteraGram 12.10.6 и вызывает guarded patcher. Run `42892227821` успешно собрал и загрузил ARM64 debug APK с арабским названием и выбранной иконкой. Это только branding layer: package ID пока `com.exteragram.messenger`, функции Abysside не реализованы, установка/запуск на устройстве не проверены.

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
- Временная компилируемая база — официальный ExteraGram 12.10.6 commit `1ef789d2b3098d35f361988b86286bdfa3299dab`; baseline run `42888629423` прошёл.
- Branded run `42892227821` завершился success. Artifact `abysside-branded-arm64-debug`, ID `13798768850`, ZIP size 150142090 bytes, ZIP SHA-256 `7f31c7907351541515e6dcf8f18fee56d0ddd57b77182458b60320f525479326`.
- APK: 256225992 bytes, SHA-256 `3a33c32a7e9ede28c41d71349fc286a8085c2a3ef68b809036d768e95bc77757`; package `com.exteragram.messenger`; label `عيون الهاوية`; icon resource and SHA verified; ABI `arm64-v8a`; standard Android Debug signing certificate.
- APK metadata inspected; physical-device installation/launch not tested. Because package ID is still ExteraGram's, it is not a separate side-by-side Abysside install.
- Open P1 blockers: Firebase app config for `com.abysside.messenger`, own release keystore/signing, and functional overlay. See ISSUE-0009, ISSUE-0010, ISSUE-0024.

- Дополнительный аудит CompactNavPlus reference: найден встроенный DEX/runtime loader; использовать только как статический источник поведения, не переносить DEX.

## Журнал проблем и последний подтверждённый прогресс

- Постоянный журнал: `docs/issues/README.md` и `docs/issues/ISSUES.md` (25 зарегистрированных проблем/рисков).
- ISSUE-0013 обновлена с P0 до P1 после успешной контрольной сборки 12.10.6; проблема 13.1.1 остаётся зафиксирована.
- Последняя документационная синхронизация: реестр commit `bf95a81c59561c591dbea22a0f9faac47e2cbd2b`; STATUS `e33642a46e5a5ce7fa3d5d39805e0d8984d64e08`; CHANGELOG `789e5dadca00e784035a6c14b8e1f6de059ac7c7`.

## Последняя работа с patcher (2026-11-10)

- `custom/apply_abysside_patches.py` создан: commit `e213e6b4fbe56c673478de3346cd75bc96d1ed52`; hardening debug signing: `a20e736a988f18fd2603881ece6e74d45ecf5cfb`.
- Workflow integration: `b3fb3e62d3a523c09bb4f511a06c0a6e44185b34`; patcher runs before Gradle and `custom/**` is included in push paths.
- Upstream source audit correction: `c9cd9178b491b76a8b492dc1f9dca9b023659ed9`.
- Issue register: 25 records; latest update commit `bf95a81c59561c591dbea22a0f9faac47e2cbd2b`.
- Run `42892227821` completed successfully; APK and artifact were downloaded and inspected. See section “Branded baseline artifact verification”.
- Additional blocker: upstream Firebase/Google Services config has no client for `com.abysside.messenger`; see ISSUE-0024. Do not change applicationId until separate Firebase config is available or a Firebase-disabled debug build is explicitly chosen and validated.

- Navigation audit expanded: six `GlassTabView` instances are not six independent visible destinations; Contacts/Feed and Calls/Settings are mutually exclusive, and the custom six-slot design needs an action registry. See `docs/UPSTREAM_AUDIT_2026-11-10.md` and ISSUE-0011.
- Latest issue register commit: `bf95a81c59561c591dbea22a0f9faac47e2cbd2b`; latest upstream audit commit: `bf0a8781589841a5483bd3714a1b83d969117d8b`.



- Six-slot navigation architecture plan: `docs/design/ABYSSIDE_NAVIGATION_MODEL.md` (commit `c65766dd9689e632e359f663cd99e0a1c241f29b`); implementation not started. It defines nine candidate actions for six configurable slots and a separate action registry/selected-state model.

## Branded baseline artifact verification (2026-11-10)

- Run `42892227821` completed successfully; artifact `abysside-branded-arm64-debug` ID `13798768850`.
- APK SHA-256 `3a33c32a7e9ede28c41d71349fc286a8085c2a3ef68b809036d768e95bc77757`, 256225992 bytes; ZIP SHA-256 `7f31c7907351541515e6dcf8f18fee56d0ddd57b77182458b60320f525479326`.
- APK manifest package remains `com.exteragram.messenger`; Arabic app label and selected icon verified inside resources. APK uses standard Android Debug signing cert; no device install/launch test.
- This proves the first branding patcher and baseline build work, not the full Abysside feature set. Next P1 blockers: separate package/Firebase registration, own release signing, and functional overlay.

- Navigation groundwork now in patcher: add GlassTabView.setIconOnly(boolean) and static Saved/Archive/Plugins icon types. First enum anchor escaping defect fixed in `98d5ddc5c1043cccef49bac4b6b297991543cbf9`; corrected CI run `42895042462` pending. No nav routing or six-slot panel implemented yet.

- Latest current status doc: `docs/STATUS.md` commit `79bd104d743e3320d6360c25a77b111a3bf4cfd5`; latest issue register commit `378d5b8e0a6696456de74a86d980f96df639415f` (26 issues).
- Navigation visual/behavior constraints updated in `docs/design/ABYSSIDE_NAVIGATION_MODEL.md` commit `37c0b839e701de111750a273810d5e6e509bddbc`; exact default six actions/order intentionally unresolved.
- Corrected navigation API run `42895042462`: patcher step passed, Gradle compile still in progress at last check.
- Latest STATUS commit: `515dbf1c88d1176309ae7ac501ab805888fff8c3`; latest CHANGELOG commit: `9b968cb78b8ce9d2709bb28e2244471bc3939092`. ISSUE-0026 tracks the upload-step display name mismatch for the next workflow edit.


## Latest verified checkpoint — 2026-11-11

- Active branch remains `abysside/exteragram-base`; HEAD before this documentation sync `44839ff13c8863dcf3b0a9ab3df79ef685df5bd5`.
- Run #250 (`42895042462`) SUCCESS; Gradle ARM64 assemble and upload completed. Artifact ID `13800253215`, ZIP digest `c29a183074d6dce03bb8d9ca30f1062eac23dab49958d5b5e6d44729ffade245`. This validates icon-only API compilation only.
- `GlassTabView.setIconOnly` has been added to the source patch but is not called from `MainTabsActivity`; actual six-action panel, routing and editor remain unimplemented.
- CompactNavPlus source is preserved at `assets/references/CompactNavPlus_Standalone_1.0.7.plugin` and is the bottom-panel reference.
- Light Dialog Cards is a separate dialog-card reference. Original Library ID `file_00000000366c8243a6ce8b61ea7661fd`, SHA-256 `0d4cd4a608bc6e9b6aab35f3ae25e6b3f89149a32f9cfba5b677e4bdfff181e5`; lossless compressed source archived at `assets/references/LightDialogCards_v1_5_1.plugin.bz2`; audit at `assets/references/LightDialogCards_AUDIT.md`.
- `custom/overlay/` still contains only the selected Abysside icon resource and README; no native Java/Kotlin feature implementation yet.
- Next: implement the six-slot native action registry/navigation and separately design native dialog-card rendering. Do not port plugin runtime, DEX loaders or Python hooks.


## Source integrity warning — CompactNavPlus

The authoritative uploaded source is Library ID file_00000000b4ac824384646f0840bd22fb (82,583 bytes; SHA-256 8d33b5c953d614ff5809d69c36d0942b3c531f80dab23b4952dfd543e184c82c). The existing GitHub file with the same base name is a different 81,107-character copy (blob e7ae9d7f5fb01d0b6019382600b0e213da480992). It is retained as an alternate reference only. Exact source archival to GitHub is pending; keep the Library original.


## 2026-11-11 — latest build and source correction checkpoint

- Run #264 (`43058516454`) SUCCESS; artifact ID `13873900908`; extracted APK SHA-256 `a0b48eaad7eb4d10e491339f648321b78ef39212fb28bb6ac11b953a2e3076aa`. Device install not tested.
- Run #265 (`43061326109`) queued for commit `54e326cd6ad22c80a855f15ed058fa45095d2b37`.
- Correct launcher tile is row 2, column 4. Overlay now contains 512×512 WebP (3,962 bytes, quality 85, SHA-256 `749de078a1bebce0f6e121390da9a994123023919988cf8122fc7363039934c3`).
- Icon-only patch now clears hidden label text, preserves later label updates and restores normal layout; compile pending run #265.
- Six-slot action/config model is compiled by run #264, but UI editor, six ViewPager pages and action routing are not implemented.
- CompactNavPlus authoritative original remains in Library ID `file_00000000b4ac824384646f0840bd22fb`; exact GitHub archive pending due mismatch with existing repository copy.


## 2026-11-11 — latest build and source correction checkpoint

- Run #264 (`43058516454`) SUCCESS; artifact ID `13873900908`; extracted APK SHA-256 `a0b48eaad7eb4d10e491339f648321b78ef39212fb28bb6ac11b953a2e3076aa`. Device install not tested.
- Run #265 (`43061326109`) queued for commit `54e326cd6ad22c80a855f15ed058fa45095d2b37`.
- Correct launcher tile is row 2, column 4. Overlay now contains 512×512 WebP (3,962 bytes, quality 85, SHA-256 `749de078a1bebce0f6e121390da9a994123023919988cf8122fc7363039934c3`).
- Icon-only patch now clears hidden label text, preserves later label updates and restores normal layout; compile pending run #265.
- Six-slot action/config model is compiled by run #264, but UI editor, six ViewPager pages and action routing are not implemented.
- CompactNavPlus authoritative original remains in Library ID `file_00000000b4ac824384646f0840bd22fb`; exact GitHub archive pending due mismatch with existing repository copy.


## 2026-11-12 — mandatory project integrity handoff

- Product: Abysside — عيون الهاوية.
- Official platform: ExteraGram only.
- Repository: `fanatzrya-hash/stoppedtg`.
- Canonical working branch: `abysside/exteragram-base`.
- Target package ID: `com.abysside.messenger`.
- Read first: `docs/START_HERE.md`, `docs/SECURITY_POLICY.md`, `docs/FILE_MAP.md`, `docs/PROJECT.md`, `docs/STATUS.md`, `docs/issues/ISSUES.md`, `docs/WORK_LOG.md`.
- Canonical branch recursive tree and all text files were scanned: no prohibited legacy names/paths found on that branch at audit time.
- Default branch and seven other remote refs still contain prohibited legacy files. ISSUE-0027 tracks this P0. Available GitHub integration cannot delete refs; do not claim they were removed and do not use those branches.
- Previous approximately 108 MB artifact is quarantined, provenance/package ID unverified; not an Abysside release.
- No Android build was started during this audit. Do not send an APK success notice without branch+commit+workflow+artifact+manifest verification.
- Last documentation checkpoint commits: SECURITY_POLICY `ea0e12378f05fd0a6450425b2a646926b88bfe63`; FILE_MAP `ff6477e5576e72282fe8b52f73c44c0ae8f67eca`; START_HERE `20fc226c7ffdc546ced8dac00df910f4f0dbcf31`; README `7b4b295c9477017d450ae995dca156b241cb925d`; ISSUE_LOG `9a009d271f80ccaf9a438545b98f54cdf460eeaa`; WORK_LOG `0500375f697663715d31c7af7fe014067d44fbfa`; CHANGELOG `066a664bbb4ec5c70cd2fb6575cbf6742e89a1be`; STATUS `9a78d8c3aeb9cfdbaf09c0d6f49e39e87202ac48` (then markdown label correction).
- Next: remove untrusted remote branch refs through GitHub after reviewing unique work; then proceed from the current navigation implementation checkpoint and update the issue/work logs on every step.


## Live repository state — 2026-11-12

- Verified branch listing: exactly one branch remains, `abysside/exteragram-base`; it is the default branch. The former default and two temporary archive branches are deleted.
- All useful project notes recovered from the temporary branches are stored in `docs/exteragram/`; historical copies are clearly marked and are not current implementation status.
- Live recursive tree at the verification checkpoint had 76 entries (including tree nodes), not truncated, and 51 tracked files.
- The current verified branded baseline APK still uses `com.exteragram.messenger`; target `com.abysside.messenger` remains outstanding. No new build/device test was run during cleanup.
- Old cleanup notes earlier in this handoff are superseded by this section. Continue only on the single canonical branch.

## Актуальное состояние на 2026-11-12 — supersedes older implementation claims

- Overlay содержит WebP, `AbyssideNavigationAction.java` и `AbyssideNavigationConfig.java`; это action registry и модель хранения шести уникальных слотов. Они не являются готовой панелью, экраном редактирования или маршрутизацией.
- Run #264 (`43058516454`) подтвердил успешный patcher + Gradle ARM64 assemble + artifact upload на commit `d428da4792e194ef67ba54cfed316071f4d63fd5`. APK package ID остался `com.exteragram.messenger`; физическое устройство не тестировалось.
- Runs #265/#266 упали до Gradle из-за hash mismatch для navigation config; исправление patcher сохранено commit `0e45734d782d6250422b9a6f99e9b878fc397e29`; run #267 (`43263306114`) ожидает CI подтверждения.
- Навигационная реализация требует не только icon-only views: текущий upstream `indexToPosition()` объединяет несколько визуальных tabs в одни ViewPager pages. Сначала нужен безопасный dispatcher/routing plan с сохранением штатных lifecycle, blur, insets и account switching.
- Целевой package `com.abysside.messenger` по-прежнему заблокирован отсутствующей Firebase app config. Собственный release signing также не настроен.
- Не использовать старые утверждения в предыдущих секциях о том, что overlay не содержит Java source вообще, или что удаление старых веток ещё не выполнено: эти сведения устарели. Актуальный журнал — `docs/STATUS.md`, проблемы — `docs/issues/ISSUES.md`.
