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

    lines = args.plugin.read_text(encoding="utf-8").splitlines()
    starts = [i for i, line in enumerate(lines) if line.strip() == BEGIN]
    ends = [i for i, line in enumerate(lines) if line.strip() == END]
    if len(starts) != 1 or len(ends) != 1 or starts[0] >= ends[0]:
        raise SystemExit("Plugin must contain exactly one standalone DEX marker pair")

    dex = args.dex.read_bytes()
    if not dex.startswith(b"dex\n"):
        raise SystemExit("Input is not a valid DEX file")

    payload = base64.b64encode(lzma.compress(dex, preset=9)).decode("ascii")
    encoded_lines = ["# " + payload[i:i + 76] for i in range(0, len(payload), 76)]
    output_lines = lines[:starts[0] + 1] + encoded_lines + lines[ends[0]:]

    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text("\n".join(output_lines) + "\n", encoding="utf-8")
    print(f"Embedded {len(dex)} DEX bytes into {args.output}")


if __name__ == "__main__":
    main()
