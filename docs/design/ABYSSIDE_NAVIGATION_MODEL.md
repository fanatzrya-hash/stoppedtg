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


## 2026-11-11 — implementation checkpoint and confirmed native routes

### Added source model (not yet UI)
- Overlay source: custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/abysside/AbyssideNavigationAction.java.
- Overlay source: custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/abysside/AbyssideNavigationConfig.java.
- Stable IDs: chats, contacts, feed, calls, settings, profile, saved, archive, plugins.
- Config validates exactly six unique actions and persists them in the isolated SharedPreferences file abysside_navigation, key slot_actions_v1. Invalid/missing data falls back to a safe default; no existing upstream preferences are overwritten.
- Patcher copies both source files only after SHA-256 verification. Current build run #264 is compiling this source model.
- UI editor, MainTabsActivity integration and action routing are not implemented yet.

### Confirmed native fragment construction
- MainTabsActivity.createBaseFragmentAt currently maps the 3/4 native ViewPager pages to Chats, either Contacts or Feed, either Calls or Settings, and Profile.
- ContactsActivity(Bundle), CallLogActivity(Bundle), SettingsActivity(Bundle), ProfileActivity(Bundle, ...) and FeedActivity(Bundle) are existing native destinations.
- Profile requires current account client user ID plus my_profile=true and hasMainTabs flag.
- Saved Messages uses ChatActivity(Bundle) with user_id=current account client user ID and checkCanOpenChat before presenting.
- Archive uses DialogsActivity(Bundle) with folderId=1.
- FeedActivity.presentFeed(MainTabsActivity) handles the tablet right-layout path; otherwise it presents FeedActivity.
- PluginsActivity is the existing first-party plugin manager fragment. Its class is com.exteragram.messenger.plugins.ui.PluginsActivity in the pinned source; this is a host-specific implementation detail, not an Abysside package name.
- MainTabsActivityControllerImpl is an inner class that synchronizes parent tab visibility and account selector; child fragments that support it should receive a controller tied to their slot index.

### Important issue found during source review
- MainTabsLayout measures every visible GlassTabView through measureTextWidth(). GlassTabView.measureTextWidth() measures textView text even if the TextView is GONE.
- The current first setIconOnly implementation only hides the TextView; it does not clear/store the label. Thus the icon-only API compiles but does not yet produce correct equal-width icon-only slots and is not reversible safely after a later setText call.
- Before invoking the API, update it to preserve the original label, clear the measured text while icon-only, retain future setText updates in the saved label, restore it when icon-only is disabled, and center image/avatar in both modes.
- MainTabsLayout.checkVisualWidth() casts child views to GlassTabView; custom slot views must remain GlassTabView or the layout implementation must be deliberately adapted.

### Integration direction
- Use six real ViewPager destinations, not six icons mapped onto the existing 3/4-page indexToPosition() collisions.
- Build six GlassTabView instances from the validated action list; preserve a separate mapping from slot index to action ID.
- Update unread counters, contacts permission badge, swipe selection, start page, back-to-Chats behavior, bottom insets, blur, FAB/update offsets, tablet layout, account switching and page recreation together.
- Default action preset must reflect the native visible choice: Feed takes precedence when enabled, otherwise Contacts; Calls when enabled, otherwise Settings; plus Chats, Profile, Saved and Archive. Plugins remains available as a replacement action in the editor. Do not use Contacts when Feed is enabled because the native tab visibility logic gives Feed precedence.


## Follow-up — icon-only sizing correction and current CI

- Run #264 compiled the initial model but did not test visible panel behavior.
- Source commit `54e326cd6ad22c80a855f15ed058fa45095d2b37` updates the patcher to add reversible icon-only state: hidden text is cleared so GlassTabView.measureTextWidth returns zero; later setText calls update the stored label; disabling icon-only restores the label and normal tab style.
- Default actions now choose Feed over Contacts whenever Feed is enabled, matching native visibility precedence.
- Run #265 `43061326109` is queued; do not declare the layout fixed until its Android build succeeds and the panel is actually wired into MainTabsActivity.
