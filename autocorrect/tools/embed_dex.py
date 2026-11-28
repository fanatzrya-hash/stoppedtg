#!/usr/bin/env python3
"""Embed the Android DEX and arm64 llama.cpp JNI runtime in AutoCorrect.plugin."""
from __future__ import annotations

import argparse
import base64
import io
import lzma
from pathlib import Path
import zipfile

DEX_BEGIN = "# === EMBEDDED DEX BEGIN ==="
DEX_END = "# === EMBEDDED DEX END ==="
NATIVE_BEGIN = "# === EMBEDDED NATIVE BEGIN ==="
NATIVE_END = "# === EMBEDDED NATIVE END ==="


def replace_payload(lines: list[str], begin: str, end: str, payload: bytes, label: str) -> list[str]:
    starts = [i for i, line in enumerate(lines) if line.strip() == begin]
    ends = [i for i, line in enumerate(lines) if line.strip() == end]
    if len(starts) != 1 or len(ends) != 1 or starts[0] >= ends[0]:
        raise SystemExit(f"Plugin must contain exactly one standalone {label} marker pair")
    encoded = base64.b64encode(lzma.compress(payload, preset=9)).decode("ascii")
    payload_lines = ["# " + encoded[i:i + 76] for i in range(0, len(encoded), 76)]
    return lines[:starts[0] + 1] + payload_lines + lines[ends[0]:]


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--plugin", required=True, type=Path)
    parser.add_argument("--dex", required=True, type=Path)
    parser.add_argument("--native-dir", required=True, type=Path)
    parser.add_argument("--output", required=True, type=Path)
    args = parser.parse_args()

    lines = args.plugin.read_text(encoding="utf-8").splitlines()
    dex = args.dex.read_bytes()
    if not dex.startswith(b"dex\n"):
        raise SystemExit("Input is not a valid DEX file")
    lines = replace_payload(lines, DEX_BEGIN, DEX_END, dex, "DEX")

    native_files = sorted(args.native_dir.glob("*.so"))
    names = {path.name for path in native_files}
    required = {"libc++_shared.so", "libOpenCL.so", "libllamakt.so"}
    missing = required - names
    if missing:
        raise SystemExit("Native AAR is missing required libraries: " + ", ".join(sorted(missing)))

    buffer = io.BytesIO()
    with zipfile.ZipFile(buffer, "w", compression=zipfile.ZIP_DEFLATED, compresslevel=9) as archive:
        for path in native_files:
            archive.write(path, arcname=path.name)
    lines = replace_payload(lines, NATIVE_BEGIN, NATIVE_END, buffer.getvalue(), "native")

    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text("\n".join(lines) + "\n", encoding="utf-8")
    print(f"Embedded {len(dex)} DEX bytes and {len(native_files)} arm64 native libraries into {args.output}")


if __name__ == "__main__":
    main()
