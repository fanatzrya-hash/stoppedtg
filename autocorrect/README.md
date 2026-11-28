# AutoCorrect

AutoCorrect is an ExteraGram plugin for automatic Russian spelling and punctuation correction. It needs no API keys or account setup.

## Correction pipeline (current 6.3.x prototype)

- **Punctuation and capitalization:** local RUPunct INT8 ONNX model. It predicts punctuation from sentence context rather than relying on the old hand-written comma rules.
- **Spelling:** free Yandex Speller service, no API key. Spelling correction needs an internet connection.
- **Fallback:** conservative local rules are used only if the neural engine cannot initialize. The fallback is explicitly identified in the plugin log; it is not neural inference.
- **Protected content:** links, mentions, hashtags, code, profanity and listed slang are preserved during spelling correction.

## First activation

The installable plugin contains a Kotlin DEX bridge and ONNX Runtime Java classes. On first activation it downloads the RUPunct model files and the ABI-matched ONNX Runtime native libraries into app-private storage. Downloads are checked before being accepted. After this one-time setup, neural punctuation inference runs locally without a network connection.

The first download can take time and use tens of megabytes. Keep ExteraGram open until the plugin reports that RUPunct is ready. If the model cannot be loaded, the plugin logs the reason and uses the less accurate local fallback rules.

## Files

- Python plugin source: `autocorrect/plugin/AutoCorrect.plugin`
- Kotlin/ONNX engine: `autocorrect/android/autocorrect/src/main/java/app/autocorrect/engine/`
- DEX embedder: `autocorrect/tools/embed_dex.py`
- Generated installable plugin: `autocorrect/dist/AutoCorrect.plugin`

The source file is not the installable build by itself: the generated file includes the compiled DEX payload.

## Build and validation

The Android workflow runs the engine unit tests, compiles the DEX, embeds it into the plugin and publishes the installable file to this branch. The Python workflow separately checks plugin syntax and regression tests.

## Current limitations

- **This is not yet a full grammar/spelling corrector.** RUPunct predicts punctuation and capitalization only. It cannot reliably fix grammatical agreement, word forms, contextual substitutions or typo-heavy sentences.
- The current plugin still has an online Yandex Speller stage for spelling; this does not meet the final fully-offline requirement.
- Version 6.3.2 adds runtime counters and logs the last correction duration, input/output lengths, whether the result changed, and failures. A successful model load is no longer presented as proof that a correction was actually run.
- Telegram message entities are no longer cleared after correction. If a length-changing correction would invalidate existing entity offsets, the plugin leaves that message unchanged instead of silently corrupting formatting or links.
- The local WordPiece tokenizer has not yet passed a full parity test against the upstream tokenizer.
- The DEX bridge and native-library loading still require real-device verification inside ExteraGram. A successful CI build alone does not prove that the plugin works on every device.
- The Yandex spelling stage remains online; only the neural punctuation stage is offline after first-time model and runtime download.

Model: https://huggingface.co/ekhodzitsky/rupunct-small-onnx


## Work in progress: full Russian GEC engine

The next required engine is a local generative grammatical-error-correction model, not another punctuation classifier. The compact Qwen3.5 0.8B Russian GEC candidate is under evaluation; it is not yet integrated or validated on an Android device. The ONNX RUPunct engine remains a punctuation-only component until that evaluation is complete.

Acceptance must include:
- actual inference counters increasing for each eligible draft;
- Russian spelling, grammar, punctuation and contextual correction tests;
- meaning/style preservation and protected Telegram entities;
- cold-start and warm inference latency/memory measurements on the target Android device;
- offline operation after model download;
- installable DEX plugin rebuilt from the exact source revision.
