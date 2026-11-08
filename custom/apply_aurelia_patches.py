#!/usr/bin/env python3
from pathlib import Path

root = Path(__file__).resolve().parent.parent / "upstream"
source = root / "TMessagesProj/src/main/java/org/telegram/ui/Components/ChatActivityEnterView.java"
text = source.read_text(encoding="utf-8")

anchor = "        textFieldContainer.setPadding(0, dp(1), 0, 0);\n"
if text.count(anchor) != 1:
    raise SystemExit("Aurelia patch stopped: expected exactly one chat composer anchor")
replacement = anchor + "        AureliaChatSurface.apply(textFieldContainer);\n"
text = text.replace(anchor, replacement, 1)

margin_anchor = "addView(textFieldContainer, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.LEFT | Gravity.BOTTOM, 0, 1, 0, 0));"
if text.count(margin_anchor) != 1:
    raise SystemExit("Aurelia patch stopped: expected exactly one composer container layout")
text = text.replace(
    margin_anchor,
    "addView(textFieldContainer, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.LEFT | Gravity.BOTTOM, 8, 1, 8, 0));",
    1
)
source.write_text(text, encoding="utf-8")
print("Applied Aurelia black-glass composer shell patch.")
