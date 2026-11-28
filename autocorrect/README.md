# AutoCorrect

AutoCorrect is an ExteraGram plugin for automatic Russian spelling and punctuation correction. It needs no API keys or account setup.

## Correction pipeline (7.0.0 GEC integration in progress)

- **Primary target:** local generative Russian GEC using `Qwen3.5-0.8B-GEC-KAZ-RUS-ENG` in GGUF Q4_0 format, executed by the pinned `llama.kt` / llama.cpp Android JNI runtime.
- **Model settings:** the model card's exact Russian system prompt, thinking disabled, greedy decoding (`temperature=0`), and a 2048-token context.
- **First activation:** downloads the 563,035,616-byte GGUF into app-private storage. The downloader supports resuming partial downloads and verifies the pinned SHA-256 before accepting the model.
- **Fallback:** if the GEC runtime cannot load, the legacy Yandex Speller + local punctuation rules remain a clearly identified fallback. This fallback is not the final offline correction engine.
- **Protected content:** the Telegram hook keeps links, mentions, hashtags, code and other entities protected; a length-changing correction is skipped when offsets cannot be safely preserved.

## GEC model and Android runtime

- Model: [loqira/Qwen3.5-0.8B-GEC-KAZ-RUS-ENG](https://huggingface.co/loqira/Qwen3.5-0.8B-GEC-KAZ-RUS-ENG)
- Pinned model revision: `f84cd432b7bf9e9ead5496416cb1eeac8273b314`
- File: `Qwen3.5-0.8B-GEC-KAZ-RUS-ENG.Q4_0.gguf`
- Expected size: `563035616` bytes
- SHA-256: `893f573db88f587e823b66847e06049cdb3029eff6177d92f6577179f7178871`
- Native runtime: [tensai-app/llama.kt](https://github.com/tensai-app/llama.kt), pinned to `d3c306d60007a714d820cb50c76086bc07aec055`
- Target ABI: `arm64-v8a`; Android API 29+.
- The native runtime is built in CI and embedded with the DEX in the installable plugin. The GGUF weights are downloaded separately and are not bundled into the plugin.

The GEC Kotlin entry point and verified model downloader are now in the repository. The native runtime integration is being built in CI. A successful CI build still does not prove that inference works inside ExteraGram on the target phone; real-device verification remains mandatory.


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
