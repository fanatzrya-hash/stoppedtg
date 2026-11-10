package app.exteraless.settings;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

import app.exteraless.appearance.AppearanceConfig;
import app.exteraless.appearance.MainTabsUiHelper;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.Components.AureliaStyle;
import org.telegram.ui.MainTabsLayout;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;

import com.radolyn.ayugram.utils.AyuState;

import tw.nekomimi.nekogram.NekoConfig;
import tw.nekomimi.nekogram.config.ConfigItem;
import tw.nekomimi.nekogram.filters.RegexFiltersSettingActivity;
import tw.nekomimi.nekogram.settings.BaseNekoSettingsActivity;
import tw.nekomimi.nekogram.settings.GhostModeActivity;
import tw.nekomimi.nekogram.helpers.PasscodeHelper;
import org.telegram.ui.PrivacySettingsActivity;
import xyz.nextalone.nagram.NaConfig;

/** Aurelia control center with persistent visual controls and native AyuGram settings. */
public final class AureliaSettingsActivity extends BaseNekoSettingsActivity {
    private static final String KEY_GRAPHITE = "force_graphite";
    private static final String KEY_SHIMMER = "shimmer_enabled";
    private static final String KEY_REDUCE_MOTION = "reduce_motion";
    private static final String KEY_SCROLL_HEADER = "scroll_header";
    private static final String KEY_EXPERIMENTAL = "experimental_effects";
    private static final String KEY_BLOOD_EYE = "blood_eye";
    private static final String KEY_QUICK_SAVED = "nav_quick_saved";
    private static final String KEY_QUICK_ARCHIVE = "nav_quick_archive";
    private static final String KEY_QUICK_PLUGINS = "nav_quick_plugins";
    private static final String KEY_QUICK_SHIMMER = "nav_quick_shimmer";

    private int appearanceTitle, graphiteRow, shimmerRow, shimmerStyleRow, outlineModeRow, eyeStyleRow, effectStrengthRow, avatarGalleryRow, floatingNavRow;
    private int quickNavTitle, quickSavedRow, quickArchiveRow, quickPluginsRow, quickShimmerRow, navOrderRow;
    private int chatTitle, scrollHeaderRow;
    private int privacyTitle, hiddenVaultRow, globalLockRow, hideAllAccountsRow, showAllAccountsRow, ghostMasterRow, ghostReadRow, ghostOnlineRow, ghostTypingRow, ghostAdvancedRow;
    private int ayuTitle, deletedRow, editsRow, filtersRow;
    private int animationTitle, reduceMotionRow;
    private int experimentalTitle, experimentalRow, conflictsRow, infoRow;

    private SharedPreferences preferences() {
        return ApplicationLoader.applicationContext.getSharedPreferences("aurelia_ui", Context.MODE_PRIVATE);
    }

    private boolean pref(String key, boolean fallback) {
        return preferences().getBoolean(key, fallback);
    }

    private void setPref(String key, boolean value) {
        preferences().edit().putBoolean(key, value).apply();
    }

    private void refreshVisualSurfaces() {
        AndroidUtilities.runOnUIThread(() -> {
            if (getParentLayout() != null) {
                getParentLayout().rebuildAllFragmentViews(false, false);
            }
        });
    }

    @Override
    protected void updateRows() {
        super.updateRows();
        appearanceTitle = addRow("appearance");
        graphiteRow = addRow(KEY_GRAPHITE);
        shimmerRow = addRow(KEY_SHIMMER);
        shimmerStyleRow = addRow("shimmerProfile");
        outlineModeRow = addRow("outlineMode");
        eyeStyleRow = addRow(KEY_BLOOD_EYE);
        effectStrengthRow = addRow("effectStrength");
        avatarGalleryRow = addRow("avatarGallery");
        floatingNavRow = addRow("floatingNavigation");
        quickNavTitle = addRow("quickNav");
        quickSavedRow = addRow(KEY_QUICK_SAVED);
        quickArchiveRow = addRow(KEY_QUICK_ARCHIVE);
        quickPluginsRow = addRow(KEY_QUICK_PLUGINS);
        quickShimmerRow = addRow(KEY_QUICK_SHIMMER);
        navOrderRow = addRow("navOrder");
        addRow();

        chatTitle = addRow("chat");
        scrollHeaderRow = addRow(KEY_SCROLL_HEADER);
        addRow();

        privacyTitle = addRow("privacy");
        hiddenVaultRow = addRow("hiddenVault");
        globalLockRow = addRow("globalLock");
        hideAllAccountsRow = addRow("hideAllAccounts");
        showAllAccountsRow = addRow("showAllAccounts");
        ghostMasterRow = addRow("ghostMaster");
        ghostReadRow = addRow("ghostRead");
        ghostOnlineRow = addRow("ghostOnline");
        ghostTypingRow = addRow("ghostTyping");
        ghostAdvancedRow = addRow("ghostAdvanced");
        addRow();

        ayuTitle = addRow("ayuFeatures");
        deletedRow = addRow(NaConfig.INSTANCE.getEnableSaveDeletedMessages().getKey());
        editsRow = addRow(NaConfig.INSTANCE.getEnableSaveEditsHistory().getKey());
        filtersRow = addRow(NaConfig.INSTANCE.getRegexFiltersEnabled().getKey());
        addRow();

        animationTitle = addRow("animations");
        reduceMotionRow = addRow(KEY_REDUCE_MOTION);
        addRow();

        experimentalTitle = addRow("experimental");
        experimentalRow = addRow(KEY_EXPERIMENTAL);
        conflictsRow = addRow("configConflicts");
        infoRow = addRow("compatibilityInfo");
    }

    @Override
    public View createView(Context context) {
        View root = super.createView(context);
        GradientDrawable header = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{0xFF161616, 0xFF1C1C1E, 0xFF242424});
        header.setStroke(Math.max(1, AndroidUtilities.dp(1)), 0x24FFFFFF);
        actionBar.setBackground(header);
        actionBar.setCastShadows(false);
        actionBar.setTitleColor(org.telegram.ui.Components.AureliaStyle.ACCENT);
        actionBar.setItemsColor(org.telegram.ui.Components.AureliaStyle.TEXT_PRIMARY, false);
        return root;
    }

    @Override
    protected void setupAdaptiveBackground() {
        // The Aurelia header keeps its restrained iridescent graphite gradient.
    }

    @Override
    protected boolean needActionBarBlur() {
        return false;
    }

    @Override
    protected String getActionBarTitle() {
        return "عيون الهاوية";
    }

    @Override
    protected String getKey() {
        return "aurelia_control_center";
    }

    @Override
    public int getSearchGuid() {
        return 28100;
    }

    @Override
    public int getSearchIcon() {
        return R.drawable.aurelia_ic_settings;
    }

    @Override
    public String getSearchPrefix() {
        return "عيون الهاوية";
    }

    @Override
    protected BaseListAdapter createAdapter(Context context) {
        return new ControlAdapter(context);
    }

    @Override
    protected void onItemClick(View view, int position, float x, float y) {
        if (position == graphiteRow) {
            setPref(KEY_GRAPHITE, !pref(KEY_GRAPHITE, false));
            listAdapter.notifyItemChanged(position);
            refreshVisualSurfaces();
        } else if (position == shimmerRow) {
            setPref(KEY_SHIMMER, !pref(KEY_SHIMMER, true));
            listAdapter.notifyItemChanged(position);
            refreshVisualSurfaces();
        } else if (position == shimmerStyleRow) {
            showShimmerProfilePicker();
        } else if (position == outlineModeRow) {
            showOutlineModePicker();
        } else if (position == effectStrengthRow) {
            showEffectStrengthPicker();
        } else if (position == eyeStyleRow) {
            setPref(KEY_BLOOD_EYE, !pref(KEY_BLOOD_EYE, false));
            listAdapter.notifyItemChanged(position);
            refreshVisualSurfaces();
        } else if (position == avatarGalleryRow) {
            presentFragment(new AureliaAvatarGalleryActivity());
        } else if (position == floatingNavRow) {
            boolean enable = !AppearanceConfig.iosNavigationBarStyle.Bool();
            AppearanceConfig.iosNavigationBarStyle.setConfigBool(enable);
            if (enable) {
                AppearanceConfig.newNavigationBarStyle.setConfigBool(false);
                MainTabsLayout.setBottomNavigationMode(MainTabsLayout.BOTTOM_NAVIGATION_MODE_FLOATING);
            } else {
                MainTabsLayout.setBottomNavigationMode(MainTabsLayout.BOTTOM_NAVIGATION_MODE_SHOW);
            }
            ((TextCheckCell) view).setChecked(enable);
            if (getParentLayout() != null) getParentLayout().rebuildAllFragmentViews(false, false);
        } else if (position == quickSavedRow) {
            toggleQuickNav(view, position, KEY_QUICK_SAVED, true);
        } else if (position == quickArchiveRow) {
            toggleQuickNav(view, position, KEY_QUICK_ARCHIVE, false);
        } else if (position == quickPluginsRow) {
            toggleQuickNav(view, position, KEY_QUICK_PLUGINS, true);
        } else if (position == quickShimmerRow) {
            toggleQuickNav(view, position, KEY_QUICK_SHIMMER, true);
        } else if (position == navOrderRow) {
            showNavigationOrderDialog();
        } else if (position == scrollHeaderRow) {
            setPref(KEY_SCROLL_HEADER, !pref(KEY_SCROLL_HEADER, true));
            listAdapter.notifyItemChanged(position);
        } else if (position == reduceMotionRow) {
            setPref(KEY_REDUCE_MOTION, !pref(KEY_REDUCE_MOTION, false));
            listAdapter.notifyItemChanged(position);
            refreshVisualSurfaces();
        } else if (position == experimentalRow) {
            setPref(KEY_EXPERIMENTAL, !pref(KEY_EXPERIMENTAL, false));
            listAdapter.notifyItemChanged(position);
            refreshVisualSurfaces();
        } else if (position == conflictsRow) {
            showConfigConflicts();
        } else if (position == hiddenVaultRow) {
            presentFragment(new AbyssideHiddenVaultActivity());
        } else if (position == globalLockRow) {
            presentFragment(new PrivacySettingsActivity());
        } else if (position == hideAllAccountsRow) {
            hideAllAccounts();
        } else if (position == showAllAccountsRow) {
            showAllAccounts();
        } else if (position == ghostMasterRow) {
            NekoConfig.toggleGhostMode();
            NotificationCenter.getInstance(UserConfig.selectedAccount).postNotificationName(NotificationCenter.mainUserInfoChanged);
            listAdapter.notifyDataSetChanged();
        } else if (position == ghostReadRow) {
            if (!view.isEnabled()) return;
            boolean hide = NekoConfig.sendReadMessagePackets.Bool();
            NekoConfig.sendReadMessagePackets.setConfigBool(!hide);
            ((TextCheckCell) view).setChecked(hide);
            AyuState.setAllowReadPacket(false, -1);
            NotificationCenter.getInstance(UserConfig.selectedAccount).postNotificationName(NotificationCenter.mainUserInfoChanged);
            listAdapter.notifyDataSetChanged();
        } else if (position == ghostOnlineRow) {
            if (!view.isEnabled()) return;
            boolean hide = NekoConfig.sendOnlinePackets.Bool();
            NekoConfig.sendOnlinePackets.setConfigBool(!hide);
            ((TextCheckCell) view).setChecked(hide);
            NotificationCenter.getInstance(UserConfig.selectedAccount).postNotificationName(NotificationCenter.mainUserInfoChanged);
            listAdapter.notifyDataSetChanged();
        } else if (position == ghostTypingRow) {
            if (!view.isEnabled()) return;
            boolean hide = NekoConfig.sendUploadProgress.Bool();
            NekoConfig.sendUploadProgress.setConfigBool(!hide);
            ((TextCheckCell) view).setChecked(hide);
            listAdapter.notifyDataSetChanged();
        } else if (position == ghostAdvancedRow) {
            presentFragment(new GhostModeActivity());
        } else if (position == deletedRow) {
            toggle(view, NaConfig.INSTANCE.getEnableSaveDeletedMessages());
        } else if (position == editsRow) {
            toggle(view, NaConfig.INSTANCE.getEnableSaveEditsHistory());
        } else if (position == filtersRow) {
            boolean onSwitch = x >= view.getMeasuredWidth() - org.telegram.messenger.AndroidUtilities.dp(76);
            if (onSwitch) {
                toggle(view, NaConfig.INSTANCE.getRegexFiltersEnabled());
            } else {
                presentFragment(new RegexFiltersSettingActivity());
            }
        }
    }

    private String outlineModeName() {
        int mode = preferences().getInt("outline_mode", 0);
        return mode == 1 ? "الحواف فقط" : mode == 2 ? "الخط المركزي" : "الإطار الكامل";
    }

    private void showOutlineModePicker() {
        final String[] names = {"الإطار الكامل", "الحواف فقط", "الخط المركزي"};
        int selected = Math.max(0, Math.min(2, preferences().getInt("outline_mode", 0)));
        CharSequence[] choices = names.clone();
        choices[selected] = "✓  " + choices[selected];
        new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                .setTitle("إطار المحادثات").setItems(choices, (dialog, which) -> {
                    preferences().edit().putInt("outline_mode", which).apply();
                    listAdapter.notifyItemChanged(outlineModeRow);
                    refreshVisualSurfaces();
                }).setNegativeButton("إلغاء", null).show();
    }

    private void showEffectStrengthPicker() {
        final String[] names = {"وميض هادئ", "تدرّج واضح", "وميض قوي"};
        int selected = Math.max(0, Math.min(2, preferences().getInt("effect_strength", 1)));
        CharSequence[] choices = names.clone();
        choices[selected] = "✓  " + choices[selected];
        new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                .setTitle("شدة التوهج").setItems(choices, (dialog, which) -> {
                    preferences().edit().putInt("effect_strength", which).apply();
                    listAdapter.notifyItemChanged(effectStrengthRow);
                    refreshVisualSurfaces();
                }).setNegativeButton("إلغاء", null).show();
    }

    private String shimmerProfileName() {
        int profile = preferences().getInt("shimmer_profile", 0);
        if (profile == 1) return "فضي";
        if (profile == 2) return "شامبانيا";
        return "لؤلؤي";
    }

    private void showShimmerProfilePicker() {
        final String[] names = {"لؤلؤي", "فضي", "شامبانيا"};
        int selected = Math.max(0, Math.min(2, preferences().getInt("shimmer_profile", 0)));
        CharSequence[] choices = names.clone();
        choices[selected] = "✓  " + choices[selected];
        new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                .setTitle("نمط التدرّج")
                .setItems(choices, (dialog, which) -> {
                    preferences().edit().putInt("shimmer_profile", which).apply();
                    listAdapter.notifyItemChanged(shimmerStyleRow);
                })
                .setNegativeButton("إلغاء", null)
                .show();
    }

    private void showConfigConflicts() {
        java.util.List<String> conflicts = AureliaConfigConflicts.scan();
        StringBuilder message = new StringBuilder();
        if (conflicts.isEmpty()) {
            message.append("لم يتم العثور على مفاتيح متعارضة بين إعدادات AyuGram وNekoGram.");
        } else {
            message.append("تم العثور على تعارضات. لم يتم تغيير أي قيمة:\n\n");
            for (String conflict : conflicts) message.append("• ").append(conflict).append("\n");
        }
        new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                .setTitle("فحص تعارض الإعدادات")
                .setMessage(message.toString())
                .setPositiveButton("إغلاق", null)
                .show();
    }

    private void hideAllAccounts() {
        int activeAccounts = 0;
        boolean missingPasscode = false;
        for (int account = 0; account < UserConfig.MAX_ACCOUNT_COUNT; account++) {
            if (!UserConfig.getInstance(account).isClientActivated()) continue;
            activeAccounts++;
            if (!PasscodeHelper.hasPasscodeForAccount(account)) missingPasscode = true;
        }
        if (activeAccounts == 0) return;
        if (missingPasscode) {
            new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                    .setTitle("يلزم قفل كل حساب")
                    .setMessage("عيّن رمز حماية فردياً لكل حساب في الخزنة قبل إخفاء جميع الحسابات.")
                    .setNegativeButton("إلغاء", null)
                    .setPositiveButton("فتح الخزنة", (dialog, which) -> presentFragment(new AbyssideHiddenVaultActivity()))
                    .show();
            return;
        }
        for (int account = 0; account < UserConfig.MAX_ACCOUNT_COUNT; account++) {
            if (UserConfig.getInstance(account).isClientActivated()) PasscodeHelper.setHideAccount(account, true);
        }
        NotificationCenter.getInstance(UserConfig.selectedAccount).postNotificationName(NotificationCenter.mainUserInfoChanged);
        PasscodeHelper.switchToVisibleAccount(getParentActivity());
        listAdapter.notifyDataSetChanged();
    }

    private void showAllAccounts() {
        for (int account = 0; account < UserConfig.MAX_ACCOUNT_COUNT; account++) {
            PasscodeHelper.setHideAccount(account, false);
        }
        NotificationCenter.getInstance(UserConfig.selectedAccount).postNotificationName(NotificationCenter.mainUserInfoChanged);
        listAdapter.notifyDataSetChanged();
    }

    private void showNavigationOrderDialog() {
        final Context context = getParentActivity();
        if (context == null) return;
        final int[] order = MainTabsUiHelper.getAureliaTabOrder();
        final String[] names = {
                "المحادثات", "القنوات", "جهات الاتصال",
                "الإعدادات", "المكالمات", "الملف الشخصي"
        };
        final LinearLayout content = new LinearLayout(context);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(10),
                AndroidUtilities.dp(16), AndroidUtilities.dp(10));

        final Runnable[] render = new Runnable[1];
        render[0] = () -> {
            content.removeAllViews();
            for (int i = 0; i < order.length; i++) {
                final int position = i;
                LinearLayout row = new LinearLayout(context);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setPadding(AndroidUtilities.dp(12), 0, AndroidUtilities.dp(8), 0);
                row.setBackground(AureliaStyle.capsule(context, AureliaStyle.SURFACE,
                        14f, AureliaStyle.GLASS_STROKE));
                TextView label = new TextView(context);
                label.setText((i + 1) + "  " + names[order[i]]);
                label.setTextColor(AureliaStyle.TEXT_PRIMARY);
                label.setTextSize(15);
                label.setGravity(Gravity.CENTER_VERTICAL);
                row.addView(label, new LinearLayout.LayoutParams(0,
                        AndroidUtilities.dp(48), 1f));

                TextView up = new TextView(context);
                up.setText("↑");
                up.setTextSize(20);
                up.setTextColor(AureliaStyle.ACCENT);
                up.setGravity(Gravity.CENTER);
                up.setContentDescription("نقل إلى الأعلى");
                up.setEnabled(position > 0);
                up.setAlpha(position > 0 ? 1f : 0.35f);
                up.setOnClickListener(v -> {
                    if (position <= 0) return;
                    int swap = order[position - 1];
                    order[position - 1] = order[position];
                    order[position] = swap;
                    render[0].run();
                });
                row.addView(up, new LinearLayout.LayoutParams(AndroidUtilities.dp(42),
                        AndroidUtilities.dp(48)));

                TextView down = new TextView(context);
                down.setText("↓");
                down.setTextSize(20);
                down.setTextColor(AureliaStyle.ACCENT);
                down.setGravity(Gravity.CENTER);
                down.setContentDescription("نقل إلى الأسفل");
                down.setEnabled(position < order.length - 1);
                down.setAlpha(position < order.length - 1 ? 1f : 0.35f);
                down.setOnClickListener(v -> {
                    if (position >= order.length - 1) return;
                    int swap = order[position + 1];
                    order[position + 1] = order[position];
                    order[position] = swap;
                    render[0].run();
                });
                row.addView(down, new LinearLayout.LayoutParams(AndroidUtilities.dp(42),
                        AndroidUtilities.dp(48)));

                LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, AndroidUtilities.dp(52));
                rowParams.bottomMargin = AndroidUtilities.dp(6);
                content.addView(row, rowParams);
            }
        };
        render[0].run();

        new org.telegram.ui.ActionBar.AlertDialog.Builder(context)
                .setTitle("ترتيب أزرار التنقل")
                .setMessage("استخدم السهمين لتغيير ترتيب الأزرار الستة.")
                .setView(content)
                .setPositiveButton("حفظ", (dialog, which) -> {
                    MainTabsUiHelper.setAureliaTabOrder(order);
                    if (getParentLayout() != null) {
                        getParentLayout().rebuildAllFragmentViews(false, false);
                    }
                })
                .setNeutralButton("استعادة الترتيب الأصلي", (dialog, which) -> {
                    MainTabsUiHelper.resetAureliaTabOrder();
                    if (getParentLayout() != null) {
                        getParentLayout().rebuildAllFragmentViews(false, false);
                    }
                })
                .setNegativeButton("إلغاء", null)
                .show();
    }

    private void toggleQuickNav(View view, int position, String key, boolean defaultValue) {
        boolean enabled = !pref(key, defaultValue);
        setPref(key, enabled);
        if (view instanceof TextCheckCell) ((TextCheckCell) view).setChecked(enabled);
        listAdapter.notifyItemChanged(position);
        MainTabsUiHelper.refreshQuickActions();
    }

    private void toggle(View view, ConfigItem item) {
        boolean enabled = item.toggleConfigBool();
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(enabled);
        }
    }

    private boolean isCardRow(int position) {
        return position == shimmerStyleRow || position == avatarGalleryRow || position == ghostAdvancedRow
                || position == hiddenVaultRow || position == globalLockRow || position == hideAllAccountsRow || position == showAllAccountsRow || position == quickSavedRow || position == quickArchiveRow || position == quickPluginsRow || position == quickShimmerRow || position == navOrderRow || position == conflictsRow || position == graphiteRow || position == shimmerRow || position == eyeStyleRow
                || position == floatingNavRow || position == scrollHeaderRow || position == ghostMasterRow
                || position == ghostReadRow || position == ghostOnlineRow || position == ghostTypingRow
                || position == deletedRow || position == editsRow || position == filtersRow
                || position == reduceMotionRow || position == experimentalRow || position == eyeStyleRow;
    }

    private void styleCardRow(View view) {
        GradientDrawable card = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                new int[]{0xFF1B1B1D, 0xFF151517});
        card.setCornerRadius(AndroidUtilities.dp(17));
        card.setStroke(Math.max(1, AndroidUtilities.dp(1)), 0x22FFFFFF);
        GradientDrawable mask = new GradientDrawable();
        mask.setColor(0xFFFFFFFF);
        mask.setCornerRadius(AndroidUtilities.dp(17));
        view.setBackground(new RippleDrawable(ColorStateList.valueOf(0x28FFFFFF), card, mask));
        ViewGroup.LayoutParams raw = view.getLayoutParams();
        if (raw instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) raw;
            int horizontal = AndroidUtilities.dp(12);
            int vertical = AndroidUtilities.dp(3);
            if (params.leftMargin != horizontal || params.rightMargin != horizontal
                    || params.topMargin != vertical || params.bottomMargin != vertical) {
                params.setMargins(horizontal, vertical, horizontal, vertical);
                view.setLayoutParams(params);
            }
        }
    }

    private void resetCardRow(View view) {
        view.setBackground(null);
        ViewGroup.LayoutParams raw = view.getLayoutParams();
        if (raw instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) raw;
            if (params.leftMargin != 0 || params.topMargin != 0 || params.rightMargin != 0 || params.bottomMargin != 0) {
                params.setMargins(0, 0, 0, 0);
                view.setLayoutParams(params);
            }
        }
    }

    private final class ControlAdapter extends BaseListAdapter {
        ControlAdapter(Context context) {
            super(context);
        }

        @Override
        public int getItemViewType(int position) {
            if (position == appearanceTitle || position == chatTitle || position == privacyTitle
                    || position == ghostAdvancedRow || position == hiddenVaultRow || position == globalLockRow || position == hideAllAccountsRow || position == showAllAccountsRow || position == quickNavTitle || position == ayuTitle || position == animationTitle || position == experimentalTitle || position == shimmerStyleRow || position == outlineModeRow || position == effectStrengthRow || position == avatarGalleryRow || position == navOrderRow) {
                return TYPE_TEXT;
            }
            if (position == infoRow) return TYPE_INFO_PRIVACY;
            if (position == conflictsRow) return TYPE_TEXT;
            if (position == graphiteRow || position == shimmerRow || position == floatingNavRow || position == scrollHeaderRow
                    || position == ghostMasterRow || position == ghostReadRow || position == ghostOnlineRow || position == ghostTypingRow
                    || position == deletedRow || position == editsRow || position == filtersRow
                    || position == quickSavedRow || position == quickArchiveRow || position == quickPluginsRow || position == quickShimmerRow
                    || position == reduceMotionRow || position == experimentalRow || position == eyeStyleRow) return TYPE_CHECK;
            return TYPE_SHADOW;
        }

        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return super.onCreateViewHolder(parent, viewType);
        }

        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position, boolean partial) {
            int type = getItemViewType(position);
            if (type == TYPE_TEXT) {
                TextCell cell = (TextCell) holder.itemView;
                if (position == shimmerStyleRow) {
                    cell.setTextAndValueAndIcon("ملف التدرّج", shimmerProfileName(), R.drawable.msg_theme, false);
                } else if (position == outlineModeRow) {
                    cell.setTextAndValueAndIcon("إطار المحادثات", outlineModeName(), R.drawable.msg_theme, false);
                } else if (position == effectStrengthRow) {
                    int strength = preferences().getInt("effect_strength", 1);
                    cell.setTextAndValueAndIcon("شدة التوهج", strength == 0 ? "هادئ" : strength == 2 ? "قوي" : "واضح", R.drawable.msg_theme, false);
                } else if (position == avatarGalleryRow) {
                    cell.setTextAndValueAndIcon("معرض الصور الرمزية", "٤١ تصميماً أحادي اللون", R.drawable.aurelia_eye_foreground, false);
                } else if (position == appearanceTitle) {
                    cell.setTextAndValueAndIcon("عيون الهاوية", "جمال الظلال وفنّ العيون", R.drawable.aurelia_eye_foreground, true);
                } else if (position == chatTitle) {
                    cell.setTextAndValueAndIcon("المحادثات", "رأس المحادثة وعناصرها", R.drawable.msg_discussion, true);
                } else if (position == privacyTitle) {
                    cell.setTextAndValueAndIcon("الخصوصية", "وضع الشبح وحالات الاتصال", R.drawable.msg_fave, true);
                } else if (position == hiddenVaultRow) {
                    cell.setTextAndValueAndIcon("خزنة الحسابات المخفية", "إدارة الحسابات وأقفالها", R.drawable.aurelia_ic_ghost, false);
                } else if (position == globalLockRow) {
                    cell.setTextAndValueAndIcon("قفل التطبيق العام", "إدارة رمز حماية التطبيق", R.drawable.aurelia_ic_settings, false);
                } else if (position == hideAllAccountsRow) {
                    cell.setTextAndValueAndIcon("إخفاء جميع الحسابات", "يتطلب رمزاً فردياً لكل حساب", R.drawable.aurelia_ic_ghost, false);
                } else if (position == showAllAccountsRow) {
                    cell.setTextAndValueAndIcon("إظهار جميع الحسابات", "إلغاء إخفاء كل الحسابات", R.drawable.msg_saved, false);
                } else if (position == quickNavTitle) {
                    cell.setTextAndValueAndIcon("أزرار سريعة فوق اللوحة", "المحفوظات والأرشيف والإضافات", R.drawable.msg_search, true);
                } else if (position == navOrderRow) {
                    cell.setTextAndValueAndIcon("ترتيب أزرار التنقل", "تحريك الأزرار الستة للأعلى أو للأسفل", R.drawable.aurelia_ic_settings, false);
                } else if (position == ghostAdvancedRow) {
                    cell.setTextAndValueAndIcon("إعدادات إضافية", "سجل الحالات وخيارات أخرى", R.drawable.aurelia_ic_ghost, false);
                } else if (position == ayuTitle) {
                    cell.setTextAndValueAndIcon("ميزات AyuGram", "حفظ الرسائل وتصفيتها", R.drawable.aurelia_ic_ghost, true);
                } else if (position == animationTitle) {
                    cell.setTextAndValueAndIcon("الحركات", "الحركة والتأثيرات المرئية", R.drawable.msg_fave, true);
                } else if (position == experimentalTitle) {
                    cell.setTextAndValueAndIcon("ميزات تجريبية", "خيارات إضافية للتأثيرات", R.drawable.msg_theme, true);
                } else if (position == conflictsRow) {
                    cell.setTextAndValueAndIcon("فحص تعارض الإعدادات", "دون تغيير الإعدادات تلقائياً", R.drawable.aurelia_ic_checks, false);
                }
            } else if (type == TYPE_CHECK) {
                TextCheckCell cell = (TextCheckCell) holder.itemView;
                if (position == graphiteRow) {
                    cell.setTextAndCheck("استخدام لون الغرافيت الداكن", pref(KEY_GRAPHITE, false), true);
                } else if (position == shimmerRow) {
                    cell.setTextAndCheck("إطارات متلألئة", pref(KEY_SHIMMER, true), true);
                } else if (position == eyeStyleRow) {
                    cell.setTextAndCheck("لمسة حمراء للعين", pref(KEY_BLOOD_EYE, false), true);
                } else if (position == floatingNavRow) {
                    cell.setTextAndCheck("شريط تنقّل سفلي عائم", AppearanceConfig.iosNavigationBarStyle.Bool(), false);
                } else if (position == scrollHeaderRow) {
                    cell.setTextAndCheck("إخفاء الرأس عند التمرير لأسفل", pref(KEY_SCROLL_HEADER, true), false);
                } else if (position == ghostMasterRow) {
                    cell.setTextAndCheck("وضع الشبح", NekoConfig.isGhostModeActive(), true);
                } else if (position == ghostReadRow) {
                    cell.setTextAndCheck("عدم إرسال إشعار القراءة", !NekoConfig.sendReadMessagePackets.Bool(), true);
                    cell.setEnabled(!NekoConfig.sendReadMessagePacketsLocked.Bool());
                } else if (position == ghostOnlineRow) {
                    cell.setTextAndCheck("إخفاء حالة الاتصال", !NekoConfig.sendOnlinePackets.Bool(), true);
                    cell.setEnabled(!NekoConfig.sendOnlinePacketsLocked.Bool());
                } else if (position == ghostTypingRow) {
                    cell.setTextAndCheck("عدم إرسال حالة الكتابة والتحميل", !NekoConfig.sendUploadProgress.Bool(), true);
                    cell.setEnabled(!NekoConfig.sendUploadProgressLocked.Bool());
                } else if (position == deletedRow) {
                    cell.setTextAndCheck("حفظ الرسائل المحذوفة", NaConfig.INSTANCE.getEnableSaveDeletedMessages().Bool(), true);
                } else if (position == editsRow) {
                    cell.setTextAndCheck("سجل تعديلات الرسائل", NaConfig.INSTANCE.getEnableSaveEditsHistory().Bool(), true);
                } else if (position == filtersRow) {
                    cell.setTextAndCheck("مرشحات الرسائل", NaConfig.INSTANCE.getRegexFiltersEnabled().Bool(), false);
                } else if (position == quickSavedRow) {
                    cell.setTextAndCheck("إظهار زر الرسائل المحفوظة", pref(KEY_QUICK_SAVED, true), true);
                } else if (position == quickArchiveRow) {
                    cell.setTextAndCheck("إظهار زر الأرشيف", pref(KEY_QUICK_ARCHIVE, false), true);
                } else if (position == quickPluginsRow) {
                    cell.setTextAndCheck("إظهار زر الإضافات", pref(KEY_QUICK_PLUGINS, true), true);
                } else if (position == quickShimmerRow) {
                    cell.setTextAndCheck("إطار متلألئ للأزرار", pref(KEY_QUICK_SHIMMER, true), false);
                } else if (position == reduceMotionRow) {
                    cell.setTextAndCheck("تقليل الحركة", pref(KEY_REDUCE_MOTION, false), false);
                } else if (position == experimentalRow) {
                    cell.setTextAndCheck("تدرّجات محسّنة (تجريبي)", pref(KEY_EXPERIMENTAL, false), false);
                }
            } else if (position == infoRow) {
                TextInfoPrivacyCell cell = (TextInfoPrivacyCell) holder.itemView;
                cell.setText("يتم تعطيل التمويه تلقائياً على الأجهزة ذات الذاكرة المحدودة وعند تفعيل توفير الطاقة. تستخدم إعدادات AyuGram خيارات العميل الأصلية.");
            }
            AureliaStyle.applyTypefaceTree(holder.itemView);
            if (isCardRow(position)) styleCardRow(holder.itemView);
            else if (type == TYPE_TEXT) resetCardRow(holder.itemView);
        }
    }
}
