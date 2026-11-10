# Abysside — custom source overlay

Каталог `overlay/` хранит собственные Java/Kotlin-изменения и Android-ресурсы Abysside. Целевая upstream-платформа — **только ExteraGram** (`thebadinteger/exteraGram`). Перед сборкой overlay накладывается на проверенный ExteraGram checkout.

## Текущая структура overlay

- `overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/` — общие UI-компоненты. Часть файлов пока имеет исторический префикс `Aurelia` (например, `AureliaStyle.java`, `AureliaChatSurface.java`, `AureliaPerformance.java`); это старые внутренние имена, не бренд продукта.
- `overlay/TMessagesProj/src/main/java/org/telegram/ui/ActionBar/AureliaTheme.java` — существующая реализация палитры; название файла историческое.
- `overlay/TMessagesProj/src/main/java/app/exteraless/appearance/` — текущие helper-классы навигации и заголовка. Путь namespace исторически унаследован от прежнего upstream и должен быть проверен/адаптирован при переносе на ExteraGram.
- `overlay/TMessagesProj/src/main/java/app/exteraless/settings/` — настройки Abysside и вспомогательные экраны; несколько классов пока имеют исторический префикс `Aurelia`.
- `overlay/TMessagesProj/src/main/res/` — drawable, strings и launcher resources. Часть drawable/resource names также исторические.
- `apply_aurelia_patches.py` — guarded-патчер. Путь сохранён по прямому требованию пользователя; имя не означает Aurelia как название продукта.

## Важное состояние совместимости

Текущая версия overlay/patcher была ранее интегрирована с другим upstream и **ещё не подтверждена как совместимая с ExteraGram**. Не копировать её поверх ExteraGram вслепую. Сначала сверить package paths, classes, resources, Gradle modules, plugin APIs и guarded patch anchors; затем адаптировать небольшими проверяемыми шагами и запускать CI.

## Правила

1. ExteraGram — единственная допустимая основа Abysside.
2. Не добавлять исходники другого Telegram-клиента как альтернативный upstream.
3. Не выполнять глобальный rename `Aurelia` / `exteraless`: часть совпадений — текущие symbol/package references, часть — техническая история.
4. Переименовывать классы/ресурсы только после полного поиска ссылок в overlay, patcher, workflow и upstream; после каждого этапа запускать сборку.
5. Новые user-visible строки — только утверждённое имя/арабская локализация; старые бренды не должны отображаться.
6. Не добавлять API credentials, tokens, keystores, passwords или private keys.
7. Переключатели и экраны не считать работающими без проверки persistence и фактического поведения.
