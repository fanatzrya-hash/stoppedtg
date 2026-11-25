# AutoCorrect — локальное восстановление русской пунктуации

Это отдельный инженерный модуль для ExteraGram. Он не отправляет текст сообщений в сеть и не использует внешние AI API.

## Реализация

- Модель: `ekhodzitsky/rupunct-small-onnx`, INT8 ONNX, MIT.
- Входы: `input_ids`, `attention_mask`, `token_type_ids`.
- Выход: `logits[1, sequence, 33]`.
- Декодирование: первая WordPiece-подчасть каждого слова; 3 режима регистра × 11 пунктуационных классов.
- Runtime: ONNX Runtime Android.
- Токенизатор: локальный WordPiece по `tokenizer.json` (словарь и специальные токены берутся из файла модели).
- Содержимое сообщений обрабатывается только в памяти устройства.

## Статус

**Прототип ядра, не готовый ExteraGram-плагин.** Этот репозиторий пока не содержит исходного AutoCorrect-плагина пользователя и не подтверждает интеграцию в поле ввода Telegram. Для неё требуется отдельный bridge в установленную сборку ExteraGram: Python SDK сам по себе не поддерживает бинарные Python wheels, поэтому ONNX Runtime должен быть добавлен как Android native dependency в APK/DEX-компонент.

## Файлы модели

Поместить в каталог приложения `files/autocorrect/`:
- `rupunct_small_int8.onnx`
- `tokenizer.json`
- `config.json`

Исходная модель: https://huggingface.co/ekhodzitsky/rupunct-small-onnx

Сеть нужна только для первоначальной доставки файлов модели. После установки все вызовы инференса локальные. Загрузчик/проверка SHA-256 и UI установки модели ещё не реализованы.

## Сборка

Из каталога `autocorrect/android`:
```bash
./gradlew testDebugUnitTest assembleRelease
```

## Ограничения первого прототипа

- Токенизатор реализует WordPiece для текстовых слов и сохранение специальных фрагментов; он ещё не прошёл parity-тест против официального Rust/Hugging Face tokenizer.
- Разбиение длинных сообщений и выбор центральных предсказаний реализованы в ядре, но требуют оценки на размеченном корпусе.
- Юнит-тесты проверяют постобработку и декодирование, а не качество модели.
- Ни одна метрика «качества как Яндекс Клавиатура» пока не заявляется.


CI is configured to compile the Android library and execute JVM unit tests on every relevant branch update.
