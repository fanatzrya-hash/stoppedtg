#!/usr/bin/env python3
"""Embed a built Android classes.dex payload into the AutoCorrect Python plugin."""
from __future__ import annotations

import argparse
import base64
import lzma
from pathlib import Path

BEGIN = "# === EMBEDDED DEX BEGIN ==="
END = "# === EMBEDDED DEX END ==="


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--plugin", required=True, type=Path)
    parser.add_argument("--dex", required=True, type=Path)
    parser.add_argument("--output", required=True, type=Path)
    args = parser.parse_args()

    source = args.plugin.read_text(encoding="utf-8")
    if source.count(BEGIN) != 1 or source.count(END) != 1:
        raise SystemExit("Plugin must contain exactly one DEX marker pair")
    dex = args.dex.read_bytes()
    if not dex.startswith(b"dex\n"):
        raise SystemExit("Input is not a valid DEX file")

    payload = base64.b64encode(lzma.compress(dex, preset=9)).decode("ascii")
    lines = "\n".join("# " + payload[i:i + 76] for i in range(0, len(payload), 76))
    start = source.index(BEGIN) + len(BEGIN)
    finish = source.index(END)
    if finish < start:
        raise SystemExit("DEX markers are in the wrong order")
    output = source[:start] + "\n" + lines + "\n" + source[finish:]
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(output, encoding="utf-8")
    print(f"Embedded {len(dex)} DEX bytes into {args.output}")


if __name__ == "__main__":
    main()
