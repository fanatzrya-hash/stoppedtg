import json
import sys
import types
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PLUGIN_PATH = ROOT / "plugin" / "AutoCorrect.plugin"

base_plugin = types.ModuleType("base_plugin")
class BasePlugin:
    pass
class HookResult:
    def __init__(self, strategy=None, params=None):
        self.strategy, self.params = strategy, params
class HookStrategy:
    MODIFY, CANCEL = "modify", "cancel"
base_plugin.BasePlugin = BasePlugin
base_plugin.HookResult = HookResult
base_plugin.HookStrategy = HookStrategy
sys.modules["base_plugin"] = base_plugin

client_utils = types.ModuleType("client_utils")
client_utils.get_last_fragment = lambda: None
sys.modules["client_utils"] = client_utils

android_utils = types.ModuleType("android_utils")
android_utils.run_on_ui_thread = lambda fn, *args: None
android_utils.copy_to_clipboard = lambda text: None
sys.modules["android_utils"] = android_utils

ui = types.ModuleType("ui")
settings = types.ModuleType("ui.settings")
class Setting:
    def __init__(self, *args, **kwargs):
        pass
for name in ("Divider", "Header", "Input", "Selector", "Switch"):
    setattr(settings, name, Setting)
sys.modules["ui"] = ui
sys.modules["ui.settings"] = settings
bulletin = types.ModuleType("ui.bulletin")
bulletin.BulletinHelper = None
sys.modules["ui.bulletin"] = bulletin

namespace = {"__name__": "autocorrect_plugin"}
exec(compile(PLUGIN_PATH.read_text(encoding="utf-8"), str(PLUGIN_PATH), "exec"), namespace)


class AutoCorrectMaskTests(unittest.TestCase):
    def test_protected_fragments_round_trip(self):
        source = "Бро, глянь https://example.com @user #лол `x=1` и пиздец"
        masked, protected = namespace["protect"](source)
        self.assertEqual(namespace["restore"](masked, protected), source)
        for item in ("https://example.com", "@user", "#лол", "`x=1`", "пиздец", "Бро"):
            self.assertIn(item, protected)

    def test_local_punctuation_rules(self):
        punctuate = namespace["punctuate"]
        finalize = namespace["finalize"]
        self.assertEqual(finalize(punctuate("если ты придешь то я буду дома")), "Если ты придешь, то я буду дома.")
        self.assertEqual(finalize(punctuate("я думаю что ты прав но я не уверен")), "Я думаю, что ты прав, но я не уверен.")
        self.assertEqual(finalize(punctuate("ты можешь мне помочь")), "Ты можешь мне помочь?")

    def test_clause_commas_cover_common_conjunctions(self):
        punctuate = namespace["punctuate"]
        finalize = namespace["finalize"]
        cases = {
            "я останусь дома если будет дождь": "Я останусь дома, если будет дождь.",
            "когда ты придешь я тебе позвоню": "Когда ты придешь, я тебе позвоню.",
            "я пришел домой и ты уже спал": "Я пришел домой, и ты уже спал.",
            "я пришел домой и сел": "Я пришел домой и сел.",
            "я не пойду потому что устал": "Я не пойду, потому что устал.",
        }
        for source, expected in cases.items():
            with self.subTest(source=source):
                self.assertEqual(finalize(punctuate(source)), expected)

    def test_finalize_preserves_url_and_handle_case(self):
        self.assertEqual(namespace["finalize"]("https://example.com"), "https://example.com")
        self.assertEqual(namespace["finalize"]("@User привет"), "@User Привет.")

    def test_punctuation_does_not_corrupt_urls_mentions_or_code(self):
        source = "проверь https://example.com/path?a=1:2 @user #тег `x:y`"
        result = namespace["punctuate"](source)
        self.assertIn("https://example.com/path?a=1:2", result)
        self.assertIn("@user", result)
        self.assertIn("#тег", result)
        self.assertIn("`x:y`", result)

    def test_spellcheck_masks_protected_content(self):
        import io
        import urllib.request
        captured = {}
        original = urllib.request.urlopen
        class Response:
            def __enter__(self):
                return self
            def __exit__(self, *args):
                return False
            def read(self):
                return b"[]"
        def fake_urlopen(request, timeout):
            captured["body"] = request.data.decode("utf-8")
            return Response()
        urllib.request.urlopen = fake_urlopen
        try:
            source = "Бро, пиздец https://example.com @user #лол"
            fixed = namespace["speller_fix"](source)
        finally:
            urllib.request.urlopen = original
        self.assertEqual(fixed, source)
        self.assertNotIn("пиздец", captured["body"])
        self.assertNotIn("example.com", captured["body"])
        self.assertNotIn("@user", captured["body"])
        self.assertNotIn("#лол", captured["body"])

    def test_spellcheck_applies_yandex_suggestion(self):
        import urllib.request
        original = urllib.request.urlopen
        class Response:
            def __enter__(self):
                return self
            def __exit__(self, *args):
                return False
            def read(self):
                return json.dumps([{
                    "code": 1, "pos": 0, "len": 6,
                    "word": "превет", "s": ["привет"]
                }], ensure_ascii=False).encode("utf-8")
        urllib.request.urlopen = lambda request, timeout: Response()
        try:
            fixed = namespace["speller_fix"]("превет")
        finally:
            urllib.request.urlopen = original
        self.assertEqual(fixed, "привет")

    def test_missing_gec_does_not_silently_claim_legacy_correction(self):
        plugin = namespace["AutoCorrectPlugin"]()
        plugin._neural = None
        with self.assertRaises(RuntimeError):
            plugin._fix("я думаю что ты прав")

    def test_local_gec_is_primary_and_bypasses_legacy_speller(self):
        plugin = namespace["AutoCorrectPlugin"]()
        class FakeGec:
            ready = True
            def correct(self, text):
                return "Привет, как дела?"
        plugin._neural = FakeGec()
        plugin._log = lambda message: None
        original = namespace["speller_fix"]
        namespace["speller_fix"] = lambda text: (_ for _ in ()).throw(AssertionError("legacy speller must not run"))
        try:
            fixed, engine = plugin._fix("превет как дела")
        finally:
            namespace["speller_fix"] = original
        self.assertEqual(fixed, "Привет, как дела?")
        self.assertEqual(engine, "локальная GEC-модель")

    def test_local_gec_preserves_protected_fragments(self):
        plugin = namespace["AutoCorrectPlugin"]()
        class FakeGec:
            ready = True
            def correct(self, text):
                self.seen = text
                return text.replace("превет", "Привет")
        fake = FakeGec()
        plugin._neural = fake
        plugin._log = lambda message: None
        source = "превет https://example.com @user #лол"
        fixed, engine = plugin._fix(source)
        self.assertEqual(fixed, "Привет https://example.com @user #лол")
        self.assertNotIn("example.com", fake.seen)
        self.assertNotIn("@user", fake.seen)
        self.assertNotIn("#лол", fake.seen)
        self.assertEqual(engine, "локальная GEC-модель")

    def test_missing_protected_token_is_rejected(self):
        masked, protected = namespace["protect"]("пиздец")
        with self.assertRaises(ValueError):
            namespace["restore"]("слово", protected)

    def test_duplicated_protected_token_is_rejected(self):
        masked, protected = namespace["protect"]("пиздец")
        with self.assertRaises(ValueError):
            namespace["restore"](masked + masked, protected)


if __name__ == "__main__":
    unittest.main()
