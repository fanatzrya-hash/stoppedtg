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

def replace_once_in(source_text, old, new, label):
    count = source_text.count(old)
    if count != 1:
        raise SystemExit(f"Aurelia patch stopped: expected one {label}, found {count}")
    return source_text.replace(old, new, 1)

replace_once(
    "        textFieldContainer.setPadding(0, dp(1), 0, 0);\n",
    "        textFieldContainer.setPadding(0, dp(8), 0, dp(8));\n"
    "        textFieldContainer.setMinimumHeight(dp(64));\n"
    "        AureliaChatSurface.applyGlass(textFieldContainer, sizeNotifierLayout, resourcesProvider);\n"
    "        if (parentFragment != null && parentFragment.getActionBar() != null) {\n"
    "            AureliaChatSurface.applyChatHeader(parentFragment.getActionBar(), sizeNotifierLayout, resourcesProvider);\n"
    "        }\n",
    "chat composer and floating header glass anchors"
)
replace_once(
    "addView(textFieldContainer, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.LEFT | Gravity.BOTTOM, 0, 1, 0, 0));",
    "addView(textFieldContainer, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.LEFT | Gravity.BOTTOM, 12, 1, 12, 8));",
    "chat composer inset layout"
)
replace_once(
    "        setEmojiButtonImage(false, false);\n",
    "        setEmojiButtonImage(false, false);\n"
    "        AureliaChatSurface.styleControl(emojiButton);\n        AureliaChatSurface.sizeControl(emojiButton, 44);\n",
    "emoji control styling anchor"
)
replace_once(
    "messageEditTextContainer.addView(emojiButton, LayoutHelper.createFrame(DEFAULT_HEIGHT, DEFAULT_HEIGHT, Gravity.BOTTOM | Gravity.LEFT, 2, 0, 0, 0));",
    "messageEditTextContainer.addView(emojiButton, LayoutHelper.createFrame(DEFAULT_HEIGHT, DEFAULT_HEIGHT, Gravity.BOTTOM | Gravity.RIGHT, 0, 0, 2, 0));",
    "composer emoji moved inside the right edge of the input capsule"
)
replace_once(
    "            attachButton.setContentDescription(getString(R.string.AccDescrAttachButton));\n",
    "            attachButton.setContentDescription(getString(R.string.AccDescrAttachButton));\n"
    "            AureliaChatSurface.styleControl(attachButton);\n            AureliaChatSurface.sizeControl(attachButton, 44);\n",
    "attachment control styling anchor"
)
replace_once(
    "        aiButton.setContentDescription(getString(R.string.AIEditor));\n",
    "        aiButton.setContentDescription(getString(R.string.AIEditor));\n"
    "        AureliaChatSurface.styleControl(aiButton);\n        AureliaChatSurface.sizeControl(aiButton, 44);\n",
    "AI control styling anchor"
)
replace_once(
    "        audioVideoButtonContainer.setSoundEffectsEnabled(false);\n",
    "        audioVideoButtonContainer.setSoundEffectsEnabled(false);\n"
    "        AureliaChatSurface.styleControl(audioVideoButtonContainer);\n        AureliaChatSurface.sizeControl(audioVideoButtonContainer, 44);\n",
    "microphone and send control styling"
)
replace_once(
    "        messageEditText.setHintTextColor(getThemedColor(Theme.key_chat_messagePanelHint));\n",
    "        messageEditText.setHintTextColor(getThemedColor(Theme.key_chat_messagePanelHint));\n"
    "        messageEditText.setTypeface(AureliaStyle.regular(getContext()));\n",
    "unified chat composer typography"
)

# Keep Telegram's native control semantics intact: attachment stays at the far left,
# emoji sits inside the capsule's right edge, and recording/send retain native handlers.
replace_once(
    "messageEditTextContainer.addView(attachButton, LayoutHelper.createFrame(DEFAULT_HEIGHT, DEFAULT_HEIGHT, Gravity.BOTTOM | Gravity.RIGHT));",
    "messageEditTextContainer.addView(attachButton, LayoutHelper.createFrame(DEFAULT_HEIGHT, DEFAULT_HEIGHT, Gravity.BOTTOM | Gravity.LEFT, 2, 0, 0, 0));",
    "composer attachment moved to the far left"
)
replace_once(
    "messageEditTextContainer.addView(messageEditText, 1, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.BOTTOM, 52, 0, isChat ? 50 : 2, 1.5f));",
    "messageEditTextContainer.addView(messageEditText, 1, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.BOTTOM, 52, 0, 50, 1.5f));",
    "composer input space between control groups"
)
replace_once(
    "messageEditTextContainer.addView(richDraftPreview, 2, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.BOTTOM, 52 - 8, 0, (isChat ? 50 : 2) - 8, 1.5f));",
    "messageEditTextContainer.addView(richDraftPreview, 2, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.BOTTOM, 44, 0, 42, 1.5f));",
    "composer rich draft alignment"
)
replace_once(
    "textFieldContainer.addView(aiButton, LayoutHelper.createFrame(DEFAULT_HEIGHT, DEFAULT_HEIGHT, Gravity.TOP | Gravity.LEFT, 0, 1, 0, 0));",
    "textFieldContainer.addView(aiButton, LayoutHelper.createFrame(DEFAULT_HEIGHT, DEFAULT_HEIGHT, Gravity.TOP | Gravity.LEFT, 0, 1, 0, 0));",
    "preserve native AI editor position"
)
replace_once(
    """        } else {
            if (scheduledButton != null && scheduledButton.getTag() != null) {
                layoutParams.rightMargin = dp(50);
            } else {
                layoutParams.rightMargin = dp(2);
            }
        }""",
    """        } else {
            layoutParams.rightMargin = dp(50);
        }""",
    "composer quick-action reserved space when attachment is hidden"
)

replace_once(
    "            .start();\n        if (show) {\n            aiButton.postDelayed(aiButtonIcon::animate, 220);",
    "            .start();\n        if (show) {\n            aiButton.postDelayed(aiButtonIcon::animate, 220);",
    "preserve AI editor's native visibility behavior"
)

replace_once(
    "                if (!show) {\n                    aiButton.setVisibility(View.GONE);\n                }",
    "                if (!show) {\n                    aiButton.setVisibility(View.GONE);\n                }",
    "preserve AI editor hide behavior"
)

replace_once(
    "            attachButton.setImageResource(R.drawable.msg_input_attach2);",
    "            attachButton.setImageResource(R.drawable.aurelia_ic_attachment);",
    "Aurelia attachment vector"
)
replace_once(
    "        sendButton = new SendButton(context, isInScheduleMode() ? R.drawable.input_schedule : R.drawable.send_plane_24, resourcesProvider, true) {",
    "        sendButton = new SendButton(context, isInScheduleMode() ? R.drawable.input_schedule : R.drawable.aurelia_ic_send, resourcesProvider, true) {",
    "Aurelia send vector"
)
replace_once(
    "        sendButton.setVisibility(INVISIBLE);\n",
    "        sendButton.setCircleSize(dp(44));\n        sendButton.setVisibility(INVISIBLE);\n",
    "44dp native send circle"
)
if text.count("R.drawable.input_mic_pressed") != 1:
    raise SystemExit("Aurelia patch stopped: expected one pressed microphone resource")
text = text.replace("R.drawable.input_mic_pressed", "R.drawable.aurelia_ic_mic", 1)
if text.count("R.drawable.input_mic") != 4:
    raise SystemExit("Aurelia patch stopped: expected three microphone outline resources")
text = text.replace("R.drawable.input_mic", "R.drawable.aurelia_ic_mic")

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
    "    private int otherRow;\n",
    "    private int otherRow;\n    private int aureliaRow;\n",
    "Aurelia settings row field"
)
replace_settings_once(
    "        otherRow = addRow(\"other\");\n",
    "        otherRow = addRow(\"other\");\n        aureliaRow = addRow(\"aurelia\");\n",
    "Aurelia settings row"
)
replace_settings_once(
    "        } else if (position == otherRow) {\n            presentFragment(new OpenExteraOtherActivity());\n",
    "        } else if (position == otherRow) {\n            presentFragment(new OpenExteraOtherActivity());\n        } else if (position == aureliaRow) {\n            presentFragment(new AureliaSettingsActivity());\n",
    "Aurelia settings navigation"
)
replace_settings_once(
    "                    } else if (position == otherRow) {\n                        cell.setTextAndIcon(getString(R.string.OpenExteraOther), R.drawable.msg_fave, false);\n",
    "                    } else if (position == otherRow) {\n                        cell.setTextAndIcon(getString(R.string.OpenExteraOther), R.drawable.msg_fave, true);\n                    } else if (position == aureliaRow) {\n                        cell.setTextAndValueAndIcon(\"abysside\", \"Центр управления интерфейсом\", R.drawable.aurelia_eye_foreground, false);\n",
    "Aurelia settings row binding"
)
settings_header.write_text(settings_text, encoding="utf-8")
# Ensure the settings entry point has the Aurelia hub import, independent of line endings.
main_settings_source = root / "TMessagesProj/src/main/java/org/telegram/ui/SettingsActivity.java"
main_settings_text = main_settings_source.read_text(encoding="utf-8")
aurelia_settings_import = "import app.exteraless.settings.AureliaSettingsActivity;"
if aurelia_settings_import not in main_settings_text:
    main_settings_lines = main_settings_text.splitlines(keepends=True)
    import_index = next((i for i, line in enumerate(main_settings_lines) if line.lstrip().startswith("import ")), None)
    if import_index is None:
        raise SystemExit("Aurelia patch stopped: SettingsActivity has no import section")
    main_settings_lines.insert(import_index, aurelia_settings_import + "\n")
    main_settings_text = "".join(main_settings_lines)
main_settings_source.write_text(main_settings_text, encoding="utf-8")

# Preserve the upstream ten-account storage slots and expose all ten to the account UI.
# Upstream currently gates the UI to 3 accounts (or 5 with Premium), despite MAX_ACCOUNT_COUNT=10.
user_config_source = root / "TMessagesProj/src/main/java/org/telegram/messenger/UserConfig.java"
user_config_text = user_config_source.read_text(encoding="utf-8")
old_account_limit = """    public static int getMaxAccountCount() {
        return hasPremiumOnAccounts() ? 5 : 3;
    }"""
new_account_limit = """    public static int getMaxAccountCount() {
        return MAX_ACCOUNT_COUNT;
    }"""
if user_config_text.count(old_account_limit) == 1:
    user_config_text = user_config_text.replace(old_account_limit, new_account_limit, 1)
elif user_config_text.count(new_account_limit) != 1:
    raise SystemExit("Abysside patch stopped: account-limit method changed; refusing unsafe replacement")
user_config_source.write_text(user_config_text, encoding="utf-8")

# Remove remaining Premium-only account-count gates. The product exposes the ten
# slots already allocated by upstream; this does not unlock unrelated Premium features.
def patch_account_source(relative_path, replacements):
    account_source = root / relative_path
    account_text = account_source.read_text(encoding="utf-8")
    for old, new, label in replacements:
        count = account_text.count(old)
        if count != 1:
            raise SystemExit(f"Abysside patch stopped: expected one {label}, found {count}")
        account_text = account_text.replace(old, new, 1)
    account_source.write_text(account_text, encoding="utf-8")

account_add_block = """                if (!UserConfig.hasPremiumOnAccounts()) {
                    freeAccounts -= (UserConfig.MAX_ACCOUNT_COUNT - UserConfig.MAX_ACCOUNT_DEFAULT_COUNT);
                }
                if (freeAccounts > 0 && availableAccount != null) {
                    presentFragment(new LoginActivity(availableAccount));
                } else if (!UserConfig.hasPremiumOnAccounts()) {
                    LimitReachedBottomSheet limitReachedBottomSheet = new LimitReachedBottomSheet(this, getContext(), TYPE_ACCOUNTS, currentAccount, null);
                    showDialog(limitReachedBottomSheet);
                }"""
account_add_unlimited = """                if (freeAccounts > 0 && availableAccount != null) {
                    presentFragment(new LoginActivity(availableAccount));
                }"""
patch_account_source("TMessagesProj/src/main/java/org/telegram/ui/LogoutActivity.java", [
    (account_add_block, account_add_unlimited, "LogoutActivity ten-account add flow")
])
main_tabs_add_block = """                if (!UserConfig.hasPremiumOnAccounts()) {
                    freeAccounts -= (UserConfig.MAX_ACCOUNT_COUNT - UserConfig.MAX_ACCOUNT_DEFAULT_COUNT);
                }
                if (freeAccounts > 0 && availableAccount != null) {
                    presentFragment(new LoginActivity(availableAccount));
                } else if (!UserConfig.hasPremiumOnAccounts()) {
                    showDialog(new LimitReachedBottomSheet(this, getContext(), TYPE_ACCOUNTS, currentAccount, null));
                }"""
main_tabs_add_unlimited = """                if (freeAccounts > 0 && availableAccount != null) {
                    presentFragment(new LoginActivity(availableAccount));
                }"""
patch_account_source("TMessagesProj/src/main/java/org/telegram/ui/MainTabsActivity.java", [
    (main_tabs_add_block, main_tabs_add_unlimited, "MainTabsActivity ten-account add flow")
])
drawer_limit = "        return UserConfig.hasPremiumOnAccounts() ? free : free - UserConfig.MAX_ACCOUNT_COUNT / 2;"
patch_account_source("TMessagesProj/src/main/java/app/exteraless/drawer/DrawerAccountPickerView.java", [
    (drawer_limit, "        return free;", "drawer account picker ten-account limit")
])
drawer_premium_sheet = """        if (UserConfig.hasPremiumOnAccounts()) {
            return;
        }
        final BaseFragment lastFragment = LaunchActivity.getSafeLastFragment();
        if (lastFragment == null) {
            return;
        }
        lastFragment.showDialog(new LimitReachedBottomSheet(lastFragment, launchActivity,
                LimitReachedBottomSheet.TYPE_ACCOUNTS, lastFragment.getCurrentAccount(), null));"""
patch_account_source("TMessagesProj/src/main/java/app/exteraless/drawer/DrawerAccountPickerView.java", [
    (drawer_premium_sheet, "        return;", "drawer account picker premium-only account limit sheet")
])
userinfo_premium_upsell = """            if (!UserConfig.hasPremiumOnAccounts()) {
                final int moreAccounts = Math.max(0, UserConfig.getMaxAccountCount() - UserConfig.getActivatedAccountsCount());
                items.add(UItem.asShadow(
                    TextUtils.concat(
                        moreAccounts > 0 ? LocaleController.formatPluralStringComma("AddAccountInfo1", moreAccounts) + " " : "",
                        replaceSingleTag(LocaleController.formatPluralStringComma("AddAccountInfo2", UserConfig.getMaxAccountCount()), () -> {
                            presentFragment(new PremiumPreviewFragment("add_account"));
                        })
                    )
                ));
            } else {
                items.add(UItem.asShadow(null));
            }"""
patch_account_source("TMessagesProj/src/main/java/org/telegram/ui/UserInfoActivity.java", [
    (userinfo_premium_upsell, "            items.add(UItem.asShadow(null));", "account profile premium-only account upsell")
])

# Profile plugin startup and load UI-affecting plugins before non-UI plugins.
# Dependencies are kept ahead of their dependants; no plugin is dropped or disabled.
plugin_startup_old = """    public void rescanAndLoadEnabled() {
        rescanPlugins();
        if (isSafeMode()) {
            FileLog.d("PluginsController: safe mode, no plugins loaded");
            return;
        }
        List<Plugin> snapshot = getPluginsSnapshot();
        for (Plugin p : snapshot) {
            if (p.enabled && !p.loaded && p.loadError == null) {
                loadPluginInternal(p);
            }
        }
    }"""
plugin_startup_new = """    public void rescanAndLoadEnabled() {
        final long startupStart = System.nanoTime();
        rescanPlugins();
        final long scanMs = (System.nanoTime() - startupStart) / 1_000_000L;
        if (isSafeMode()) {
            FileLog.d("PluginsController: safe mode, no plugins loaded; scan=" + scanMs + " ms");
            return;
        }
        List<Plugin> snapshot = getPluginsSnapshot();
        List<Plugin> ordered = orderPluginsForStartup(snapshot);
        int attempted = 0;
        int loaded = 0;
        final long loadStart = System.nanoTime();
        for (Plugin p : ordered) {
            if (p.enabled && !p.loaded && p.loadError == null) {
                attempted++;
                final long pluginStart = System.nanoTime();
                boolean ok = loadPluginInternal(p);
                final long pluginMs = (System.nanoTime() - pluginStart) / 1_000_000L;
                if (ok) loaded++;
                FileLog.d("PluginsController: startup plugin " + p.id + " " + (ok ? "loaded" : "failed") + " in " + pluginMs + " ms");
            }
        }
        final long loadMs = (System.nanoTime() - loadStart) / 1_000_000L;
        final long totalMs = (System.nanoTime() - startupStart) / 1_000_000L;
        FileLog.d("PluginsController: startup profile scan=" + scanMs + " ms, load=" + loadMs + " ms, plugins=" + loaded + "/" + attempted + ", total=" + totalMs + " ms");
    }

    private List<Plugin> orderPluginsForStartup(List<Plugin> snapshot) {
        Map<String, Plugin> byId = new HashMap<>();
        for (Plugin plugin : snapshot) {
            if (plugin.id != null) byId.put(plugin.id, plugin);
        }
        List<Plugin> candidates = new ArrayList<>(snapshot);
        candidates.sort(Comparator.comparingInt(this::startupPriority).reversed()
                .thenComparing(plugin -> plugin.id == null ? "" : plugin.id));
        List<Plugin> ordered = new ArrayList<>();
        Set<String> visiting = new HashSet<>();
        Set<String> visited = new HashSet<>();
        for (Plugin plugin : candidates) {
            appendStartupPlugin(plugin, byId, visiting, visited, ordered);
        }
        return ordered;
    }

    private void appendStartupPlugin(Plugin plugin, Map<String, Plugin> byId,
                                     Set<String> visiting, Set<String> visited, List<Plugin> ordered) {
        if (plugin == null || plugin.id == null || visited.contains(plugin.id)) return;
        if (!visiting.add(plugin.id)) return;
        if (plugin.enabled && plugin.requires != null) {
            for (String dependencyId : plugin.requires.keySet()) {
                Plugin dependency = byId.get(dependencyId);
                if (dependency != null && dependency.enabled && dependency.loadError == null) {
                    appendStartupPlugin(dependency, byId, visiting, visited, ordered);
                }
            }
        }
        visiting.remove(plugin.id);
        if (visited.add(plugin.id)) ordered.add(plugin);
    }

    private int startupPriority(Plugin plugin) {
        int priority = 0;
        if (plugin.permissions != null) {
            if (plugin.permissions.contains("ui")) priority += 100;
            if (plugin.permissions.contains("native")) priority += 40;
        }
        String identity = ((plugin.id == null ? "" : plugin.id) + " "
                + (plugin.name == null ? "" : plugin.name) + " "
                + (plugin.description == null ? "" : plugin.description)).toLowerCase(Locale.ROOT);
        if (identity.contains("theme") || identity.contains("appearance") || identity.contains("navigation")
                || identity.contains("bottom") || identity.contains("tabs") || identity.contains("glass")
                || identity.contains("style") || identity.contains("animation") || identity.contains("ui")) {
            priority += 20;
        }
        return priority;
    }"""
patch_account_source("TMessagesProj/src/main/java/app/exteraless/plugins/PluginsController.java", [
    (plugin_startup_old, plugin_startup_new, "plugin startup profiling and UI-first ordering")
])

app_name_source = root / "TMessagesProj/src/main/res/values/strings_oe.xml"
app_name_text = app_name_source.read_text(encoding="utf-8")
old_app_name = '<string name="OpenExtera" translatable="false">exteraless</string>'
new_app_name = '<string name="OpenExtera" translatable="false">عيون الهاوية</string>'
if app_name_text.count(old_app_name) == 1:
    app_name_text = app_name_text.replace(old_app_name, new_app_name, 1)
elif app_name_text.count(new_app_name) != 1:
    raise SystemExit("Aurelia patch stopped: app-name resource is neither upstream nor already branded")
app_name_source.write_text(app_name_text, encoding="utf-8")

launcher_name_source = root / "TMessagesProj/src/main/res/values/strings_nax.xml"
launcher_name_text = launcher_name_source.read_text(encoding="utf-8")
old_launcher_name = '<string name="NagramX" translatable="false">exteraless</string>'
new_launcher_name = '<string name="NagramX" translatable="false">عيون الهاوية</string>'
if launcher_name_text.count(old_launcher_name) == 1:
    launcher_name_text = launcher_name_text.replace(old_launcher_name, new_launcher_name, 1)
elif launcher_name_text.count(new_launcher_name) != 1:
    raise SystemExit("Aurelia patch stopped: launcher-name resource is neither upstream nor already branded")
launcher_name_source.write_text(launcher_name_text, encoding="utf-8")

appearance_config_source = root / "TMessagesProj/src/main/kotlin/app/exteraless/appearance/AppearanceConfig.kt"
appearance_config_text = appearance_config_source.read_text(encoding="utf-8")
old_nav_default = 'addConfig("OEAppearanceIosNavigationBarStyle", ConfigItem.configTypeBool, false)'
if appearance_config_text.count(old_nav_default) != 1:
    raise SystemExit("Aurelia patch stopped: floating navigation default anchor changed")
appearance_config_text = appearance_config_text.replace(
    old_nav_default,
    'addConfig("OEAppearanceIosNavigationBarStyle", ConfigItem.configTypeBool, true)',
    1
)
appearance_config_source.write_text(appearance_config_text, encoding="utf-8")

# Apply the graphite/cream palette after the selected theme accent has been resolved.
# This prevents a previously selected blue/custom Telegram theme from overriding Abysside.
theme_runtime_source = root / "TMessagesProj/src/main/java/org/telegram/ui/ActionBar/Theme.java"
theme_runtime_text = theme_runtime_source.read_text(encoding="utf-8")
old_runtime_palette_anchor = """        applyCalculatedTableColors(currentColorsNoAccent, currentColors, currentTheme.isDark());
        applyCalculatedArticleCodeColors(currentColorsNoAccent, currentColors, currentTheme.isDark());
        if (!messages) {"""
new_runtime_palette_anchor = """        applyCalculatedTableColors(currentColorsNoAccent, currentColors, currentTheme.isDark());
        applyCalculatedArticleCodeColors(currentColorsNoAccent, currentColors, currentTheme.isDark());
        AureliaTheme.apply(currentColors);
        if (!messages) {"""
if theme_runtime_text.count(old_runtime_palette_anchor) != 1:
    raise SystemExit("Aurelia patch stopped: active theme palette anchor changed")
theme_runtime_text = theme_runtime_text.replace(old_runtime_palette_anchor, new_runtime_palette_anchor, 1)
theme_runtime_source.write_text(theme_runtime_text, encoding="utf-8")

theme_colors_source = root / "TMessagesProj/src/main/java/org/telegram/ui/ActionBar/ThemeColors.java"
theme_colors_text = theme_colors_source.read_text(encoding="utf-8")
for old_color, new_color in (
    ("public static final int TELEGRAM_COLOR = 0xFF229AF0;", "public static final int TELEGRAM_COLOR = 0xFFF2E6D8;"),
    ("public static final int TELEGRAM_COLOR_TEXT = 0xFF298ACF;", "public static final int TELEGRAM_COLOR_TEXT = 0xFFF2E6D8;"),
    ("public static final int DEFAULT_BLACK_TEXT = 0xFF1A1D21;", "public static final int DEFAULT_BLACK_TEXT = 0xFFFFFFFF;"),
):
    if theme_colors_text.count(old_color) != 1:
        raise SystemExit("Aurelia patch stopped: default accent constants changed")
    theme_colors_text = theme_colors_text.replace(old_color, new_color, 1)
if theme_colors_text.count("        return defaultColors;") != 1:
    raise SystemExit("Aurelia patch stopped: default theme palette anchor changed")
theme_colors_text = theme_colors_text.replace(
    "        return defaultColors;",
    "        AureliaTheme.apply(defaultColors);\n        return defaultColors;",
    1
)
theme_colors_source.write_text(theme_colors_text, encoding="utf-8")

android_utils_source = root / "TMessagesProj/src/main/java/org/telegram/messenger/AndroidUtilities.java"
android_utils_text = android_utils_source.read_text(encoding="utf-8")
old_typeface_method = """    public static Typeface getTypeface(String assetPath) {
        return typefaceCache.computeIfAbsent(assetPath, path -> {
            try {
                if (NekoConfig.typeface.Bool()) {
                    return TypefaceHelper.createTypeface(path);
                }
                return TypefaceHelper.createTypefaceFromAsset(path);
            } catch (Exception e) {
                FileLog.e("Could not get typeface '" + assetPath + "' because " + e.getMessage());
                return null;
            }
        });
    }"""
new_typeface_method = """    public static Typeface getTypeface(String assetPath) {
        return typefaceCache.computeIfAbsent(assetPath, path -> {
            String name = path == null ? "" : path.toLowerCase(java.util.Locale.ROOT);
            if (name.contains("mono")) {
                return Typeface.create("monospace", Typeface.NORMAL);
            }
            String family = name.contains("medium") ? "sans-serif-medium" : "sans-serif";
            int style = name.contains("bold") ? Typeface.BOLD : Typeface.NORMAL;
            if (name.contains("italic")) style |= Typeface.ITALIC;
            return Typeface.create(family, style);
        });
    }"""
if android_utils_text.count(old_typeface_method) != 1:
    raise SystemExit("Aurelia patch stopped: AndroidUtilities typeface method changed")
android_utils_text = android_utils_text.replace(old_typeface_method, new_typeface_method, 1)
android_utils_source.write_text(android_utils_text, encoding="utf-8")

dialogs_source = root / "TMessagesProj/src/main/java/org/telegram/ui/DialogsActivity.java"
dialogs_text = dialogs_source.read_text(encoding="utf-8")

def replace_dialogs_once(old, new, label):
    global dialogs_text
    count = dialogs_text.count(old)
    if count != 1:
        raise SystemExit(f"Aurelia patch stopped: expected one {label}, found {count}")
    dialogs_text = dialogs_text.replace(old, new, 1)

replace_dialogs_once(
    "    private boolean wasDrawn;\n",
    "    private boolean wasDrawn;\n    private boolean aureliaHeaderHidden;\n",
    "main header visibility state"
)
replace_dialogs_once(
    "                    if (contentView != null) {\n                        contentView.updateBlurContent();\n                    }\n                    viewPage.dialogsItemAnimator.onListScroll(-dy);",
    "                    if (contentView != null) {\n                        contentView.updateBlurContent();\n                    }\n"
    "                    if (!onlySelect && selectedDialogs.isEmpty() && viewPage.dialogsType == DIALOGS_TYPE_DEFAULT && actionBar != null) {\n"
    "                        boolean autoHideHeader = ApplicationLoader.applicationContext.getSharedPreferences(\"aurelia_ui\", Context.MODE_PRIVATE).getBoolean(\"scroll_header\", true);\n"
    "                        boolean reducedMotion = ApplicationLoader.applicationContext.getSharedPreferences(\"aurelia_ui\", Context.MODE_PRIVATE).getBoolean(\"reduce_motion\", false);\n"
    "                        boolean hideHeader = autoHideHeader && !reducedMotion && dy > dp(3) && recyclerView.canScrollVertically(-1);\n"
    "                        if (dy < -dp(3) || !autoHideHeader || reducedMotion) hideHeader = false;\n"
    "                        View aureliaTitleView = actionBar.getTitleTextView();\n"
    "                        if (aureliaTitleView != null && hideHeader != aureliaHeaderHidden) {\n"
    "                            aureliaHeaderHidden = hideHeader;\n"
    "                            aureliaTitleView.animate().cancel();\n"
    "                            aureliaTitleView.animate().alpha(hideHeader ? 0f : 1f)\n"
    "                                    .translationY(hideHeader ? -dp(10) : 0f)\n"
    "                                    .setDuration(220L).setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT).start();\n"
    "                        }\n"
    "                    }\n"
    "                    viewPage.dialogsItemAnimator.onListScroll(-dy);",
    "main header scroll animation"
)
dialogs_source.write_text(dialogs_text, encoding="utf-8")


# Replace the stock chat wallpaper with Aurelia's subtle embossed ring texture.
chat_activity_source = root / "TMessagesProj/src/main/java/org/telegram/ui/ChatActivity.java"
chat_activity_text = chat_activity_source.read_text(encoding="utf-8")
chat_list_anchor = "chatListView = new ChatListRecyclerView(context, themeDelegate) {"
dispatch_anchor = "            protected void dispatchDraw(Canvas canvas) {"
chat_list_start = chat_activity_text.find(chat_list_anchor)
if chat_list_start < 0:
    raise SystemExit("Aurelia patch stopped: chat list creation anchor changed")
dispatch_position = chat_activity_text.find(dispatch_anchor, chat_list_start)
if dispatch_position < 0:
    raise SystemExit("Aurelia patch stopped: chat list dispatchDraw anchor changed")
chat_activity_text = (
    chat_activity_text[:dispatch_position]
    + chat_activity_text[dispatch_position:].replace(
        dispatch_anchor,
        dispatch_anchor
        + "\n                org.telegram.ui.Components.AureliaWallpaperDrawable.draw(canvas, getWidth(), getHeight(), getResources().getDisplayMetrics().density);",
        1
    )
)
chat_activity_source.write_text(chat_activity_text, encoding="utf-8")

profile_source = root / "TMessagesProj/src/main/java/org/telegram/ui/ProfileActivity2.java"
profile_text = profile_source.read_text(encoding="utf-8")
profile_text = replace_once_in(
    profile_text,
    "        actionBar.setBackgroundColor(Color.TRANSPARENT);\n",
    "        actionBar.setBackgroundColor(Color.TRANSPARENT);\n"
    "        actionBar.setBackButtonImage(R.drawable.aurelia_ic_back);\n"
    "        actionBar.setItemsColor(org.telegram.ui.Components.AureliaStyle.ACCENT, false);\n",
    "Aurelia profile action icons"
)
profile_text = replace_once_in(
    profile_text,
    "import android.graphics.Color;\n",
    "import android.graphics.Color;\n"
    "import android.graphics.ColorMatrix;\n"
    "import android.graphics.ColorMatrixColorFilter;\n"
    "import android.graphics.Typeface;\n",
    "Aurelia monochrome profile imports"
)
profile_text = replace_once_in(
    profile_text,
    "        avatarsViewPager.setChatInfo(chatInfo);\n"
    "        container.addView(avatarsViewPager, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.FILL));\n",
    "        avatarsViewPager.setChatInfo(chatInfo);\n"
    "        ColorMatrix aureliaProfileMatrix = new ColorMatrix();\n"
    "        aureliaProfileMatrix.setSaturation(0f);\n"
    "        Paint aureliaProfilePaint = new Paint(Paint.ANTI_ALIAS_FLAG);\n"
    "        aureliaProfilePaint.setColorFilter(new ColorMatrixColorFilter(aureliaProfileMatrix));\n"
    "        avatarsViewPager.setLayerType(View.LAYER_TYPE_HARDWARE, aureliaProfilePaint);\n"
    "        container.addView(avatarsViewPager, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.FILL));\n"
    "        container.addView(new org.telegram.ui.Components.AureliaProfileHeroOverlay(context), LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.FILL));\n",
    "Aurelia monochrome profile hero"
)
profile_text = replace_once_in(
    profile_text,
    "                setMeasuredDimension(w, w);\n",
    "                setMeasuredDimension(w, org.telegram.ui.Components.AureliaProfileHeroOverlay.heightForWidth(w));\n",
    "Aurelia profile hero height"
)
profile_text = replace_once_in(
    profile_text,
    "        avatarImage = new AvatarImage(context, resourceProvider);\n",
    "        avatarImage = new AvatarImage(context, resourceProvider);\n"
    "        avatarImage.imageReceiver.setColorFilter(new ColorMatrixColorFilter(aureliaProfileMatrix));\n",
    "Aurelia monochrome profile portrait"
)
profile_text = replace_once_in(
    profile_text,
    "        title.setTextSize(25);\n",
    "        title.setTextSize(20);\n"
    "        title.setTypeface(Typeface.create(\"sans-serif-medium\", Typeface.NORMAL));\n",
    "Aurelia profile title typography"
)
profile_text = replace_once_in(
    profile_text,
    "        final float titleScale = lerp3(dpf2(18), dpf2(22), dpf2(25), top) / dpf2(25);",
    "        final float titleScale = lerp3(dpf2(16), dpf2(18), dpf2(20), top) / dpf2(20);",
    "Aurelia profile title scale"
)
profile_source.write_text(profile_text, encoding="utf-8")

pill_config_source = root / "TMessagesProj/src/main/kotlin/app/exteraless/pillstack/PillStackConfig.kt"
pill_config_text = pill_config_source.read_text(encoding="utf-8")
pill_config_text = replace_once_in(
    pill_config_text,
    'private const val DEFAULT_ACTIVE = "5,6"',
    'private const val DEFAULT_ACTIVE = "6"',
    "remove the cache-size pill from the default search row"
)
pill_config_text = replace_once_in(
    pill_config_text,
    "            activePills.clear()\n            activePills.addAll(parseList(activePillsRaw.String()))\n",
    "            // Aurelia: migrate the old default layout without deleting the cache pill itself.\n"
    "            if (activePillsRaw.String() == \"5,6\") {\n"
    "                activePillsRaw.setConfigString(DEFAULT_ACTIVE)\n"
    "            }\n"
    "            activePills.clear()\n"
    "            activePills.addAll(parseList(activePillsRaw.String()))\n",
    "migrate the old default cache-size pill out of the search row"
)
pill_config_source.write_text(pill_config_text, encoding="utf-8")

dialogs_source = root / "TMessagesProj/src/main/java/org/telegram/ui/DialogsActivity.java"
dialogs_text = dialogs_source.read_text(encoding="utf-8")
if dialogs_text.count("setRadius(dp(18));") != 2:
    raise SystemExit("Aurelia patch stopped: expected two default folder/search tab radii")
dialogs_text = dialogs_text.replace("setRadius(dp(18));", "setRadius(dp(28));")
if dialogs_text.count("setPadding(dp(6.666f));") != 2:
    raise SystemExit("Aurelia patch stopped: expected two default glass tab paddings")
dialogs_text = dialogs_text.replace("setPadding(dp(6.666f));", "setPadding(dp(1));")
dialogs_text = replace_once_in(
    dialogs_text,
    "contentView.addView(searchTabsAndFiltersLayout, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, SEARCH_TABS_HEIGHT, Gravity.TOP, 4, 0, 4, 0));",
    "contentView.addView(searchTabsAndFiltersLayout, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, SEARCH_TABS_HEIGHT, Gravity.TOP, 12, 0, 12, 0));",
    "inset search filters capsule"
)
dialogs_text = replace_once_in(
    dialogs_text,
    "contentView.addView(filterTabsView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 36 + 7 + 7, Gravity.TOP, 4, 0, 4, 0));",
    "contentView.addView(filterTabsView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 36 + 7 + 7, Gravity.TOP, 12, 0, 12, 0));",
    "inset folder tabs capsule"
)
dialogs_text = replace_once_in(
    dialogs_text,
    "contentView.addView(fragmentSearchField, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 48, Gravity.TOP, 7, -2, 7, 0));",
    "contentView.addView(fragmentSearchField, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 48, Gravity.TOP, 12, 0, 12, 0));",
    "inset main search capsule"
)
dialogs_source.write_text(dialogs_text, encoding="utf-8")

search_field_source = root / "TMessagesProj/src/main/java/org/telegram/ui/Components/FragmentSearchField.java"
search_field_text = search_field_source.read_text(encoding="utf-8")
search_field_text = replace_once_in(
    search_field_text,
    "        drawable.setRadius(dp(20));\n",
    "        drawable.setRadius(dp(24));\n",
    "Aurelia search capsule radius"
)
search_field_text = replace_once_in(
    search_field_text,
    "        drawable.setPadding(dp(4));\n",
    "        drawable.setPadding(dp(1));\n",
    "Aurelia search capsule single stroke inset"
)
search_field_text = replace_once_in(
    search_field_text,
    "        searchIcon.setImageResource(R.drawable.outline_search_1_24);\n",
    "        searchIcon.setImageResource(R.drawable.aurelia_ic_search);\n",
    "Aurelia search vector"
)
search_field_text = replace_once_in(
    search_field_text,
    "        searchIcon.setColorFilter(getThemedColor(Theme.key_windowBackgroundWhiteBlackText, 0.6f), PorterDuff.Mode.MULTIPLY);\n",
    "        searchIcon.setColorFilter(getThemedColor(Theme.key_glass_defaultIcon), PorterDuff.Mode.SRC_IN);\n",
    "Aurelia search icon tint"
)
search_field_source.write_text(search_field_text, encoding="utf-8")

animated_icon_source = root / "TMessagesProj/src/main/java/org/telegram/ui/Components/ChatActivityEnterViewAnimatedIconView.java"
animated_icon_text = animated_icon_source.read_text(encoding="utf-8")
animated_icon_text = replace_once_in(
    animated_icon_text,
    "            case VOICE: return R.drawable.input_mic_pressed;\n",
    "            case VOICE: return R.drawable.aurelia_ic_mic;\n",
    "Aurelia animated microphone fallback"
)
animated_icon_text = replace_once_in(
    animated_icon_text,
    "            default: return R.drawable.input_smile;\n",
    "            default: return R.drawable.aurelia_ic_emoji;\n",
    "Aurelia emoji fallback"
)
animated_icon_source.write_text(animated_icon_text, encoding="utf-8")

static_icon_source = root / "TMessagesProj/src/main/java/app/exteraless/components/ChatActivityEnterViewStaticIconView.java"
static_icon_text = static_icon_source.read_text(encoding="utf-8")
static_icon_text = replace_once_in(
    static_icon_text,
    "        VOICE(R.drawable.input_mic_pressed),\n",
    "        VOICE(R.drawable.aurelia_ic_mic),\n",
    "Aurelia static microphone icon"
)
static_icon_source.write_text(static_icon_text, encoding="utf-8")

dialogs_source = root / "TMessagesProj/src/main/java/org/telegram/ui/DialogsActivity.java"
dialogs_text = dialogs_source.read_text(encoding="utf-8")
dialogs_text = replace_once_in(
    dialogs_text,
    "        floatingButton3 = new FragmentFloatingButton(context, resourceProvider);\n",
    "        floatingButton3 = new FragmentFloatingButton(context, resourceProvider);\n"
    "        floatingButton3.setImageResource(R.drawable.aurelia_ic_new_chat);\n",
    "Aurelia new-chat button initial icon"
)
dialogs_text = replace_once_in(
    dialogs_text,
    "floatingButton3.setImageResource(R.drawable.filled_fab_compose_32);",
    "floatingButton3.setImageResource(R.drawable.aurelia_ic_new_chat);",
    "Aurelia new-chat button restored icon"
)
dialogs_source.write_text(dialogs_text, encoding="utf-8")

menu_source = root / "TMessagesProj/src/main/java/app/exteraless/drawer/MainMenuHelper.java"
menu_text = menu_source.read_text(encoding="utf-8")
if menu_text.count("R.drawable.msg_calls") != 2:
    raise SystemExit("Aurelia patch stopped: expected two calls menu icons")
menu_text = menu_text.replace("R.drawable.msg_calls", "R.drawable.aurelia_ic_call")
if menu_text.count("R.drawable.msg_saved") != 2:
    raise SystemExit("Aurelia patch stopped: expected two Saved Messages icons")
menu_text = menu_text.replace("R.drawable.msg_saved", "R.drawable.aurelia_ic_saved")
menu_source.write_text(menu_text, encoding="utf-8")

main_tabs_source = root / "TMessagesProj/src/main/java/org/telegram/ui/MainTabsActivity.java"
main_tabs_text = main_tabs_source.read_text(encoding="utf-8")
main_tabs_text = replace_once_in(
    main_tabs_text,
    "o.add(R.drawable.msg_calls, getString(R.string.VoipChatRecentCalls), () -> {",
    "o.add(R.drawable.aurelia_ic_call, getString(R.string.VoipChatRecentCalls), () -> {",
    "Aurelia calls shortcut icon"
)
main_tabs_text = replace_once_in(
    main_tabs_text,
    "o.add(R.drawable.msg_settings, getString(R.string.FeedSettings), () -> presentFragment(new FeedChannelsActivity()));",
    "o.add(R.drawable.aurelia_ic_settings, getString(R.string.FeedSettings), () -> presentFragment(new FeedChannelsActivity()));",
    "Aurelia settings shortcut icon"
)
main_tabs_source.write_text(main_tabs_text, encoding="utf-8")


chat_activity_source = root / "TMessagesProj/src/main/java/org/telegram/ui/ChatActivity.java"
chat_activity_text = chat_activity_source.read_text(encoding="utf-8")
chat_activity_text = replace_once_in(
    chat_activity_text,
    "            searchIconItem = menu.addItem(search, isSupportedTags() ? R.drawable.navbar_search_tag : R.drawable.outline_header_search);\n",
    "            searchIconItem = menu.addItem(search, isSupportedTags() ? R.drawable.navbar_search_tag : R.drawable.aurelia_ic_search);\n",
    "Aurelia chat search shortcut icon"
)
chat_activity_text = replace_once_in(
    chat_activity_text,
    "            searchItem = menu.addItem(chat_menu_search, R.drawable.outline_header_search, themeDelegate);\n",
    "            searchItem = menu.addItem(chat_menu_search, R.drawable.aurelia_ic_search, themeDelegate);\n",
    "Aurelia chat search field icon"
)
chat_activity_text = replace_once_in(
    chat_activity_text,
    "                audioCallIconItem = menu.lazilyAddItem(call, R.drawable.call, themeDelegate);\n",
    "                audioCallIconItem = menu.lazilyAddItem(call, R.drawable.aurelia_ic_call, themeDelegate);\n",
    "Aurelia chat header call icon"
)
chat_activity_source.write_text(chat_activity_text, encoding="utf-8")

glass_tab_source = root / "TMessagesProj/src/main/java/org/telegram/ui/Components/glass/GlassTabView.java"
glass_tab_text = glass_tab_source.read_text(encoding="utf-8")
glass_tab_text = replace_once_in(
    glass_tab_text,
    "import android.graphics.drawable.Drawable;\n",
    "import android.graphics.drawable.Drawable;\n"
    "import android.graphics.drawable.GradientDrawable;\n",
    "Aurelia profile-tab border import"
)
glass_tab_text = replace_once_in(
    glass_tab_text,
    "import org.telegram.ui.Components.BackupImageView;\n",
    "import org.telegram.ui.Components.BackupImageView;\n"
    "import org.telegram.ui.Components.AureliaStyle;\n",
    "Aurelia profile-tab style import"
)
glass_tab_text = replace_once_in(
    glass_tab_text,
    "        backupImageView.setRoundRadius(dp(11));\n"
    "        tab.backupImageView = backupImageView;\n\n"
    "        tab.addView(backupImageView, LayoutHelper.createFrame(22, 22, Gravity.CENTER_HORIZONTAL | Gravity.TOP, 0, 5, 0, 0));",
    "        backupImageView.setRoundRadius(dp(11));\n"
    "        tab.backupImageView = backupImageView;\n\n"
    "        FrameLayout avatarBorderContainer = new FrameLayout(context);\n"
    "        GradientDrawable avatarBorder = new GradientDrawable();\n"
    "        avatarBorder.setShape(GradientDrawable.OVAL);\n"
    "        avatarBorder.setColor(Color.TRANSPARENT);\n"
    "        avatarBorder.setStroke(Math.max(1, dp(0.5f)), AureliaStyle.GLASS_STROKE);\n"
    "        avatarBorderContainer.setBackground(avatarBorder);\n"
    "        avatarBorderContainer.setClipToOutline(true);\n"
    "        avatarBorderContainer.addView(backupImageView, LayoutHelper.createFrame(22, 22, Gravity.CENTER));\n"
    "        tab.addView(avatarBorderContainer, LayoutHelper.createFrame(24, 24, Gravity.CENTER_HORIZONTAL | Gravity.TOP, 0, 4, 0, 0));",
    "Aurelia 24dp profile avatar with a fine glass outline"
)
glass_tab_source.write_text(glass_tab_text, encoding="utf-8")

main_tabs_layout_source = root / "TMessagesProj/src/main/java/org/telegram/ui/MainTabsLayout.java"
main_tabs_layout_text = main_tabs_layout_source.read_text(encoding="utf-8")
if main_tabs_layout_text.count("import app.exteraless.appearance.MainTabsUiHelper;") != 1:
    raise SystemExit("Aurelia patch stopped: MainTabsLayout import changed")
main_tabs_layout_text = main_tabs_layout_text.replace(
    "import app.exteraless.appearance.MainTabsUiHelper;",
    "import app.exteraless.appearance.MainTabsUiHelper;\n"
    "import org.telegram.ui.Components.AureliaPerformance;",
    1
)
old_tab_width_allocation = """        int l = 0;
        for (int a = 0, N = getChildCount(); a < N; a++) {
            if (!isViewVisible(getChildAt(a))) {
                continue;
            }

            tabsWidth[a] = Math.round(tabsTextWidthWithMargin[a]);
            tabsLeftPos[a] = l;
            l += tabsWidth[a];
        }"""
new_tab_width_allocation = """        int l = 0;
        if (MainTabsUiHelper.isIosNavigationBar() && visibleChildCount > 1) {
            float totalAureliaWeight = 0f;
            int lastVisibleTab = -1;
            for (int a = 0, N = getChildCount(); a < N; a++) {
                if (isViewVisible(getChildAt(a))) {
                    totalAureliaWeight += MainTabsUiHelper.getAureliaTabWidthWeight(a);
                    lastVisibleTab = a;
                }
            }
            int usedAureliaWidth = 0;
            for (int a = 0, N = getChildCount(); a < N; a++) {
                if (!isViewVisible(getChildAt(a))) {
                    continue;
                }
                final int tabWidth = a == lastVisibleTab
                        ? maxTotalWidthForTabs - usedAureliaWidth
                        : Math.round(maxTotalWidthForTabs * MainTabsUiHelper.getAureliaTabWidthWeight(a) / totalAureliaWeight);
                tabsWidth[a] = tabWidth;
                tabsLeftPos[a] = l;
                l += tabWidth;
                usedAureliaWidth += tabWidth;
            }
        } else {
            for (int a = 0, N = getChildCount(); a < N; a++) {
                if (!isViewVisible(getChildAt(a))) {
                    continue;
                }

                tabsWidth[a] = Math.round(tabsTextWidthWithMargin[a]);
                tabsLeftPos[a] = l;
                l += tabsWidth[a];
            }
        }"""
if main_tabs_layout_text.count(old_tab_width_allocation) != 1:
    raise SystemExit("Aurelia patch stopped: MainTabsLayout width allocation changed")
main_tabs_layout_text = main_tabs_layout_text.replace(old_tab_width_allocation, new_tab_width_allocation, 1)
old_tab_select = """    public void setTabSelected(View tab, boolean animated) {
        for (int a = 0, N = getChildCount(); a < N; a++) {
            final View child = getChildAt(a);
            if (child instanceof GlassTabView) {
                ((GlassTabView) child).setSelected(child == tab, animated);
            }
        }
    }"""
new_tab_select = """    public void setTabSelected(View tab, boolean animated) {
        animated = animated && !AureliaPerformance.isReducedMotion(getContext());
        for (int a = 0, N = getChildCount(); a < N; a++) {
            final View child = getChildAt(a);
            if (child instanceof GlassTabView) {
                ((GlassTabView) child).setSelected(child == tab, animated);
            }
        }
    }"""
if main_tabs_layout_text.count(old_tab_select) != 1:
    raise SystemExit("Aurelia patch stopped: MainTabsLayout selection method changed")
main_tabs_layout_text = main_tabs_layout_text.replace(old_tab_select, new_tab_select, 1)
main_tabs_layout_source.write_text(main_tabs_layout_text, encoding="utf-8")

main_tabs_source = root / "TMessagesProj/src/main/java/org/telegram/ui/MainTabsActivity.java"
main_tabs_text = main_tabs_source.read_text(encoding="utf-8")
if main_tabs_text.count("import org.telegram.ui.Components.LayoutHelper;") != 1:
    raise SystemExit("Aurelia patch stopped: MainTabsActivity imports changed")
main_tabs_text = main_tabs_text.replace(
    "import org.telegram.ui.Components.LayoutHelper;",
    "import org.telegram.ui.Components.LayoutHelper;\n"
    "import org.telegram.ui.Components.AureliaStyle;\n"
    "import org.telegram.ui.Components.AureliaPerformance;",
    1
)

replace_tabs_once = "        final boolean compact = MainTabsHelper.isMainTabsHideTitleStyle();"
if main_tabs_text.count(replace_tabs_once) != 1:
    raise SystemExit("Aurelia patch stopped: bottom navigation compact-mode anchor changed")
main_tabs_text = main_tabs_text.replace(
    replace_tabs_once,
    "        final boolean compact = true; // Aurelia: icon-only floating navigation, no labels",
    1
)
old_tabs_blur = """        BlurredBackgroundDrawableViewFactory iBlur3FactoryGlass = new BlurredBackgroundDrawableViewFactory(iBlur3SourceTabGlass != null ? iBlur3SourceTabGlass : iBlur3SourceColor);
        iBlur3FactoryGlass.setSourceRootView(viewPositionWatcher, contentView);
        iBlur3FactoryGlass.setLiquidGlassEffectAllowed(LiteMode.isEnabled(LiteMode.FLAG_LIQUID_GLASS));

        tabsViewBackground = iBlur3FactoryGlass.create(tabsView, BlurredBackgroundProviderImpl.mainTabs(resourceProvider));
        tabsViewBackground.setRadius(MainTabsUiHelper.getBackgroundRadius());
        tabsViewBackground.setPadding(MainTabsUiHelper.getBackgroundInset());
        tabsView.setBackground(tabsViewBackground);

        BlurredBackgroundDrawableViewFactory iBlur3FactoryFade = new BlurredBackgroundDrawableViewFactory(iBlur3SourceColor);
        iBlur3FactoryFade.setSourceRootView(viewPositionWatcher, contentView);

        fadeView = new View(context);
        BlurredBackgroundWithFadeDrawable fadeDrawable = new BlurredBackgroundWithFadeDrawable(iBlur3FactoryFade.create(fadeView, null));
        fadeDrawable.setFadeHeight(dp(60), true);
        fadeView.setBackground(fadeDrawable);"""
new_tabs_blur = """        fadeView = new View(context);
        if (AureliaPerformance.shouldUseBlur(context)) {
            BlurredBackgroundDrawableViewFactory iBlur3FactoryGlass = new BlurredBackgroundDrawableViewFactory(iBlur3SourceTabGlass != null ? iBlur3SourceTabGlass : iBlur3SourceColor);
            iBlur3FactoryGlass.setSourceRootView(viewPositionWatcher, contentView);
            iBlur3FactoryGlass.setLiquidGlassEffectAllowed(LiteMode.isEnabled(LiteMode.FLAG_LIQUID_GLASS));
            tabsViewBackground = iBlur3FactoryGlass.create(tabsView, BlurredBackgroundProviderImpl.mainTabs(resourceProvider));
            tabsViewBackground.setRadius(MainTabsUiHelper.getBackgroundRadius());
            tabsViewBackground.setPadding(MainTabsUiHelper.getBackgroundInset());
            tabsView.setBackground(tabsViewBackground);

            BlurredBackgroundDrawableViewFactory iBlur3FactoryFade = new BlurredBackgroundDrawableViewFactory(iBlur3SourceColor);
            iBlur3FactoryFade.setSourceRootView(viewPositionWatcher, contentView);
            BlurredBackgroundWithFadeDrawable fadeDrawable = new BlurredBackgroundWithFadeDrawable(iBlur3FactoryFade.create(fadeView, null));
            fadeDrawable.setFadeHeight(dp(60), true);
            fadeView.setBackground(fadeDrawable);
        } else {
            tabsViewBackground = null;
            tabsView.setBackground(AureliaStyle.capsule(context, AureliaStyle.SURFACE, 28f, AureliaStyle.GLASS_STROKE));
            android.graphics.drawable.GradientDrawable fade = new android.graphics.drawable.GradientDrawable(
                    android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM,
                    new int[]{0x00000000, AureliaStyle.BACKGROUND});
            fadeView.setBackground(fade);
        }"""
if main_tabs_text.count(old_tabs_blur) != 1:
    raise SystemExit("Aurelia patch stopped: MainTabsActivity blur block changed")
main_tabs_text = main_tabs_text.replace(old_tabs_blur, new_tabs_blur, 1)
main_tabs_source.write_text(main_tabs_text, encoding="utf-8")


# Keep the floating capsule at 60dp with deliberate 16dp screen insets and a bounded width.
tabs_helper_source = root / "TMessagesProj/src/main/java/tw/nekomimi/nekogram/helpers/MainTabsHelper.java"
tabs_helper_text = tabs_helper_source.read_text(encoding="utf-8")
old_tabs_height = """    public static int getMainTabsHeight() {
        if (isMainTabsHideTitleStyle()) {
            return FILTER_TABS_HEIGHT;
        }
        return MainTabsUiHelper.isIosNavigationBar() ? MAIN_TABS_HEIGHT_IOS : MAIN_TABS_HEIGHT;
    }"""
new_tabs_height = """    public static int getMainTabsHeight() {
        if (MainTabsUiHelper.isIosNavigationBar()) {
            return MAIN_TABS_HEIGHT_IOS;
        }
        if (isMainTabsHideTitleStyle()) {
            return FILTER_TABS_HEIGHT;
        }
        return MAIN_TABS_HEIGHT;
    }"""
if tabs_helper_text.count(old_tabs_height) != 1:
    raise SystemExit("Aurelia patch stopped: floating navigation height anchor changed")
tabs_helper_text = tabs_helper_text.replace(old_tabs_height, new_tabs_height, 1)
tabs_helper_source.write_text(tabs_helper_text, encoding="utf-8")




# Instrument cold-start plugin stages before attempting risky concurrency changes.
plugins_controller_source = root / "TMessagesProj/src/main/java/app/exteraless/plugins/PluginsController.java"
plugins_controller_text = plugins_controller_source.read_text(encoding="utf-8")
old_rescan_load = """    public void rescanAndLoadEnabled() {
        rescanPlugins();
        if (isSafeMode()) {
            FileLog.d("PluginsController: safe mode, no plugins loaded");
            return;
        }
        List<Plugin> snapshot = getPluginsSnapshot();
        for (Plugin p : snapshot) {
            if (p.enabled && !p.loaded && p.loadError == null) {
                loadPluginInternal(p);
            }
        }
    }"""
new_rescan_load = """    public void rescanAndLoadEnabled() {
        final long aureliaLoadStartedAt = System.currentTimeMillis();
        final long aureliaRescanStartedAt = aureliaLoadStartedAt;
        rescanPlugins();
        FileLog.d("AureliaStartup: plugin rescan completed in "
                + (System.currentTimeMillis() - aureliaRescanStartedAt) + " ms");
        if (isSafeMode()) {
            FileLog.d("PluginsController: safe mode, no plugins loaded");
            return;
        }
        List<Plugin> snapshot = getPluginsSnapshot();
        int aureliaAttempted = 0;
        for (Plugin p : snapshot) {
            if (p.enabled && !p.loaded && p.loadError == null) {
                final long pluginStartedAt = System.currentTimeMillis();
                boolean loaded = loadPluginInternal(p);
                aureliaAttempted++;
                FileLog.d("AureliaStartup: plugin " + p.id + " loaded=" + loaded
                        + " in " + (System.currentTimeMillis() - pluginStartedAt) + " ms");
            }
        }
        FileLog.d("AureliaStartup: plugin loading finished; attempted=" + aureliaAttempted
                + ", total=" + (System.currentTimeMillis() - aureliaLoadStartedAt) + " ms");
    }"""
if plugins_controller_text.count(old_rescan_load) != 1:
    raise SystemExit("Aurelia patch stopped: plugin startup load loop changed")
plugins_controller_text = plugins_controller_text.replace(old_rescan_load, new_rescan_load, 1)
plugins_controller_source.write_text(plugins_controller_text, encoding="utf-8")

# Measure the synchronous native hook bootstrap separately from Python startup.
plugins_controller_text = plugins_controller_source.read_text(encoding="utf-8")
old_hook_init = """        if (!isSafeMode() && hasEnabledPlugin()) {
            app.exteraless.plugins.xposed.XposedHooks.ensureReady();
        }"""
new_hook_init = """        if (!isSafeMode() && hasEnabledPlugin()) {
            final long aureliaHooksStartedAt = System.currentTimeMillis();
            app.exteraless.plugins.xposed.XposedHooks.ensureReady();
            FileLog.d("AureliaStartup: native hooks initialized in "
                    + (System.currentTimeMillis() - aureliaHooksStartedAt) + " ms");
        }"""
if plugins_controller_text.count(old_hook_init) != 1:
    raise SystemExit("Aurelia patch stopped: native hook startup anchor changed")
plugins_controller_text = plugins_controller_text.replace(old_hook_init, new_hook_init, 1)
plugins_controller_source.write_text(plugins_controller_text, encoding="utf-8")

python_engine_source = root / "TMessagesProj/src/main/java/app/exteraless/plugins/PythonPluginsEngine.java"
python_engine_text = python_engine_source.read_text(encoding="utf-8")
old_loader_import = '                loader = Python.getInstance().getModule("extera_utils.plugin_loader");'
new_loader_import = """                long aureliaLoaderStartedAt = System.currentTimeMillis();
                loader = Python.getInstance().getModule("extera_utils.plugin_loader");
                FileLog.d("AureliaStartup: plugin loader module imported in "
                        + (System.currentTimeMillis() - aureliaLoaderStartedAt) + " ms");"""
if python_engine_text.count(old_loader_import) != 1:
    raise SystemExit("Aurelia patch stopped: Python plugin loader import anchor changed")
python_engine_text = python_engine_text.replace(old_loader_import, new_loader_import, 1)
python_engine_source.write_text(python_engine_text, encoding="utf-8")


# Hide the complete floating navigation capsule, not only its 30/40dp offset.
main_tabs_source = root / "TMessagesProj/src/main/java/org/telegram/ui/MainTabsActivity.java"
main_tabs_text = main_tabs_source.read_text(encoding="utf-8")
old_hidden_offset = "        final int hiddenY = normalY + dp(MainTabsHelper.isMainTabsHideTitleStyle() ? 30 : 40);"
new_hidden_offset = """        // Move the entire capsule and its safe-area wrapper below the screen.
        final int hiddenY = normalY + dp(MainTabsUiHelper.getTabsViewHeightDp()) + navigationBarHeight + dp(24);"""
if main_tabs_text.count(old_hidden_offset) != 1:
    raise SystemExit("Aurelia patch stopped: full navigation hide offset anchor changed")
main_tabs_text = main_tabs_text.replace(old_hidden_offset, new_hidden_offset, 1)
main_tabs_source.write_text(main_tabs_text, encoding="utf-8")

# Use directional distance thresholds so a 1px reverse movement cannot reveal the bar.
dialogs_source = root / "TMessagesProj/src/main/java/org/telegram/ui/DialogsActivity.java"
dialogs_text = dialogs_source.read_text(encoding="utf-8")
listener_anchor = """                private boolean wasManualScroll;

                private boolean stoppedAllHeavyOperations;"""
listener_replacement = """                private boolean wasManualScroll;
                private int aureliaTabsScrollDistance;
                private boolean aureliaTabsHidden;

                private boolean stoppedAllHeavyOperations;"""
if dialogs_text.count(listener_anchor) != 1:
    raise SystemExit("Aurelia patch stopped: navigation scroll accumulator anchor changed")
dialogs_text = dialogs_text.replace(listener_anchor, listener_replacement, 1)
old_scroll_toggle = """                                if (changed && scrollUpdated && (goingDown || scrollingManually)) {
                                    hideFloatingButton(goingDown, true);
                                }"""
new_scroll_toggle = """                                if (changed && scrollUpdated && wasManualScroll) {
                                    // RecyclerView dy > 0 means the list moves down. Require a
                                    // deliberate gesture before changing the navigation state.
                                    aureliaTabsScrollDistance += dy;
                                    final int hideThreshold = AndroidUtilities.dp(56);
                                    final int showThreshold = AndroidUtilities.dp(48);
                                    if (!aureliaTabsHidden && aureliaTabsScrollDistance >= hideThreshold) {
                                        aureliaTabsHidden = true;
                                        aureliaTabsScrollDistance = 0;
                                        hideFloatingButton(true, true);
                                    } else if (aureliaTabsHidden && aureliaTabsScrollDistance <= -showThreshold) {
                                        aureliaTabsHidden = false;
                                        aureliaTabsScrollDistance = 0;
                                        hideFloatingButton(false, true);
                                    }
                                }"""
if dialogs_text.count(old_scroll_toggle) != 1:
    raise SystemExit("Aurelia patch stopped: directional navigation threshold anchor changed")
dialogs_text = dialogs_text.replace(old_scroll_toggle, new_scroll_toggle, 1)
dialogs_source.write_text(dialogs_text, encoding="utf-8")


# Add the selectable animated outline treatment to each main dialog list.
dialogs_source = root / "TMessagesProj/src/main/java/org/telegram/ui/DialogsActivity.java"
dialogs_text = dialogs_source.read_text(encoding="utf-8")
outline_import_anchor = "import org.telegram.ui.Components.RecyclerListView;"
if dialogs_text.count(outline_import_anchor) != 1:
    raise SystemExit("Aurelia patch stopped: dialog outline import anchor changed")
dialogs_text = dialogs_text.replace(
    outline_import_anchor,
    outline_import_anchor + "\nimport org.telegram.ui.Components.AureliaChatSurface;",
    1
)
outline_list_anchor = "            viewPage.listView.setClipToPadding(false);"
if dialogs_text.count(outline_list_anchor) != 1:
    raise SystemExit("Aurelia patch stopped: dialog list outline anchor changed")
dialogs_text = dialogs_text.replace(
    outline_list_anchor,
    outline_list_anchor + "\n            AureliaChatSurface.attachDialogOutlines(viewPage.listView);",
    1
)
dialogs_source.write_text(dialogs_text, encoding="utf-8")

print("Applied Aurelia composer, app-name, and control-center patches.")
