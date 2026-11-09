# Custom source overlay

Каталог `overlay/` хранит собственные Java/Kotlin-изменения Aurelia по тем же путям, что и закреплённый upstream ExteraGram. Перед сборкой содержимое overlay должно копироваться поверх upstream-дерева.

## Что находится здесь

- `overlay/TMessagesProj/src/main/java/org/telegram/ui/Components/AureliaStyle.java` — общие цвета, типографика и базовые поверхности.
- `AureliaPerformance.java` — политика blur/shimmer с отключением тяжёлых эффектов на старых, low-RAM устройствах и при энергосбережении.
- `AureliaChatSurface.java` — оболочка композера и стилизация его контролов.
- `ActionBar/AureliaTheme.java` — привязка базовой палитры Telegram к палитре Aurelia.
- `app/exteraless/settings/AureliaSettingsActivity.java` — центр управления Aurelia и интеграция доступных переключателей AyuGram.
- `AureliaConfigConflicts.java` — диагностический просмотр пересекающихся ключей конфигурации без автоматического изменения значений.
- `custom/apply_aurelia_patches.py` — точечные изменения upstream-файлов: вход в центр Aurelia, композер, основная навигация, имя приложения и палитра.

## Важные правила

1. Upstream фиксируется отдельным SHA; не редактируй его вручную и не меняй пакет приложения без отдельного решения.
2. Патчи должны иметь проверяемые якоря и завершаться ошибкой, если ожидаемый участок исходника изменился.
3. Новые настройки нельзя считать рабочими только потому, что переключатель отображается: проверяй сохранение значения и фактическое поведение.
4. Не запускай release/final build до проверки overlay и patch script на закреплённом upstream.
5. Не добавляй сюда API HASH, токены, keystore или другие секреты.
