# AutoCorrect — локальное восстановление русской пунктуации

Ветка содержит Python-плагин AutoCorrect 6.2 и экспериментальное локальное Kotlin/ONNX-ядро. Python-плагин не требует API-ключей и автоматически проверяет орфографию через бесплатный Яндекс Спеллер, а пунктуацию — локальными правилами. Для проверки орфографии требуется интернет; автономная нейросетевая модель пока не подключена к плагину.

## Реализация

- Модель: `ekhodzitsky/rupunct-small-onnx`, INT8 ONNX, MIT.
- Входы: `input_ids`, `attention_mask`, `token_type_ids`.
- Выход: `logits[1, sequence, 33]`.
- Декодирование: первая WordPiece-подчасть каждого слова; 3 режима регистра × 11 пунктуационных классов.
- Runtime: ONNX Runtime Android.
- Токенизатор: локальный WordPiece по `tokenizer.json` (словарь и специальные токены берутся из файла модели).
- Содержимое сообщений обрабатывается только в памяти устройства.

## Статус

**Частичная реализация.** Исходный AutoCorrect 5.2 сохранён как основа и переработан в `autocorrect/plugin/AutoCorrect.plugin` (версия 6.2.0). Плагин сохраняет два режима отправки и фоновую обработку в режиме вставки. API-ключи и внешние AI-провайдеры удалены. Автоматическая интеграция Kotlin/ONNX-ядра в этот Python-плагин пока не выполнена. Для неё требуется отдельный bridge в установленную сборку ExteraGram: Python SDK сам по себе не поддерживает бинарные Python wheels, поэтому ONNX Runtime должен быть добавлен как Android native dependency в APK/DEX-компонент.

## Файлы модели

Поместить в каталог приложения `files/autocorrect/`:
- `rupunct_small_int8.onnx`
- `tokenizer.json`
- `config.json`

Исходная модель: https://huggingface.co/ekhodzitsky/rupunct-small-onnx

При первом запуске Android-ядро загружает три публичных файла модели по HTTPS в приватный каталог приложения. ONNX-файл сверяется по SHA-256; загрузка идёт во временный файл и переносится на место только после проверки. Последующие запуски используют локальную копию без сети. Вызов `AutoCorrectEngine.load()` выполняет загрузку синхронно, поэтому его нужно вызывать только из фонового потока.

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

Important remaining engineering check: ONNX Runtime Android also contains ABI-specific JNI native libraries (`.so`). A DEX payload alone does not package those native libraries. Before claiming a working plugin, implement and test native-library delivery/loading for supported ABIs, then verify ORT can initialize inside ExteraGram's classloader. The current Android library build is only the inference-core prototype, not yet wired to the Python plugin.

The upstream DEX template and current ExteraGram SDK documentation are research references, not dependencies copied into this repository:
- https://plugins.exteragram.app/docs
- https://plugins.exteragram.app/docs/pip
- https://github.com/exteraStuff/dexbundle-engine

## CI result

The latest recorded run compiled the Android library and passed the unit-test task. Artifact upload then failed because the GitHub Actions artifact storage quota was exhausted. This is a storage/publishing failure, not a Gradle compilation or unit-test failure.


## Python plugin 6.2

Source: [AutoCorrect.plugin](plugin/AutoCorrect.plugin)

- Original plugin UI and both sending modes are retained.
- No API keys, provider selection, or account setup.
- Links, mentions, hashtags, code, profanity and listed slang are masked before external correction.
- In review-before-send mode, correction runs on a background thread; the user can review and edit the inserted result before sending.
- The free Yandex spelling service needs internet access but no API key. Ordinary message text is sent to Yandex after listed protected fragments are masked.
- Punctuation is currently handled by on-device rules. The RUPunct neural model is not yet integrated into the Python plugin.

CI runs Python syntax validation and regression tests for spelling suggestions, protected-token restoration, punctuation rules, and fallback when the spelling service times out. Passing those tests does not establish punctuation quality on real conversations or successful execution inside an Android ExteraGram client.


## Neural punctuation integration

The ExteraGram Python plugin now loads a Kotlin DEX bridge. The bridge runs the RUPunct ONNX model locally for punctuation and casing; the spelling stage remains the keyless Yandex Speller fallback. The first activation downloads the model and the matching ONNX Runtime Android native libraries into private app storage, verifies the Maven AAR checksum, then keeps both locally for subsequent offline punctuation inference.

The installable file is generated by the Android workflow at `autocorrect/dist/AutoCorrect.plugin`. The plain source file under `autocorrect/plugin/` is not the installable build because it does not contain the generated DEX payload.
