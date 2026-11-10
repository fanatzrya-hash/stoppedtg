# Abysside — текущий статус

Дата обновления: 2026-11-10  
Репозиторий: `fanatzrya-hash/stoppedtg`  
Ветка: `abysside/exteragram-base`

## Краткий статус

<badge>Очистка завершена — чистая основа ExteraGram</badge>

Активное дерево очищено от несовместимой старой реализации. Оставлена только одна исходная платформа — ExteraGram, проектные требования и пользовательские референсы. Пользовательские функции не объявляются реализованными: их нужно заново внедрить на проверенных API ExteraGram.

## Что выполнено

- Основной `.github/workflows/build-android.yml` заменён на контрольную сборку официального `thebadinteger/exteraGram`.
- Удалены дополнительные workflow; в активном дереве остался один основной workflow.
- Удалён старый patch script, который модифицировал несовместимое дерево исходников.
- Удалена старая Java/Kotlin overlay-реализация и прежние XML-ресурсы.
- Целиком удалён старый package directory с пользовательскими helper/settings-классами, чтобы не сохранять чужой namespace.
- В overlay сохранён один фирменный ресурс `abysside_obsidian_eye.webp`; он пока не подключён к baseline сборке.
- Сохранён исходник технического референса нижней панели и каталоги архивных референсов.
- Переписаны README, START_HERE, PROJECT, STATUS, CHANGELOG, PROJECT_STATE и технические аудиты без старых upstream-инструкций.
- Сохранены требования к стеклянной теме, нижней панели, composer, аккаунтам, приватности и производительности плагинов.

## Текущее техническое состояние

- Единственная база: официальный ExteraGram, upstream `thebadinteger/exteraGram`.
- Текущий временный компилируемый upstream commit: `1ef789d2b3098d35f361988b86286bdfa3299dab` (официальный ExteraGram 12.10.6). Более новый `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480` не компилируется; см. ISSUE-0013.
- `custom/apply_abysside_patches.py` создан и закреплён за точным commit 12.10.6; он накладывает первый branding слой (арабское имя `عيون الهاوية`, иконка), проверяет SHA-256 ресурса и guarded anchors.
- `.github/workflows/build-android.yml` теперь вызывает patcher перед Gradle build и отслеживает `custom/**`. Новый Run `42892227821` завершился success: branding patcher, ARM64 Gradle build и upload artifact прошли.
- Даже после успешной проверки этого этапа APK будет только ExteraGram с брендингом Abysside, а не полная реализация Abysside.
- Собственные функции пока находятся в требованиях и roadmap, а не в активном приложенческом коде.
- Новый upstream 13.1.1: run [42885319247](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42885319247) завершился failure на `:TMessagesProj:compileDebugJavaWithJavac` с 721 Java errors в 17 файлах. Предыдущий официальный upstream 12.10.6: run [42888629423](https://github.com/fanatzrya-hash/stoppedtg/actions/runs/42888629423) завершился success; все 9 основных шагов прошли, ARM64 baseline artifact загружен. Это не Abysside APK и не подтверждение установки на устройстве.
- Установка и проверка на реальном устройстве не выполнены.

## Проверка очистки и CI

- Проверено полное дерево активной ветки: 36 entries; каталогов и файлов исходников других клиентов в активном дереве не найдено.
- В ходе повторной проверки ранее найденные устаревшие упоминания в `docs/PROJECT.md`, `docs/features/FEATURES_AND_ROADMAP_2026-11-10.md`, `PROJECT_STATE.md`, `docs/STATUS.md` и `docs/CHANGELOG.md` исправлены и повторно проверены.
- В `custom/overlay/` нет Java/Kotlin/XML-кода; сохранены один фирменный WebP-ресурс и README. Отдельный guarded patcher находится в `custom/apply_abysside_patches.py`.
- В CompactNavPlus reference обнаружен встроенный DEX payload и reflection loader; файл оставлен только как статический reference, runtime loader не переносить.
- Из Library извлечены и проверены пять архивов старой панели: все оригиналы сохранены в Library, перечислены с SHA-256 в LEGACY_PANEL_ARCHIVES.md.
- Проведена инвентаризация Library: два исторических APK (SHA-256 записаны), три копии сетки иконок оказались побайтно идентичными; 1000053891.jpg проверен как UI-референс; снимки домашнего экрана не добавляются в Git из-за посторонних ярлыков/личных обоев. В v3 исходнике найден отсутствующий import Path; MainTabsActivity.patch не проходит git apply --check.
- Найдено расхождение в записи позиции выбранной иконки (второй ряд, третья/четвёртая колонка); текущую производную не менял.
- В `.github/workflows/` остался только `build-android.yml`, который отдельно клонирует и checkout-ит закреплённый commit официального ExteraGram.
- GitHub Actions run `42885081677` отменён. Он не является успешной проверкой.

## Журнал проблем

- Реестр проблем и мелких замечаний: [docs/issues/ISSUES.md](issues/ISSUES.md).
- Правила ведения реестра: [docs/issues/README.md](issues/README.md).
- В реестре 25 проблем/рисков. ISSUE-0013 переведена с P0 на P1: компилируемая контрольная база 12.10.6 подтверждена run 42888629423, но более новый 13.1.1 остаётся некомпилируемым. ISSUE-0003 и ISSUE-0007 частично закрыты: branding layer успешно собран, feature overlay ещё не реализован. ISSUE-0010: debug signing проверен как Android Debug, release key отсутствует. ISSUE-0024 фиксирует отсутствие Firebase app config для `com.abysside.messenger`; ISSUE-0025 — non-blocking D8/R8 Kotlin metadata warnings.

## Аудит исходной платформы

- Закреплённый commit ExteraGram проверен: `de6e071ac1fdfcaf5a023d7591a90ef0ffcd8480` совпадает с upstream main на момент проверки.
- Проверены Gradle modules, package ID, нижняя навигация, plugin lifecycle и signing config; подробности — `docs/UPSTREAM_AUDIT_2026-11-10.md`.
- Важно: baseline APK использует `com.exteragram.messenger`, а не `com.abysside.messenger`; отдельная установка Abysside ещё не реализована.

## Ближайшие действия

1. Зафиксировать 12.10.6 как временную компилируемую контрольную базу; не объявлять её окончательной без сравнения API и функций.
2. Проверить точный состав APK artifact (package ID, manifest, ABI) и, если возможно, установить на тестовое устройство.
3. Аудировать исходники 12.10.6 для безопасного patcher/overlay: Gradle modules, package names, resources, навигацию и plugin lifecycle.
4. Создать новый собственный overlay в namespace Abysside.
5. Перенести функции по одной: branding, настройки, навигация, composer, приватность, аккаунты, плагины.
6. После каждого небольшого этапа запускать CI и обновлять документацию.
7. Проверить APK и основные сценарии на устройстве.

## Матрица функций

| Функция | Требование | Реализация | Проверка |
|---|---|---|---|
| Брендинг и арабское имя | Зафиксировано | Иконка сохранена; интеграция ожидает реализации | Нет |
| Стеклянная тема | Зафиксировано | Требует реализации на ExteraGram | Нет |
| Нижняя панель на 6 кнопок | Зафиксировано | Требует реализации на ExteraGram | Нет |
| Стеклянный composer | Зафиксировано | Требует реализации на ExteraGram | Нет |
| Скрытие/замок аккаунтов | Зафиксировано | Требует реализации и security audit | Нет |
| Ghost Mode | Зафиксировано | Требует проверки доступных API | Нет |
| Сохранение удалённых/изменённых сообщений | Зафиксировано | Требует проверки доступных API | Нет |
| Диагностика загрузки плагинов | Зафиксировано | Требует реализации на ExteraGram | Нет |
| Профили и безопасный режим плагинов | Зафиксировано | План | Нет |

## Правила обновления

- Не ставить «готово» без доказательства.
- Сборка базовой платформы не равна сборке Abysside.
- При каждой ошибке сохранять фактический лог и точную причину.
- Перед каждым коммитом сверять открытые записи в docs/issues/ISSUES.md.
- Не удалять пользовательские оригиналы и референсы.
- После каждого значимого шага обновлять этот файл и CHANGELOG.

### Последний подтверждённый branded artifact

- Run: `42892227821` — success.
- Artifact: `abysside-branded-arm64-debug`, ID `13798768850`, expires `2026-11-17T20:17:43Z`.
- ZIP SHA-256: `7f31c7907351541515e6dcf8f18fee56d0ddd57b77182458b60320f525479326`.
- APK SHA-256: `3a33c32a7e9ede28c41d71349fc286a8085c2a3ef68b809036d768e95bc77757`; size 256,225,992 bytes.
- APK inspection: label `عيون الهاوية`; selected icon resource present and hash verified; ABI `arm64-v8a`; package ID still `com.exteragram.messenger`; debug certificate is Android Debug.
- No install/launch test on a physical device. This is a branded baseline, not a full Abysside build and not a side-by-side package.

- Следующий кодовый этап: guarded patcher расширен API `GlassTabView.setIconOnly(boolean)` и статическими иконками Saved/Archive/Plugins. В corrected run `42895042462` patcher step уже прошёл success; Gradle build для проверки Java API ещё выполняется. Промежуточный run `42895006190` отменён concurrency до выполнения patcher.
