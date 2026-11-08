# Custom source overlay

Файлы из `overlay/` копируются поверх закреплённого upstream-дерева перед Gradle-сборкой.

Структура повторяет пути исходного проекта. Например:

```
custom/overlay/TMessagesProj/src/main/...
```

попадёт в:

```
upstream/TMessagesProj/src/main/...
```

Так можно хранить наши изменения в собственном репозитории, не дублируя весь тяжёлый upstream с его Git submodules. Не добавляй сюда секреты, keystore, API tokens или приватные конфигурации.

Сейчас overlay пустой: исходный код upstream пока не импортирован, а собственные изменения ещё не внесены.
