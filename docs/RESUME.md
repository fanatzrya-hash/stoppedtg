# Abysside — точка продолжения работы

Обновлено: 2026-11-11 14:55 UTC

## Репозиторий и ветка
- Репозиторий: `fanatzrya-hash/stoppedtg`.
- Ветка: `aurelia/development`.
- HEAD на момент записи: `03361ecaacf54a8cd1fb4019b80253d1a3af1b22`.
- Build candidate SHA: `5fb082bbde280705041e312d59d326c56f3b6db5`.
- Upstream ExteraGram pinned SHA: `c83765c4151d50ba514325ddf0a3262769729dc6`.

## Главная цель
Получить реально устанавливаемый Abysside APK, затем продолжить разработку до функционально полноценного приложения. Зелёный validation workflow сам по себе не означает, что APK собран.

## Документы
- Ошибки и исправления: `docs/ISSUE_LOG.md`.
- История работ: `docs/WORK_LOG.md`.
- Спецификация и незавершённые функции: `custom/AURELIA_UI_SPEC.md`.

## Точка продолжения — Android Build #252
- Run: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43042776842
- Run ID: `43042776842`.
- На 2026-11-11 14:55 UTC job `130598681058` находится `in_progress`.
- Успешные шаги: checkout конфигурации, checkout pinned upstream, overlay, py_compile patch script, apply guarded patches, JDK 21, Python 3.11, Chaquopy setup, Gradle setup.
- Текущий шаг: `Set up Android SDK`.
- Ожидают: Install native build tools, Configure Android SDK, Build debug APK, Upload APK.
- Artifact list пока пуст; upload ещё не достигнут.
- Первое действие при продолжении: обновить состояние run #252, затем проверить все steps, failure logs и artifacts.

## Исправления
- BUG-001: повторное объявление `prefs` в `AureliaPerformance.shimmerAlphaMax()` исправлено commit `62fb6d4a014d7b591ce97ef5dda25fdc0772f5bf`; Validation #120 успешен. Полное закрытие зависит от compile/build.
- BUG-002: Ccache action удалён из `.github/workflows/build-android.yml`, commit `5fb082bbde280705041e312d59d326c56f3b6db5`; Build #252 проверяет это исправление.
- DOC-001: журналы были устаревшими; синхронизированы с текущей точкой CI.

## Архитектура изменений
- Собственные файлы: `custom/overlay/`, повторяют пути upstream.
- Patch script: `custom/apply_aurelia_patches.py`; использует точные якоря и должен останавливаться при несовпадении.
- Workflow копирует overlay поверх закреплённого upstream и запускает guarded patch script.
- Не менять pinned upstream без явного обоснования.
- Не добавлять API ID/hash, Firebase credentials, keystore или пароли.

## Оставшиеся задачи из спецификации
- Довести composer до отдельных контролов, не ломая native Telegram handlers.
- Проверить floating navigation на компактных и широких экранах.
- Профильные stats и media/group cards.
- Проверить tag/preview overlap и safe areas.
- Унифицировать контекстные меню, реакции, поиск, звонки, dialogs, bottom sheets, login и notifications.
- Доделать UI разрешения реальных конфликтов настроек.
- Проверить Android 13 и более старые/low-RAM устройства.
- Проверить avatar editor/upload и заменить preview atlas 64px на high-resolution.
- Оптимизировать plugin startup только после реальных timing-замеров rescan, Python loader и native hooks.

## Правила продолжения
1. Не считать feature готовой без проверки её реального поведения.
2. При каждой ошибке добавить запись в ISSUE_LOG с точным файлом/шагом/причиной и исправлением.
3. После каждого существенного изменения обновлять WORK_LOG и RESUME.
4. Не запускать ручные повторные сборки без необходимости; использовать автоматические CI runs от коммитов.
5. APK выдавать только при успешном upload и наличии artifact; после этого отдельно отметить, что device install ещё не проверен.


## Самое свежее состояние Build #252
- Android SDK setup: SUCCESS.
- `Install native build tools`: `in_progress`.
- `Configure Android SDK`, `Build debug APK`, `Upload APK`: pending.
- Artifact пока отсутствует. Сначала дождаться этой сборки, не запускать новую поверх неё.


## Новое исправление сборки — BUG-003
- Build #252 упал на apt install nasm из-за DNS недоступности Ubuntu mirror; Gradle не стартовал.
- Проверен pinned upstream: ARM64 использует NDK ASM; NASM нужен только для x86/x86_64 пути.
- В `.github/workflows/build-android.yml` установка NASM теперь условная для `universal` и `x86_64`; default ARM64 не обращается к apt.
- Исправление: commit `a168dc2906da12d221458cdd1a4f8f609fdb08c9`.
- Следующее действие: проверить автоматически запущенный build на этом commit. Требуются Gradle assembleDebug, Upload APK и реальный artifact.


## Текущий build candidate #253
- Workflow fix commit: `a168dc2906da12d221458cdd1a4f8f609fdb08c9`.
- Android Build #253: https://github.com/fanatzrya-hash/stoppedtg/actions/runs/43050460442
- Run ID `43050460442`, job ID `130625822652`, статус `in_progress`.
- На последней проверке выполняется checkout pinned upstream; все остальные шаги ожидают.
- Следом проверить conditional NASM step: для default `arm64-v8a` он должен быть skipped. Gradle build и APK artifact пока не подтверждены.
