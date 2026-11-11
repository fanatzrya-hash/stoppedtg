# Abysside overlay

В этой папке находятся проверенные ресурсы и исходники, которые patcher переносит в закреплённый исходный checkout.

## Текущее содержимое
- Branding: launcher icon cropped from the user's explicit row 2, column 4 selection in 1000053938(2).png (hooded figure with one glowing eye).
- Navigation model: AbyssideNavigationAction and AbyssideNavigationConfig. This is only the stable action ID registry and validated six-unique-slot storage; UI editor and routing are not connected yet.

## Правила
- Не копировать plugin runtime, Python hooks, DEX loaders или reflection-based navigation.
- Новые исходники добавлять через guarded patcher с SHA-256 проверкой.
- Сохранять upstream navigation callbacks, unread counters, account switching, blur/insets и lifecycle.
- Не считать resource/source overlay реализованной функцией до успешной Android compilation и device acceptance.
