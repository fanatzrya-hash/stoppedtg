# Abysside overlay

В этой папке находятся проверенные ресурсы и исходники, которые patcher переносит в закреплённый исходный checkout.

## Текущее содержимое
- branding: выбранная иконка Abysside в drawable-nodpi.
- navigation model: AbyssideNavigationAction и AbyssideNavigationConfig. Это только стабильные action IDs и безопасное хранение шести уникальных слотов; UI editor и routing ещё не подключены.

## Правила
- Не копировать plugin runtime, Python hooks, DEX loaders или reflection-based navigation.
- Новые исходники добавлять через guarded patcher с SHA-256 проверкой.
- Сохранять upstream navigation callbacks, unread counters, account switching, blur/insets и lifecycle.
- Не считать resource/source overlay реализованной функцией до успешной Android compilation и device acceptance.
