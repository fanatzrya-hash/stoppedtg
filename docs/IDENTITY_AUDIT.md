# Аудит названий и лишних следов — Abysside / ExteraGram

Дата: 2026-11-10  
Репозиторий: `fanatzrya-hash/stoppedtg`  
Рабочая ветка: `abysside/exteragram-base`

## Единственная допустимая основа и идентичность

- Продукт: **Abysside**.
- Арабское отображаемое имя: **عيون الهاوية**.
- Единственная исходная платформа: **ExteraGram** (`thebadinteger/exteraGram`).
- Другие Telegram-клиенты не являются альтернативной основой или частью проекта.
- Старые имена, оставшиеся в коде, считаются техническим долгом/историей и не должны попадать в пользовательский интерфейс.

## Найденные следы и решение

| След | Где найдено | Что это сейчас | Решение |
|---|---|---|---|
| `NagramX` | `.github/workflows/build-android.yml`, patcher, upstream resource aliases | Старый ключ Android string resource, который в workflow переписывается на арабское имя. Само имя ключа не обязательно видно пользователю. | Не удалять ключ вслепую: проверить ссылки upstream. Все значения, которые могут отображаться, должны быть `عيون الهاوية`. Отдельно проверить APK на оставшиеся видимые `Nagram X` строки. |
| `Nagram X` | `strings_nax.xml` (`XChannel`) и upstream `NekoAboutActivity` | Подтверждённый видимый остаток: `XChannel = Nagram X Channel`; экран About добавляет ссылки `@NagramX`, `@nagram_channel`, `@NagramTips`, Crowdin `NagramX` и GitHub `risin42/NagramX`. Это чужие каналы/репозиторий, не Abysside и не ExteraGram. | Убрать эти строки/ссылки при переносе About screen на ExteraGram. Не переименовывать только label, оставляя переход на чужой канал. Сохранить только корректную ссылку на ExteraGram source или официальный Abysside source, когда он определён. |
| `Aurelia` | `custom/apply_aurelia_patches.py`, Java/Kotlin class/resource names, `custom/AURELIA_UI_SPEC.md`, старый workflow, часть docs | Старое внутреннее кодовое имя ранних наработок; не название продукта и не требование пользователя. | Не показывать пользователю. Путь patcher оставить как прямо заданный пользователем. Классы/ресурсы переименовывать поэтапно после перехода на ExteraGram и полного поиска ссылок/guarded anchors. Старую UI-спецификацию пометить архивной, не использовать как актуальный дизайн-контракт. |
| `exteraless` | `.github/workflows/build-android.yml`, patcher paths, package identifiers, старые docs/logs | Сейчас это не просто историческое упоминание: основной build workflow реально клонирует другой upstream. | **Блокер:** основной workflow не соответствует требованию ExteraGram. Нужна миграция и адаптация overlay. Package/namespace identifiers нельзя механически заменять, пока не проверены зависимости и companion app. |
| `aurelia/development` и другие `aurelia/*` | Старые ветки и workflow triggers/logs | Исторические ветки/названия. | Не использовать как текущую рабочую ветку и не интегрировать вслепую. |
| `xyz.nextalone.nagram.NaConfig` | `AureliaSettingsActivity.java` | Реальная compile-time зависимость: через `NaConfig` берутся параметры deleted-message saving, edit history и regex filters. Это Nagram-specific API, не просто текст. | При портировании заменить на подтверждённые ExteraGram/AyuGram ConfigItems/API с сохранением поведения; не удалять эти пользовательские функции. Проверить наличие соответствующих ключей в целевом upstream. |
| `app.exteraless.*`, `AppIconExteraless` | Overlay Java package paths, resources, patcher | Наследованные namespace/resource identifiers прежнего upstream. | Мигрировать на актуальные ExteraGram namespaces только по результатам source/API audit. Не делать global replace. |
| `Telegram` / `org.telegram` | Android source packages, API, manifest, project descriptions | Базовые технические namespace/API Telegram-derived приложения. | Это не лишний брендовый след; сохранять, если требует ExteraGram. |

## Workflow audit

1. `.github/workflows/build-android.yml` — активный основной workflow текущей ветки, но checkout step клонирует `exteraless/exteraless` commit `c83765c4151d50ba514325ddf0a3262769729dc6`. Он не должен считаться корректной сборкой на ExteraGram.
2. `.github/workflows/build-exteragram-base.yml` — отдельная baseline-проверка `thebadinteger/exteraGram` commit `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480`; она не накладывает Abysside overlay и исторически сталкивалась с сотнями Java compile errors. Workflow не доказывает, что Abysside уже портирован.
3. `.github/workflows/validate-aurelia.yml` — исторический workflow, привязанный к ветке `aurelia/development`; внутри он также клонирует exteraless. Не использовать для проверки текущего проекта. Его дальнейшее удаление/архивирование допустимо после проверки, что ни один актуальный workflow на него не ссылается.

## Подтверждённые Nagram X UI-ссылки в старом upstream

В закреплённом старом исходнике `NekoAboutActivity.java` строки и действия About ведут на:
- `@NagramX`;
- `@nagram_channel`;
- `@NagramTips`;
- `https://crowdin.com/project/NagramX`;
- `https://github.com/risin42/NagramX`.

Это не нужно оставлять в Abysside. При переносе экрана About на ExteraGram удалить чужие channel/translation links; для Source Code показывать ExteraGram upstream либо официальный Abysside source, когда он будет определён. Не показывать ложную ссылку на канал Abysside, если такого канала пользователь не предоставлял.

## Сопутствующая документация, которую нельзя считать актуальным контрактом

- `custom/AURELIA_UI_SPEC.md` описывает старый graphite/cream визуальный вариант и старое имя. Он не соответствует текущему утверждённому стилю Abysside (тёмная основа, стекло/прозрачность, серебристо-голубые детали, переливы) и не должен использоваться для новых решений. Исторический файл сохранён, чтобы не терять наработки.
- `custom/README.md` синхронизирован: реальные старые имена файлов и package paths перечислены как технический долг, без притворного переименования.
- Старые APK/artifact names и прошлые CI-результаты сохраняются в истории как факты, но не являются доказательством текущей правильной базы.

## Дополнительные проверки

- `strings_nax.xml` в overlay содержит `NagramX` со значением `عيون الهاوية` — значение уже заменено, но ключ остаётся техническим alias.
- В том же файле `XChannel` всё ещё равно `Nagram X Channel` — это явный пользовательский брендовый остаток.
- `AureliaSettingsActivity.java` импортирует `xyz.nextalone.nagram.NaConfig` и использует его для трёх функций: сохранение удалённых сообщений, история редактирования, regex-фильтры. Это реальная Nagram-specific зависимость; при переносе заменить её на ExteraGram/AyuGram API, не теряя функции.

## Порядок безопасной очистки

1. Найти актуальный собираемый ExteraGram commit в официальном upstream.
2. Сопоставить структуру модулей, namespace, plugin API, ресурсы и build tasks с текущим overlay и patcher.
3. Перенести/адаптировать существующие функции без потери кода; каждый guarded patch должен проверять ожидаемый upstream-фрагмент.
4. Переключить основной workflow на ExteraGram и включить build triggers на изменения overlay, patcher и документов сборки.
5. Убрать старые брендовые значения из видимых ресурсов; оставить только технические ключи, которые реально нужны.
6. Переименовывать Aurelia-классы/ресурсы в Abysside небольшими группами, проверяя все references и выполняя CI после каждого этапа.
7. После сборки проверить APK resources/string table и отдельно UI на устройстве.

**Запрет:** не делать глобальный find/replace `Aurelia`, `NagramX`, `exteraless` по всему дереву. Это может сломать upstream API, package migration, patcher anchors и сборку. Удалять только после доказанной ненужности.
