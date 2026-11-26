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


## ExteraGram integration research (2026-11-26)

The official ExteraGram plugin SDK uses Python 3.11 / Chaquopy and permits Java reflection and hooks. Its package installer accepts pure-Python wheels only; ONNX Runtime's Android binary dependency cannot be installed as a normal plugin requirement.

A viable integration route exists through the community DEX-plugin loader pattern: a small Python plugin embeds a Kotlin/Java DEX payload and loads it with `InMemoryDexClassLoader`. This is preferable to assuming the host APK can be rebuilt. Reference implementation: https://github.com/exteraStuff/dexbundle-engine

Important remaining engineering check: ONNX Runtime Android also contains ABI-specific JNI native libraries (`.so`). A DEX payload alone does not package those native libraries. Before claiming a working plugin, implement and test native-library delivery/loading for supported ABIs, then verify ORT can initialize inside ExteraGram's classloader. The current Android library build is only the inference-core prototype, not the final embedded plugin.

The upstream DEX template and current ExteraGram SDK documentation are research references, not dependencies copied into this repository:
- https://plugins.exteragram.app/docs
- https://plugins.exteragram.app/docs/pip
- https://github.com/exteraStuff/dexbundle-engine

## CI result

The latest recorded run compiled the Android library and passed the unit-test task. Artifact upload then failed because the GitHub Actions artifact storage quota was exhausted. This is a storage/publishing failure, not a Gradle compilation or unit-test failure.
