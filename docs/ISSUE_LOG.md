# Abysside — журнал ошибок

Последнее обновление: 2026-11-11
Репозиторий: `fanatzrya-hash/stoppedtg`
Ветка: `aurelia/development`

Правило: фиксировать даже небольшие ошибки и несоответствия. Для каждой записи указывать точный файл/шаг, доказанную причину, исправление и критерий закрытия. Не придумывать причины без лога.

## Открытые блокеры

### BUG-001 — повторное объявление prefs в Java

- Приоритет: P0.
- Файл: `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaPerformance.java`.
- Метод: `shimmerAlphaMax()`.
- Причина: переменная `prefs` объявлялась повторно в одном методе.
- Подтверждение: Android Build #149, run `42592784868`, Gradle task `:TMessagesProj:compileDebugJavaWithJavac`; compiler log: `variable prefs is already defined in method shimmerAlphaMax()`.
- Исправление: commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`; удалено повторное объявление, используется существующая переменная.
- Validation #120 (`43036510944`) прошёл успешно (8 проверок).
- Статус: исправлено в исходнике; полное закрытие ожидает подтверждения компиляции в Build #252 и последующего успешного APK upload.

### BUG-002 — Ccache action блокировал build при DNS/apt outage

- Приоритет: P0.
- Файл: `.github/workflows/build-android.yml`.
- Причина: `hendrikmuhs/ccache-action@v1.2.23` устанавливал ccache через apt; runner не разрешил `azure.archive.ubuntu.com`, apt завершился кодом 100.
- Подтверждение: Android Build #251, run `43036511152`; Gradle и upload были пропущены.
- Исправление: удалены необязательный Ccache action и связанные CCACHE env vars. Кэш не должен быть блокирующим этапом.
- Commit: `5fb082bbde280705041e312d59d326c56f3b6db5`.
- Статус: изменение workflow внесено; требуется успешный build и artifact.

## Документационные дефекты

### DOC-001 — журналы и handoff содержали устаревшую точку остановки

- Приоритет: P1 (риск неверного продолжения после очистки контекста).
- Файлы: `docs/ISSUE_LOG.md`, `docs/WORK_LOG.md`, `docs/RESUME.md`.
- Причина: записи продолжали указывать Build #251/#252 на старых шагах, хотя CI уже продвинулся; RESUME ссылался на старый commit `6a56a251...`, хотя ветка содержала более поздние исправления.
- Исправление: синхронизировать три документа с фактическим HEAD и последним состоянием job; не считать промежуточные шаги завершёнными.
- Статус: исправляется этой записью; проверить commit каждого документа.

## Текущая проверка сборки

- Android Build #252: run `43042776842`, commit сборки `5fb082bbde280705041e312d59d326c56f3b6db5`.
- Проверено: checkout конфигурации и закреплённого upstream, overlay, `py_compile`, применение guarded patches, JDK 21, Python 3.11, Chaquopy, Gradle setup — SUCCESS.
- На 2026-11-11 14:55 UTC выполняется `Set up Android SDK`; native build tools, SDK configuration, Gradle assembleDebug и Upload APK ещё pending.
- Artifact list Build #252 пуст на этой проверке, поскольку upload ещё не выполнялся.
- APK не подтверждён и не готов к выдаче.

## Правила закрытия
1. Ошибка сборки закрывается только после исправления и успешного соответствующего CI шага.
2. APK считается полученным только при успешных Gradle assembleDebug, Upload APK и наличии скачиваемого artifact.
3. Физическая установка/запуск — отдельная проверка, не подменяется CI.


## Обновление Build #252 — 2026-11-11
- Шаг `Set up Android SDK` завершился успешно.
- Текущий шаг: `Install native build tools` — `in_progress`.
- `Configure Android SDK`, `Build debug APK`, `Upload APK` пока pending.
- Artifact ещё отсутствует; сборка не завершена.
