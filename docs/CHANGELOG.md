# Abysside — CHANGELOG

Все записи относятся к ветке `abysside/exteragram-base`, если не указано иначе. Исторические коммиты не переписывать. Здесь фиксируются значимые изменения кода, требования пользователя, ошибки, сборки, файлы-референсы и решения. Полный технический журнал сохраняется также в `PROJECT_STATE.md` и датированных документах `docs/`.

## 2026-11-10 — Созданы постоянные документы проекта

- По прямому запросу пользователя созданы `docs/PROJECT.md`, `docs/STATUS.md`, `docs/CHANGELOG.md`.
- Зафиксировано правило: GitHub — источник истины при потере памяти/переходе в новый чат.
- Зафиксировано обязательное чтение этих трёх документов перед продолжением, затем `PROJECT_STATE.md`, истории/референсов и текущего CI.
- Зафиксировано требование сохранять все проектные идеи, уточнения, запреты, решения, файлы и изображения пользователя; после каждого этапа обновлять STATUS и CHANGELOG.
- Зафиксировано требование отдавать пользователю полные актуальные версии файлов после обновления (с путями/ссылками).
- Запрос пользователя, сохранённый по смыслу и ключевой формулировке: «любая информация любое мое слово относительно проекта все сохраняй ‼️».
- Начальные коммиты: PROJECT.md — `45881b15bc9b234c9b963002922c0923bbcdcae9`; STATUS.md — `1380b7f59c2cd08760fca96f1ddd36cd0efbb936`; CHANGELOG.md — `84a18dd958b3ebef7190668ed8bb4a38d91416e7`. Handoff/README синхронизация добавлена отдельными последующими коммитами.

Документы синхронизированы с README и PROJECT_STATE.md: PROJECT_STATE commit `035a55d1f1948213ce76d5112d6f52353e65e1b0`, README commit `c20b04986d0cce466132dba9059bda1957e6af7b`. Статус документации зафиксирован отдельным коммитом после первоначального создания.

## 2026-11-10 — Исходная база и проектные требования (восстановлено из PROJECT_STATE.md и прежнего журнала)

- Репозиторий: `fanatzrya-hash/stoppedtg`; рабочая ветка: `abysside/exteragram-base`.
- Продукт: Abysside / `عيون الهاوية`, самостоятельный Telegram-derived Android client.
- UI copy — арабский; три отдельные настройки: `أيوغرام`, `إكستيرا`, `عيون الهاوية`.
- Сохранить оригинальную структуру и стиль; тёмное стекло, серебристо-голубые и переливающиеся детали, без глобального редизайна.
- Сохранить точный глаз пользователя (2-й ряд, 3-я картинка из ранее выбранной сетки); не генерировать замену.
- Сохранить нативную нижнюю стеклянную навигацию и раннюю composer-работу.
- Реализовать скрытие выбранных/всех аккаунтов, индивидуальные замки, общий замок и реальный Hidden Vault.
- Сохранить 10 слотов аккаунтов.
- Отдельный Application ID: `com.abysside.messenger`.
- Пользовательские файлы: obsidian-eye PNG и CompactNavPlus 1.0.7 plugin; точные данные — `docs/UPLOADED_REFERENCE_ASSETS_2026-11-10.md`.
- Существуют исторические ветки `aurelia/development`, `aurelia/chat-composer-foundation`, `aurelia/icons`, `aurelia/quality`, `main`; проверять и выборочно интегрировать, не делать blind cherry-pick.

## 2026-11-10 — Ранее выполненные технические этапы

- Подготовлена overlay-архитектура для native UI, стеклянного composer, настроек, launcher icon controller и визуальных эффектов.
- Успешная baseline ARM64 Debug сборка: run `42844693913`, commit `d0b79fb5846cbaad049000a315098cf7dc21b33c`, artifact ID `13778926676`, размер 105,008,813 bytes. Это не release и не подтверждение runtime.
- Настроен отдельный package ID `com.abysside.messenger` и арабский label в build workflow; package migration охватывает account/contact/shortcut resources и сохраняет companion media bridge package.
- Добавлены guarded source patches, в том числе 10 account slots, privacy shortcuts/actions, plugin startup ordering/timing.
- Добавлены отдельные settings destinations и Arabic custom resources.
- Историческая нижняя composer-работа требует reconciliation из старых веток.

## 2026-11-10 — Ошибка последней сборки

- Run `42856816387`, commit `9376bbde33c971924d2bf6dc9f3fcf70ad2cfb1b`: FAILED на `:TMessagesProj:compileDebugJavaWithJavac`.
- Source checkout, workflow overrides, Python patch validation, patch application и setup tools прошли.
- Компилятор выдал три ошибки `package R does not exist` в `MainTabsUiHelper.java` на `R.drawable.msg_saved`, `R.drawable.msg_archive`, `R.drawable.msg_plugins`.
- APK verification/upload не запускались; APK artifact отсутствует.
- Следующее действие: проверить imports/resource package и upstream resource existence, исправить references, затем повторить сборку.

## Правило ведения CHANGELOG

Добавлять новые записи сверху, не удалять старые. Для каждой записи указывать:
- дату и краткий этап;
- что именно пользователь попросил/уточнил;
- файлы/пути, которые изменены;
- commit SHA и branch;
- CI run URL, результат и artifact ID, если применимо;
- тесты и ограничения: что подтверждено и что осталось непроверенным.

Если пользователь высказывает идею, которую пока не реализуем, сохранить её как требование/идею, не терять и не выдавать за реализованную функцию.
