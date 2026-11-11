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


## Обновление после исправления
- BUG-001 исправлена в исходнике commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`.
- Изменён только `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaPerformance.java`: удалено повторное объявление `prefs`.
- Следующий шаг: проверить автоматические GitHub Actions runs для этого commit, дождаться Validation и Android Build; сверить все шаги и наличие artifact.
- Не закрывать BUG-001 и не объявлять APK готовым до успешного Gradle, Upload APK и подтверждённого artifact.


## Актуальное состояние CI (2026-11-11)
- Исправление BUG-001 в commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`.
- Validation #120: **успешно**, run https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43036510944.
- Android Build #251: **выполняется**, run https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43036511152.
- На последней проверке Build выполнял checkout закреплённого upstream; Gradle и Upload APK ещё не стартовали.
- После продолжения сначала перепроверить run #251 и его job steps. Затем проверить artifacts. Не объявлять APK готовым без artifact.


## Служебная фиксация актуального HEAD
- README дополнен ссылками на этот handoff, журнал ошибок и журнал работ.
- Последний commit ветки на момент фиксации документации: `ed0d1072cf3455fe6e7cd292a2a845ab2bbe0521` (README/docs only; не меняет исходник исправления).
- Исходный код исправления BUG-001 находится в commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`.


## Новая точка продолжения — CI Ccache
- BUG-001: повторное объявление `prefs` устранено в исходнике commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`; Validation #120 успешен.
- Android Build #251 затем упал не на Java, а на шаге `Set up Ccache`: DNS failure при установке пакета ccache через Ubuntu apt mirror. Gradle не запускался.
- BUG-002 исправлена в workflow commit `5fb082bbde280705041e312d59d326c56f3b6db5`: Ccache отключён как необязательная оптимизация, мешавшая сборке.
- Следующий шаг: проверить Build run, созданный commit `5fb082bb...`; подтвердить Gradle, Upload APK и artifact. APK пока не подтверждён.

## Текущая сборка после устранения Ccache
- Commit с изменением workflow: `5fb082bbde280705041e312d59d326c56f3b6db5`.
- Android Build #252: `IN_PROGRESS`, run https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43042776842.
- На последней проверке выполняется шаг 3 `Checkout pinned exteraless source`; Gradle и Upload APK pending.
- Validation run для данного commit пока не найден; предыдущий Validation #120 относится к предыдущему commit.
- Продолжить с проверки шагов Build #252; после завершения проверить artifact list. APK не готов/не подтверждён.
