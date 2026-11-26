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

    def test_gemini_output_restores_protected_words(self):
        original = namespace["_post_json"]
        namespace["_post_json"] = lambda *args, **kwargs: {
            "candidates": [{"content": {"parts": [{"text": "[[W0]], [[W1]]!"}]}}]
        }
        try:
            fixed = namespace["gemini_fix"]("бро пиздец", "test-key", "test-model", False)
        finally:
            namespace["_post_json"] = original
        self.assertEqual(fixed, "бро, пиздец!")

    def test_missing_protected_token_is_rejected(self):
        masked, protected = namespace["protect"]("пиздец")
        with self.assertRaises(ValueError):
            namespace["restore"]("слово", protected)


if __name__ == "__main__":
    unittest.main()
