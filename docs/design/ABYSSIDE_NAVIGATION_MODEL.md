# Abysside — модель нижней навигации

Статус: архитектурный план, не реализация.
Upstream baseline для анализа: ExteraGram commit 1ef789d2b3098d35f361988b86286bdfa3299dab (12.10.6).

## Цель пользователя

- Сохранить узнаваемую структуру ExteraGram, не заменять приложение глобальным редизайном.
- Нижняя панель — шесть настраиваемых слотов, только иконки.
- Пользователь может менять порядок и назначать действия.
- Визуальный стиль: прозрачное стекло с blur и глубиной, холодная серебристо-голубая окантовка, мягкие блики и внутреннее свечение; активная кнопка должна иметь ясную подсветку.
- Иконки функциональные, без подписей.
- Появление/скрытие синхронизировать со штатной навигацией; учесть запрошенное скрытие при прокрутке.
- Панель должна корректно учитывать blur, нижние insets, FAB, bulletin/update overlays и планшетный layout.

## Подтверждённое поведение ExteraGram 12.10.6

Исходники:
- TMessagesProj/src/main/java/org/telegram/ui/MainTabsActivity.java
- TMessagesProj/src/main/java/org/telegram/ui/MainTabsLayout.java
- TMessagesProj/src/main/java/org/telegram/ui/Components/glass/GlassTabView.java
- TMessagesProj/src/main/java/com/exteragram/messenger/utils/ui/MainTabsUiHelper.java

MainTabsActivity.createView() создаёт шесть GlassTabView, но текущая система не показывает шесть независимых destinations:
- Contacts и Feed взаимоисключающие.
- Calls и Settings взаимоисключающие.
- getTabsCount() возвращает 3 или 4 страницы ViewPager.
- indexToPosition() отображает несколько визуальных вкладок на одну страницу.
- selectTab() выбирает все views, чья page position совпадает.
- onTabClicked() переводит индекс в ViewPager position; это не универсальный action router.

Штатная геометрия:
- Material 3: 64dp высота.
- Legacy: 72dp высота.
- FAB offset: 64dp.
- MainTabsLayout сам измеряет ширину по text metrics, использует несколько проходов размера текста и отступов.
- MainTabsUiHelper управляет нижним inset, blur/stroke bounds, radius и layout style.
- MainTabsActivity дополнительно синхронизирует visibility, alpha, clickability, fade view, update overlay и blur invalidation.

## Предлагаемая модель

Не менять indexToPosition() так, чтобы несколько действий продолжали маскироваться под одну страницу. Ввести отдельный реестр действий и выбранного слота.

### Action registry

Базовый список возможных действий:
- CHATS
- CONTACTS
- FEED
- CALLS
- SETTINGS
- PROFILE
- SAVED
- ARCHIVE
- PLUGINS

В панели всегда ровно шесть слотов. Конфигурация хранит стабильные action IDs, а не индексы Java views. Порядок меняется отдельно от типа действия. Дубли одного action запрещены, пока не появится осознанное требование разрешить дубли.

Конкретный default preset и порядок не зафиксированы: не угадывать, какие именно шесть действий пользователь хочет видеть. Все девять действий доступны в редакторе слотов; пользователь выбирает шесть.

### Routing

- CHATS, CONTACTS, FEED, CALLS, SETTINGS, PROFILE используют проверенные native destinations и account-aware APIs ExteraGram.
- SAVED открывает Saved Messages для текущего аккаунта.
- ARCHIVE открывает folder 1 штатного DialogsActivity.
- PLUGINS открывает com.exteragram.messenger.plugins.ui.PluginsActivity (у 12.10.6 есть no-arg constructor).
- Для direct-fragment actions проверить back stack, сохранение выбранного слота и поведение после переключения аккаунта.
- Нельзя предполагать, что каждый fragment поддерживает постоянную видимость родительской панели. Проверять MainTabsActivityController и штатные callbacks по конкретному типу.

### Icon-only presentation

GlassTabView уже имеет:
- setText(CharSequence)
- setTabAnimation(TabAnimation)
- статические/анимированные варианты TabAnimation
- MainTabsLayout.Tab text measurement.

В enum уже присутствуют native icons для Chats, Contacts, Calls, Settings и Feed. В ресурсах 12.10.6 найдены msg_saved, msg_archive, msg_plugins. Но textView и imageView приватные, а штатный tab style позиционирует иконку относительно текстовой подписи.

Безопасный следующий шаг — добавить небольшой публичный API setIconOnly(boolean) в GlassTabView, который:
1. скрывает label без reflection;
2. центрирует icon в hit target;
3. сохраняет selected indicator, counter, premium badge и анимацию;
4. корректно работает в Material 3 и legacy режимах;
5. не меняет существующие native tabs, если метод не вызван.

Если API нельзя добавить узким guarded patch, создать отдельный AbyssideNavigationItemView, используя те же цвета/анимации/blur contracts.

## Конфигурация и безопасность

- Хранить шесть action IDs в отдельном namespace Abysside, не перезаписывать ExteraGram preferences.
- Валидировать ровно шесть уникальных слотов и наличие action handler до применения.
- Если конфигурация повреждена или action больше не поддерживается, безопасно восстановить последний валидный preset и записать диагностическую ошибку.
- Не терять штатные account switcher и unread counters.
- Не переносить DEX/reflection loader из plugin reference.

## План реализации

1. После успешной CI-проверки текущего branding patcher добавить setIconOnly(boolean) и новые статические TabAnimation enum values.
2. Добавить AbyssideNavigationAction registry с шестью slot models и девятью разрешёнными actions.
3. Реализовать routing отдельно от ViewPager index mapping.
4. Подключить persistent config и editor порядка/действий в настройках Abysside.
5. Синхронизировать visibility, blur, insets, FAB/bulletin offsets, update overlay, account switching и tablet layout.
6. Проверить сценарии: 3/4 native destinations, 6 visible custom slots, скрытие/показ системных вкладок, Saved/Archive/Plugins, смена аккаунта, rotation/recreation, back stack, tablet, разные нижние inset/navigation modes.
7. Запустить CI и проверить artifact; затем проверить на устройстве.

## Не считать готовым

Ни один пункт выше пока не является реализованной функцией. Текущий patcher реализует только branding layer. Этот документ фиксирует архитектуру, чтобы не переносить старый семислотовый panel draft и не ломать navigation model ExteraGram.
