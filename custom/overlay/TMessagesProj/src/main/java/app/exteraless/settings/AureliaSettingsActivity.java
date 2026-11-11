package app.exteraless.settings;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;

import app.exteraless.appearance.AppearanceConfig;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SharedConfig;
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
import tw.nekomimi.nekogram.settings.NekoPasscodeSettingsActivity;
import xyz.nextalone.nagram.NaConfig;

/** Aurelia control center with persistent visual controls and native AyuGram settings. */
public final class AureliaSettingsActivity extends BaseNekoSettingsActivity {
    private static final String KEY_GRAPHITE = "force_graphite";
    private static final String KEY_SHIMMER = "shimmer_enabled";
    private static final String KEY_REDUCE_MOTION = "reduce_motion";
    private static final String KEY_SCROLL_HEADER = "scroll_header";
    private static final String KEY_EXPERIMENTAL = "experimental_effects";
    private static final String KEY_BLOOD_EYE = "blood_eye";

    private int appearanceTitle, graphiteRow, shimmerRow, shimmerStyleRow, outlineModeRow, eyeStyleRow, effectStrengthRow, avatarGalleryRow, floatingNavRow;
    private int chatTitle, scrollHeaderRow;
    private int privacyTitle, ghostMasterRow, ghostReadRow, ghostOnlineRow, ghostTypingRow, ghostAdvancedRow, accountSecurityRow;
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
        addRow();

        chatTitle = addRow("chat");
        scrollHeaderRow = addRow(KEY_SCROLL_HEADER);
        addRow();

        privacyTitle = addRow("privacy");
        ghostMasterRow = addRow("ghostMaster");
        ghostReadRow = addRow("ghostRead");
        ghostOnlineRow = addRow("ghostOnline");
        ghostTypingRow = addRow("ghostTyping");
        ghostAdvancedRow = addRow("ghostAdvanced");
        accountSecurityRow = addRow("accountSecurity");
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
        return "abysside";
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
        return "Aurelia";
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
        } else if (position == accountSecurityRow) {
            // Reuse the native NekoGram passcode manager: per-account lock/hide,
            // panic code and account passcode lifecycle already live there.
            presentFragment(new NekoPasscodeSettingsActivity());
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
        return mode == 1 ? "Только края" : mode == 2 ? "Центральная линия" : "Полный контур";
    }

    private void showOutlineModePicker() {
        final String[] names = {"Полный контур", "Только края", "Центральная линия"};
        int selected = Math.max(0, Math.min(2, preferences().getInt("outline_mode", 0)));
        CharSequence[] choices = names.clone();
        choices[selected] = "✓  " + choices[selected];
        new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                .setTitle("Обводка диалогов").setItems(choices, (dialog, which) -> {
                    preferences().edit().putInt("outline_mode", which).apply();
                    listAdapter.notifyItemChanged(outlineModeRow);
                    refreshVisualSurfaces();
                }).setNegativeButton("Отмена", null).show();
    }

    private void showEffectStrengthPicker() {
        final String[] names = {"Тихое мерцание", "Выраженный перелив", "Сильное мерцание"};
        int selected = Math.max(0, Math.min(2, preferences().getInt("effect_strength", 1)));
        CharSequence[] choices = names.clone();
        choices[selected] = "✓  " + choices[selected];
        new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                .setTitle("Интенсивность свечения").setItems(choices, (dialog, which) -> {
                    preferences().edit().putInt("effect_strength", which).apply();
                    listAdapter.notifyItemChanged(effectStrengthRow);
                    refreshVisualSurfaces();
                }).setNegativeButton("Отмена", null).show();
    }

    private String shimmerProfileName() {
        int profile = preferences().getInt("shimmer_profile", 0);
        if (profile == 1) return "Серебро";
        if (profile == 2) return "Шампань";
        return "Жемчужный";
    }

    private void showShimmerProfilePicker() {
        final String[] names = {"Жемчужный", "Серебро", "Шампань"};
        int selected = Math.max(0, Math.min(2, preferences().getInt("shimmer_profile", 0)));
        CharSequence[] choices = names.clone();
        choices[selected] = "✓  " + choices[selected];
        new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                .setTitle("Стиль перелива")
                .setItems(choices, (dialog, which) -> {
                    preferences().edit().putInt("shimmer_profile", which).apply();
                    listAdapter.notifyItemChanged(shimmerStyleRow);
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    private void showConfigConflicts() {
        java.util.List<String> conflicts = AureliaConfigConflicts.scan();
        StringBuilder message = new StringBuilder();
        if (conflicts.isEmpty()) {
            message.append("Совпадающих ключей между конфигурациями AyuGram/NekoGram не обнаружено.");
        } else {
            message.append("Найдены пересечения. Значения не изменялись:\n\n");
            for (String conflict : conflicts) message.append("• ").append(conflict).append("\n");
        }
        new org.telegram.ui.ActionBar.AlertDialog.Builder(getParentActivity())
                .setTitle("Проверка конфликтов настроек")
                .setMessage(message.toString())
                .setPositiveButton("Закрыть", null)
                .show();
    }

    private void toggle(View view, ConfigItem item) {
        boolean enabled = item.toggleConfigBool();
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(enabled);
        }
    }

    private boolean isCardRow(int position) {
        return position == shimmerStyleRow || position == avatarGalleryRow || position == ghostAdvancedRow
                || position == accountSecurityRow || position == conflictsRow || position == graphiteRow || position == shimmerRow || position == eyeStyleRow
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
                    || position == ghostAdvancedRow || position == accountSecurityRow || position == ayuTitle || position == animationTitle || position == experimentalTitle || position == shimmerStyleRow || position == outlineModeRow || position == effectStrengthRow || position == avatarGalleryRow) {
                return TYPE_TEXT;
            }
            if (position == infoRow) return TYPE_INFO_PRIVACY;
            if (position == conflictsRow) return TYPE_TEXT;
            if (position == graphiteRow || position == shimmerRow || position == floatingNavRow || position == scrollHeaderRow
                    || position == ghostMasterRow || position == ghostReadRow || position == ghostOnlineRow || position == ghostTypingRow
                    || position == deletedRow || position == editsRow || position == filtersRow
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
                    cell.setTextAndValueAndIcon("Профиль перелива", shimmerProfileName(), R.drawable.msg_theme, false);
                } else if (position == outlineModeRow) {
                    cell.setTextAndValueAndIcon("Обводка диалогов", outlineModeName(), R.drawable.msg_theme, false);
                } else if (position == effectStrengthRow) {
                    int strength = preferences().getInt("effect_strength", 1);
                    cell.setTextAndValueAndIcon("Интенсивность свечения", strength == 0 ? "Тихое" : strength == 2 ? "Сильное" : "Выраженное", R.drawable.msg_theme, false);
                } else if (position == avatarGalleryRow) {
                    cell.setTextAndValueAndIcon("Галерея аватаров", "41 монохромный образ", R.drawable.aurelia_eye_foreground, false);
                } else if (position == appearanceTitle) {
                    cell.setTextAndValueAndIcon("abysside", "Чёрное одиночество и искусство", R.drawable.aurelia_eye_foreground, true);
                } else if (position == chatTitle) {
                    cell.setTextAndValueAndIcon("Чат", "Шапка и элементы переписки", R.drawable.msg_discussion, true);
                } else if (position == privacyTitle) {
                    cell.setTextAndValueAndIcon("Приватность", "Режим призрака и сетевые статусы", R.drawable.msg_fave, true);
                } else if (position == ghostAdvancedRow) {
                    cell.setTextAndValueAndIcon("Дополнительные настройки", "История статусов и другие параметры", R.drawable.aurelia_ic_ghost, false);
                } else if (position == accountSecurityRow) {
                    cell.setTextAndValueAndIcon("Защита аккаунтов", SharedConfig.passcodeHash != null && !SharedConfig.passcodeHash.isEmpty() ? "Пароль, скрытие и аварийный код" : "Сначала включите пароль приложения", R.drawable.aurelia_ic_checks, false);
                } else if (position == ayuTitle) {
                    cell.setTextAndValueAndIcon("Функции AyuGram", "Сохранение и фильтрация сообщений", R.drawable.aurelia_ic_ghost, true);
                } else if (position == animationTitle) {
                    cell.setTextAndValueAndIcon("Анимации", "Движение и визуальные эффекты", R.drawable.msg_fave, true);
                } else if (position == experimentalTitle) {
                    cell.setTextAndValueAndIcon("Экспериментальное", "Дополнительная интенсивность эффектов", R.drawable.msg_theme, true);
                } else if (position == conflictsRow) {
                    cell.setTextAndValueAndIcon("Проверить конфликты настроек", "Без автоматического изменения параметров", R.drawable.aurelia_ic_checks, false);
                }
            } else if (type == TYPE_CHECK) {
                TextCheckCell cell = (TextCheckCell) holder.itemView;
                if (position == graphiteRow) {
                    cell.setTextAndCheck("Принудительно использовать плотный графит", pref(KEY_GRAPHITE, false), true);
                } else if (position == shimmerRow) {
                    cell.setTextAndCheck("Переливающиеся контуры", pref(KEY_SHIMMER, true), true);
                } else if (position == eyeStyleRow) {
                    cell.setTextAndCheck("Кровавый акцент глаза", pref(KEY_BLOOD_EYE, false), true);
                } else if (position == floatingNavRow) {
                    cell.setTextAndCheck("Плавающая нижняя навигация", AppearanceConfig.iosNavigationBarStyle.Bool(), false);
                } else if (position == scrollHeaderRow) {
                    cell.setTextAndCheck("Скрывать шапку при прокрутке вниз", pref(KEY_SCROLL_HEADER, true), false);
                } else if (position == ghostMasterRow) {
                    cell.setTextAndCheck("Режим призрака", NekoConfig.isGhostModeActive(), true);
                } else if (position == ghostReadRow) {
                    cell.setTextAndCheck("Не отправлять отметку о прочтении", !NekoConfig.sendReadMessagePackets.Bool(), true);
                    cell.setEnabled(!NekoConfig.sendReadMessagePacketsLocked.Bool());
                } else if (position == ghostOnlineRow) {
                    cell.setTextAndCheck("Скрывать статус «в сети»", !NekoConfig.sendOnlinePackets.Bool(), true);
                    cell.setEnabled(!NekoConfig.sendOnlinePacketsLocked.Bool());
                } else if (position == ghostTypingRow) {
                    cell.setTextAndCheck("Не отправлять статус набора текста и загрузки", !NekoConfig.sendUploadProgress.Bool(), true);
                    cell.setEnabled(!NekoConfig.sendUploadProgressLocked.Bool());
                } else if (position == deletedRow) {
                    cell.setTextAndCheck("Сохранять удалённые сообщения", NaConfig.INSTANCE.getEnableSaveDeletedMessages().Bool(), true);
                } else if (position == editsRow) {
                    cell.setTextAndCheck("История правок сообщений", NaConfig.INSTANCE.getEnableSaveEditsHistory().Bool(), true);
                } else if (position == filtersRow) {
                    cell.setTextAndCheck("Фильтры сообщений", NaConfig.INSTANCE.getRegexFiltersEnabled().Bool(), false);
                } else if (position == reduceMotionRow) {
                    cell.setTextAndCheck("Уменьшить анимации", pref(KEY_REDUCE_MOTION, false), false);
                } else if (position == experimentalRow) {
                    cell.setTextAndCheck("Усиленные переливы (эксперимент)", pref(KEY_EXPERIMENTAL, false), false);
                }
            } else if (position == infoRow) {
                TextInfoPrivacyCell cell = (TextInfoPrivacyCell) holder.itemView;
                cell.setText("Блюр отключается автоматически на устройствах с малым объёмом памяти и при системном энергосбережении. Настройки AyuGram используют исходные параметры клиента.");
            }
            AureliaStyle.applyTypefaceTree(holder.itemView);
            if (isCardRow(position)) styleCardRow(holder.itemView);
            else if (type == TYPE_TEXT) resetCardRow(holder.itemView);
        }
    }
}
