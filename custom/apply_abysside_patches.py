#!/usr/bin/env python3
"""Apply the first guarded Abysside branding layer to the pinned ExteraGram checkout."""

from __future__ import annotations

import argparse
import hashlib
import subprocess
import sys
from pathlib import Path

EXPECTED_UPSTREAM_COMMIT = "1ef789d2b3098d35f361988b86286bdfa3299dab"
EXPECTED_ICON_SHA256 = "749de078a1bebce0f6e121390da9a994123023919988cf8122fc7363039934c3"
EXPECTED_NAV_ACTION_SHA256 = "64555c684169c92c611b4ea73e022fdb30490427ba2bd1fb44acb47ba044517a"
EXPECTED_NAV_CONFIG_SHA256 = "1c87ddab17e7cae90296e9769e5065f2545a29f86a00f0b35dddd7fd38ad306c"
APP_LABEL = "عيون الهاوية"


def fail(message: str) -> None:
    raise SystemExit("Abysside patcher: " + message)


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def replace_once(path: Path, old: str, new: str, description: str) -> bool:
    if not path.is_file():
        fail("required upstream file is missing: " + str(path))
    content = path.read_text(encoding="utf-8")
    old_count = content.count(old)
    new_count = content.count(new)
    if old_count == 1 and new_count == 0:
        path.write_text(content.replace(old, new, 1), encoding="utf-8")
        print("PATCHED " + description)
        return True
    if old_count == 0 and new_count == 1:
        print("OK (already patched) " + description)
        return False
    fail(
        "unexpected anchor count for "
        + description
        + ": old="
        + str(old_count)
        + ", new="
        + str(new_count)
        + "; refusing to guess"
    )


def copy_overlay_source(
    project_root: Path,
    source_root: Path,
    relative_path: Path,
    expected_hash: str,
    description: str,
) -> None:
    overlay_source = project_root / "custom/overlay" / relative_path
    if not overlay_source.is_file():
        fail("required Abysside source is missing: " + str(overlay_source))
    actual_hash = sha256(overlay_source)
    if actual_hash != expected_hash:
        fail("Abysside source SHA-256 mismatch for " + description + ": " + actual_hash)

    target = source_root / relative_path
    if target.exists():
        if sha256(target) == expected_hash:
            print("OK (already copied) " + description)
            return
        fail("unexpected upstream collision for " + description + ": " + str(target))

    target.parent.mkdir(parents=True, exist_ok=True)
    target.write_bytes(overlay_source.read_bytes())
    if sha256(target) != expected_hash:
        fail("copied source verification failed for " + description)
    print("COPIED " + description)


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--source", required=True, type=Path, help="path to the checked-out ExteraGram source tree")
    args = parser.parse_args()

    project_root = Path(__file__).resolve().parent.parent
    source_root = args.source.resolve()
    if not (source_root / ".git").exists():
        fail("source directory is not a Git checkout: " + str(source_root))

    actual_commit = subprocess.check_output(
        ["git", "-C", str(source_root), "rev-parse", "HEAD"], text=True
    ).strip()
    if actual_commit != EXPECTED_UPSTREAM_COMMIT:
        fail(
            "wrong upstream commit: expected "
            + EXPECTED_UPSTREAM_COMMIT
            + ", got "
            + actual_commit
        )

    icon_source = (
        project_root
        / "custom/overlay/TMessagesProj/src/main/res/drawable-nodpi/abysside_obsidian_eye.webp"
    )
    if not icon_source.is_file():
        fail("Abysside icon source is missing: " + str(icon_source))
    icon_hash = sha256(icon_source)
    if icon_hash != EXPECTED_ICON_SHA256:
        fail("Abysside icon SHA-256 mismatch: " + icon_hash)

    resource_root = source_root / "TMessagesProj/src/main/res"
    icon_target = resource_root / "drawable-nodpi/abysside_obsidian_eye.webp"
    icon_target.parent.mkdir(parents=True, exist_ok=True)
    icon_target.write_bytes(icon_source.read_bytes())
    if sha256(icon_target) != EXPECTED_ICON_SHA256:
        fail("copied icon verification failed")

    navigation_source_root = Path("TMessagesProj/src/main/java/org/telegram/ui/Components/abysside")
    copy_overlay_source(
        project_root, source_root,
        navigation_source_root / "AbyssideNavigationAction.java",
        EXPECTED_NAV_ACTION_SHA256, "navigation action registry",
    )
    copy_overlay_source(
        project_root, source_root,
        navigation_source_root / "AbyssideNavigationConfig.java",
        EXPECTED_NAV_CONFIG_SHA256, "six-slot navigation config",
    )

    strings_main = resource_root / "values/strings.xml"
    strings_extera = resource_root / "values/strings_extera.xml"
    replace_once(
        strings_main,
        '<string name="AppName">exteraGram</string>',
        '<string name="AppName">' + APP_LABEL + '</string>',
        "base app name",
    )
    replace_once(
        strings_extera,
        '<string name="exteraAppName">exteraGram</string>',
        '<string name="exteraAppName">' + APP_LABEL + '</string>',
        "standalone launcher label",
    )

    standalone_gradle = source_root / "TMessagesProj_AppStandalone/build.gradle"
    old_debug_signing = """    signingConfigs {
        debug {
            storeFile file("../TMessagesProj/config/release.keystore")
            storePassword RELEASE_STORE_PASSWORD
            keyAlias RELEASE_KEY_ALIAS
            keyPassword RELEASE_KEY_PASSWORD
        }

        release {"""
    new_debug_signing = """    signingConfigs {
        release {"""
    replace_once(
        standalone_gradle,
        old_debug_signing,
        new_debug_signing,
        "remove public upstream keystore from debug signing",
    )
    replace_once(
        standalone_gradle,
        "            signingConfig signingConfigs.debug",
        "            // Use the Android Gradle Plugin default debug signing key.",
        "use default debug signing identity",
    )

    glass_tab_view = source_root / "TMessagesProj/src/main/java/org/telegram/ui/Components/glass/GlassTabView.java"
    field_anchor = """    private final TextView textView;\n"""
    field_replacement = """    private boolean iconOnly;\n    private CharSequence iconOnlyOriginalText;\n    private final TextView textView;\n"""
    replace_once(glass_tab_view, field_anchor, field_replacement, "add reversible icon-only state")

    method_anchor = """    public void setText(CharSequence charSequence) {
        this.textView.setText(charSequence);
    }
"""
    method_replacement = """    public void setText(CharSequence charSequence) {\n        if (this.iconOnly) {\n            this.iconOnlyOriginalText = charSequence;\n        } else {\n            this.textView.setText(charSequence);\n        }\n    }\n\n    public void setIconOnly(boolean iconOnly) {\n        if (this.iconOnly == iconOnly) {\n            return;\n        }\n        this.iconOnly = iconOnly;\n        BackupImageView avatar = this.backupImageView;\n        if (iconOnly) {\n            this.iconOnlyOriginalText = this.textView.getText();\n            this.textView.setText(\"\");\n            this.textView.setVisibility(View.GONE);\n            this.imageView.setLayoutParams(LayoutHelper.createFrame(24, 24.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));\n            if (avatar != null) {\n                avatar.setLayoutParams(LayoutHelper.createFrame(22, 22.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));\n            }\n        } else {\n            this.textView.setVisibility(View.VISIBLE);\n            this.textView.setText(this.iconOnlyOriginalText);\n            this.iconOnlyOriginalText = null;\n            setMainTabStyle();\n        }\n        requestLayout();\n        invalidate();\n    }\n"""\n    replace_once(glass_tab_view, method_anchor, method_replacement, "add public icon-only tab API")

    enum_anchor = "        FEED(0, R.drawable.ic_feed_filled, R.drawable.ic_feed, -1, -1),\n        CHECKLIST(R.raw.tab_checklist, R.raw.tab_checklist_reverse),"
    enum_replacement = "        FEED(0, R.drawable.ic_feed_filled, R.drawable.ic_feed, -1, -1),\n        SAVED(TabAnimationType.STATIC, R.drawable.msg_saved),\n        ARCHIVE(TabAnimationType.STATIC, R.drawable.msg_archive),\n        PLUGINS(TabAnimationType.STATIC, R.drawable.msg_plugins),\n        CHECKLIST(R.raw.tab_checklist, R.raw.tab_checklist_reverse),"
    replace_once(glass_tab_view, enum_anchor, enum_replacement, "add Saved/Archive/Plugins tab icon types")

    standalone_manifest = (
        source_root / "TMessagesProj/config/release/AndroidManifest_standalone.xml"
    )
    replace_once(
        standalone_manifest,
        'android:icon="@mipmap/ic_launcher"',
        'android:icon="@drawable/abysside_obsidian_eye"',
        "standalone launcher icon",
    )
    replace_once(
        standalone_manifest,
        'android:roundIcon="@mipmap/ic_launcher"',
        'android:roundIcon="@drawable/abysside_obsidian_eye"',
        "standalone round launcher icon",
    )

    if APP_LABEL not in strings_extera.read_text(encoding="utf-8"):
        fail("launcher label verification failed")
    if "drawable/abysside_obsidian_eye" not in standalone_manifest.read_text(encoding="utf-8"):
        fail("launcher icon manifest verification failed")
    print("Abysside branding overlay applied.")
    print("Upstream commit: " + actual_commit)
    print("Icon SHA-256: " + EXPECTED_ICON_SHA256)
    print("Scope: branding, icon-only GlassTabView API, Saved/Archive/Plugins icon types and six-slot action/config model; navigation routing/UI and package ID changes are not included.")


if __name__ == "__main__":
    main()
