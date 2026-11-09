#!/usr/bin/env python3
from pathlib import Path

root = Path(__file__).resolve().parent.parent / "upstream"
source = root / "TMessagesProj/src/main/java/org/telegram/ui/Components/ChatActivityEnterView.java"
text = source.read_text(encoding="utf-8")

def replace_once(old, new, label):
    global text
    count = text.count(old)
    if count != 1:
        raise SystemExit(f"Aurelia patch stopped: expected one {label}, found {count}")
    text = text.replace(old, new, 1)

replace_once(
    "        textFieldContainer.setPadding(0, dp(1), 0, 0);\n",
    "        textFieldContainer.setPadding(0, dp(1), 0, 0);\n"
    "        AureliaChatSurface.apply(textFieldContainer);\n",
    "chat composer shell anchor"
)
replace_once(
    "addView(textFieldContainer, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.LEFT | Gravity.BOTTOM, 0, 1, 0, 0));",
    "addView(textFieldContainer, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.LEFT | Gravity.BOTTOM, 8, 1, 8, 0));",
    "chat composer inset layout"
)
replace_once(
    "        setEmojiButtonImage(false, false);\n",
    "        setEmojiButtonImage(false, false);\n"
    "        AureliaChatSurface.styleControl(emojiButton);\n",
    "emoji control styling anchor"
)
replace_once(
    "            attachButton.setContentDescription(getString(R.string.AccDescrAttachButton));\n",
    "            attachButton.setContentDescription(getString(R.string.AccDescrAttachButton));\n"
    "            AureliaChatSurface.styleControl(attachButton);\n",
    "attachment control styling anchor"
)
replace_once(
    "        aiButton.setContentDescription(getString(R.string.AIEditor));\n",
    "        aiButton.setContentDescription(getString(R.string.AIEditor));\n"
    "        AureliaChatSurface.styleControl(aiButton);\n",
    "AI control styling anchor"
)
source.write_text(text, encoding="utf-8")

settings_header = root / "TMessagesProj/src/main/java/app/exteraless/settings/OpenExteraSettingsActivity.java"
settings_text = settings_header.read_text(encoding="utf-8")
old_title = "return getString(R.string.OpenExtera);"
if settings_text.count(old_title) != 1:
    raise SystemExit(f"Aurelia patch stopped: expected one Extera settings title, found {settings_text.count(old_title)}")
settings_text = settings_text.replace(
    old_title,
    "return org.telegram.messenger.LocaleController.getAppName();",
    1
)
settings_header.write_text(settings_text, encoding="utf-8")
def replace_settings_once(old, new, label):
    global settings_text
    count = settings_text.count(old)
    if count != 1:
        raise SystemExit(f"Aurelia patch stopped: expected one {label}, found {count}")
    settings_text = settings_text.replace(old, new, 1)


replace_settings_once(
    "    private int otherRow;\\n",
    "    private int otherRow;\\n    private int aureliaRow;\\n",
    "Aurelia settings row field"
)
replace_settings_once(
    "        otherRow = addRow(\\\"other\\\");\\n",
    "        otherRow = addRow(\\\"other\\\");\\n        aureliaRow = addRow(\\\"aurelia\\\");\\n",
    "Aurelia settings row"
)
replace_settings_once(
    "        } else if (position == otherRow) {\\n            presentFragment(new OpenExteraOtherActivity());\\n",
    "        } else if (position == otherRow) {\\n            presentFragment(new OpenExteraOtherActivity());\\n        } else if (position == aureliaRow) {\\n            presentFragment(new AureliaSettingsActivity());\\n",
    "Aurelia settings navigation"
)
replace_settings_once(
    "                    } else if (position == otherRow) {\\n                        cell.setTextAndIcon(getString(R.string.OpenExteraOther), R.drawable.msg_fave, false);\\n",
    "                    } else if (position == otherRow) {\\n                        cell.setTextAndIcon(getString(R.string.OpenExteraOther), R.drawable.msg_fave, true);\\n                    } else if (position == aureliaRow) {\\n                        cell.setTextAndValueAndIcon(\\\"Aurelia\\\", \\\"Центр управления интерфейсом\\\", R.drawable.aurelia_eye_foreground, false);\\n",
    "Aurelia settings row binding"
)
settings_header.write_text(settings_text, encoding="utf-8")
print("Applied Aurelia composer, app-name, and control-center patches.")
