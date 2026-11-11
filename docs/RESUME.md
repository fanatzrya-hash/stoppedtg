# Abysside — точка продолжения работы

Обновлено: 2026-11-11

## Где продолжать
- Репозиторий: `fanatzrya-hash/stoppedtg`
- Ветка: `aurelia/development`
- Последний подтверждённый commit на момент аудита: `6a56a251d71934772ec8697e841b841adfec9629`
- Commit title: `Avoid overwriting native RecyclerView tags`

## Что важно помнить
- Цель: получить реально устанавливаемый APK Abysside, а не просто зелёную проверку.
- APK готов только если Android Build успешен, Upload APK успешен и artifact виден в списке артефактов.
- Не добавлять API ID/hash, Firebase secrets, keystore или пароли в репозиторий.
- Upstream source закреплён в workflow на commit `c83765c4151d50ba514325ddf0a3262769729dc6`.
- Собственные изменения находятся в `custom/overlay/`; скрипт патчей — `custom/apply_aurelia_patches.py`.
- Подробные ошибки: `docs/ISSUE_LOG.md`.
- История изменений и проверок: `docs/WORK_LOG.md`.

## Точка остановки
Android Build #149 завершился ошибкой компиляции Java: в `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaPerformance.java`, методе `shimmerAlphaMax()`, переменная `prefs` объявлена повторно. В CI это проявилось в сгенерированном checkout как `upstream/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaPerformance.java:94`.

### Следующее конкретное действие
Удалить повторное объявление `SharedPreferences prefs = preferences();` перед чтением `effect_strength`, используя уже существующую переменную. Затем проверить Validation и Android Build. Если сборка успешна, отдельно проверить список artifacts и только после этого сообщить о готовом APK.

## Последние CI-запуски
- Android Build #149: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42592784868 — failure, artifact отсутствует.
- Validation #119: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42592784821 — success.

## Статус функций
В текущем CI-кандидате реализованы/подключены собственные элементы интерфейса (графитовая стеклянная поверхность, оформление шапки чата и панели ввода, кнопки, контуры и shimmer-настройки). Полная проверка поведения и установка на устройстве ещё не подтверждены. Не объявлять весь функционал завершённым.
