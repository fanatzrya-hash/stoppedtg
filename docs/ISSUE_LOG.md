# Abysside — журнал ошибок

Последнее обновление: 2026-11-11  
Репозиторий: `fanatzrya-hash/stoppedtg`  
Рабочая ветка: `aurelia/development`

Правило: каждая ошибка фиксируется отдельной записью с точным файлом, местом, причиной из лога, статусом исправления и проверкой. Закрывать ошибку можно только после успешной проверки.

## Открытые ошибки

### BUG-001 — повторное объявление prefs ломает Java-компиляцию

- **Статус:** исправление подготовлено в исходнике; требуется подтверждение CI.
- **Приоритет:** P0 — блокирует получение APK.
- **Файл:** `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaPerformance.java`
- **Проблемный метод:** `shimmerAlphaMax()`
- **Проблемное место:** повторное объявление `SharedPreferences prefs = preferences();` после того, как такая переменная уже объявлена в начале метода.
- **Сборка:** Android Build #149, run ID `42592784868`.
- **Упавший шаг:** `Build debug APK`, шаг 15.
- **Gradle task:** `:TMessagesProj:compileDebugJavaWithJavac`.
- **Точная причина из лога:** `AureliaPerformance.java:94: error: variable prefs is already defined in method shimmerAlphaMax()`.
- **Следствие:** Gradle завершился с кодом 1; `Upload APK` (шаг 16) пропущен; artifact отсутствует.
- **Исправление:** использовать уже объявленную переменную `prefs` для чтения `effect_strength`; удалить второе объявление, не меняя поведение настроек.
- **Проверка закрытия:** дождаться нового Android Build на commit с исправлением; подтвердить успех Gradle, успешный Upload APK и наличие APK artifact. До этого BUG-001 остаётся открытой.

## Подтверждённые факты

- Подготовка исходников, скриптов патча, JDK, Python, ccache, Gradle, Android SDK и native build tools в Build #149 прошла успешно.
- Validation #119 завершился успешно (8 проверок).
- APK не подтверждён и не должен называться готовым.
- Предупреждения Gradle о deprecated features не были причиной падения; фатальная причина — повторное объявление локальной переменной.

## История исправлений

| Дата | Ошибка | Действие | Результат |
|---|---|---|---|
| 2026-11-11 | BUG-001 | Найден точный дефект в overlay и сопоставлен с compiler log | Исправление запланировано, требуется CI |

BUG-001 исправлена в commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`: повторное объявление удалено, существующая переменная `prefs` используется повторно. Ошибка остаётся в статусе **исправлена в коде / CI-проверка ожидается**. Закрыть её можно только после успешной компиляции и доступного APK artifact.

### Проверка после исправления (2026-11-11)
- Исправление сохранено в commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`.
- Validation #120, run ID `43036510944`: **SUCCESS**, все 8 основных проверок завершились успешно.
- Android Build #251, run ID `43036511152`: **IN_PROGRESS** на последней проверке; выполнялся шаг `Checkout pinned exteraless source` (шаг 3). Gradle и Upload APK ещё не запускались.
- BUG-001: **исправлена в исходнике, ожидает подтверждения Android Build**.
- Build run: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43036511152
- Validation run: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43036510944


### BUG-002 — установка Ccache блокирует сборку при сбое DNS/Ubuntu mirror
- **Статус:** исправление CI внесено; требуется новый успешный build.
- **Приоритет:** P0 — блокирует запуск Gradle.
- **Файл:** `.github/workflows/build-android.yml`
- **Упавший шаг:** `Set up Ccache` (шаг 10) в Android Build #251, run ID `43036511152`.
- **Причина из логов:** action `hendrikmuhs/ccache-action@v1.2.23` пытался установить ccache через apt; runner не смог разрешить `azure.archive.ubuntu.com`: `Temporary failure resolving 'azure.archive.ubuntu.com'`; apt завершился кодом 100.
- **Последствие:** Gradle, Android SDK, Build debug APK и Upload APK были пропущены. Artifact отсутствует.
- **Исправление:** удалён необязательный Ccache action и неиспользуемые CCACHE env-переменные. Кэш оптимизации не должен блокировать сборку APK.
- **Commit исправления:** `5fb082bbde280705041e312d59d326c56f3b6db5`.
- **Проверка закрытия:** новый Android Build должен пройти setup, Gradle assembleDebug и Upload APK; проверить фактический artifact.

### Проверка BUG-002 после исправления (2026-11-11)
- Android Build #252, run ID `43042776842`, commit `5fb082bbde280705041e312d59d326c56f3b6db5`: **IN_PROGRESS**.
- На последней проверке выполнен checkout конфигурации, выполняется шаг 3 `Checkout pinned exteraless source`; все последующие шаги, включая Gradle и Upload APK, ожидают.
- Artifact пока не опубликован (сборка ещё не дошла до upload).
- Проверка Validation на commit `5fb082bb...` в списке последних запусков пока не обнаружена; предыдущий Validation #120 относится к commit `62fb6d4...`.
- BUG-002 остаётся открытой до успешного Build #252 с artifact.
