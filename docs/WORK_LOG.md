# Abysside — журнал работ

Последнее обновление: 2026-11-11  
Репозиторий: `fanatzrya-hash/stoppedtg`  
Ветка: `aurelia/development`

## Правила ведения журнала

1. Записывать каждое изменение: цель, файлы, commit SHA, результат проверки.
2. Записывать каждую ошибку в `ISSUE_LOG.md` с точным путём и причиной из лога.
3. Не отмечать задачу завершённой без проверки.
4. Не считать приложение готовым без доступного APK artifact.
5. Не добавлять Telegram API ID/hash, Firebase secrets, keystore или пароли в Git.
6. После каждого существенного изменения обновлять `RESUME.md`.

## 2026-11-11 — восстановление контекста и аудит сборки

### Репозиторий и состояние
- Проверен приватный репозиторий `fanatzrya-hash/stoppedtg`.
- Рабочая ветка: `aurelia/development`.
- Последний commit ветки: `6a56a251d71934772ec8697e841b841adfec9629` — `Avoid overwriting native RecyclerView tags`.
- Commit изменял `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaChatSurface.java`: удалена запись служебной строки в RecyclerView tag, чтобы не перезаписывать нативные теги.

### CI-аудит
- Android Build #149, run ID `42592784868`: FAILURE.
- Validation #119: SUCCESS, 8 проверок.
- В Build #149 шаги 1–14 прошли; шаг 15 `Build debug APK` упал; шаг 16 `Upload APK` пропущен.
- Gradle task: `:TMessagesProj:compileDebugJavaWithJavac`.
- Точная причина: повторное объявление `prefs` в `AureliaPerformance.shimmerAlphaMax()`, строка 94.
- Список artifacts Build #149 пуст.
- Ссылка на build: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42592784868
- Ссылка на validation: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42592784821

### Найденный исходник
- Ошибка находится в собственном overlay-файле `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaPerformance.java`.
- Этот файл копируется в upstream на шаге `Apply project overrides`, поэтому лог показывает путь внутри временной папки runner `upstream/...`, но исправлять нужно именно файл в нашем репозитории.
- В методе `shimmerAlphaMax()` переменная `prefs` объявлена в начале метода и ошибочно объявлена второй раз перед чтением `effect_strength`.
- Безопасное исправление: удалить второе объявление и использовать существующую переменную.

### Дизайн/функциональные решения, уже отражённые в коде
- Графитовая/тёмная визуальная база, glass surfaces, капсульная панель чата, оформление composer-кнопок и заголовка.
- Shimmer profiles и strength управляются настройками `aurelia_ui`.
- Сохранение нативных обработчиков Telegram для кнопок отправки, микрофона и вложений.
- Изменения интерфейса накладываются на закреплённую upstream-базу через `custom/overlay` и `custom/apply_aurelia_patches.py`.

### Следующие работы по приоритету
1. Исправить BUG-001 в overlay.
2. Проверить validation workflow и новый Android Build, вызванный изменением исходника.
3. Подтвердить Upload APK и наличие artifact.
4. После получения APK — проверить установку/запуск на реальном Android-устройстве.
5. Продолжить аудит и реализацию функций Abysside; документировать каждый файл и проверку.


## 2026-11-11 — исправление BUG-001
- Файл: `custom/overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaPerformance.java`.
- Изменение: удалено повторное `SharedPreferences prefs = preferences();` в `shimmerAlphaMax()`; повторно используется переменная, объявленная выше.
- Commit: `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`.
- Результат на момент записи: исходник исправлен и сохранён в ветке; CI-проверка должна подтвердить исправление. APK пока не подтверждён.


## 2026-11-11 — проверка CI после исправления
- Новый commit с исправлением: `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`.
- Validation #120 (`43036510944`) завершился успешно: все 8 основных шагов пройдены.
- Android Build #251 (`43036511152`) запущен автоматически после изменения overlay. При последней проверке выполнялся шаг 3 `Checkout pinned exteraless source`; Gradle ещё не стартовал.
- Повторная ручная сборка не запускалась; наблюдается автоматический push-triggered run.


## 2026-11-11 — устранение блокировки Ccache в CI
- Android Build #251 завершился FAILURE на шаге 10 `Set up Ccache`; лог подтвердил временную DNS-ошибку Ubuntu apt mirror, а не ошибку Java/Gradle.
- Шаги Gradle, SDK, APK build и upload были пропущены; artifacts отсутствуют.
- В `.github/workflows/build-android.yml` удалён необязательный `hendrikmuhs/ccache-action@v1.2.23` и связанные CCACHE env vars. Это устраняет внешнюю apt-зависимость на критическом пути сборки.
- Commit: `5fb082bbde280705041e312d59d326c56f3b6db5`.
- Следующее действие: проверить автоматически запущенный build на новом commit; анализировать дальнейшие ошибки по реальным логам.

## 2026-11-11 — Android Build #252
- После исправления workflow commit `5fb082bbde280705041e312d59d326c56f3b6db5` автоматически стартовал Android Build #252 (`43042776842`).
- На последней проверке run находится `in_progress`; выполняется шаг 3 checkout закреплённого upstream. Gradle и Upload APK ещё не запускались.
- Ссылка: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43042776842
- Validation для этого commit в последнем списке runs не обнаружен; не приписывать к нему старый Validation #120.
