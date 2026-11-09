package app.exteraless.settings;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;

import tw.nekomimi.nekogram.NekoConfig;
import tw.nekomimi.nekogram.config.ConfigItem;
import tw.nekomimi.nekogram.filters.RegexFiltersSettingActivity;
import tw.nekomimi.nekogram.settings.BaseNekoSettingsActivity;
import tw.nekomimi.nekogram.settings.GhostModeActivity;
import tw.nekomimi.nekogram.ui.cells.HeaderCell;
import xyz.nextalone.nagram.NaConfig;

/**
 * Aurelia's own control center. Visual preferences are stored separately from
 * Telegram/AyuGram settings; AyuGram switches reuse their original ConfigItems.
 */
public final class AureliaSettingsActivity extends BaseNekoSettingsActivity {
    private static final int PREFS = 0;
    private static final int TYPE_AURELIA_INFO = 110;

    private static final String KEY_GRAPHITE = "force_graphite";
    private static final String KEY_SHIMMER = "shimmer_enabled";
    private static final String KEY_REDUCE_MOTION = "reduce_motion";
    private static final String KEY_SCROLL_HEADER = "scroll_header";

    private int appearanceTitle, graphiteRow, shimmerRow, chatTitle, scrollHeaderRow;
    private int privacyTitle, ghostModeRow, ayuTitle, deletedRow, editsRow, filtersRow;
    private int animationTitle, reduceMotionRow, infoRow;

    private SharedPreferences preferences() {
        return ApplicationLoader.applicationContext.getSharedPreferences("aurelia_ui", Context.MODE_PRIVATE);
    }

    private boolean pref(String key, boolean fallback) {
        return preferences().getBoolean(key, fallback);
    }

    private void setPref(String key, boolean value) {
        preferences().edit().putBoolean(key, value).apply();
    }

    @Override
    protected void updateRows() {
        super.updateRows();
        appearanceTitle = addRow("appearance");
        graphiteRow = addRow(KEY_GRAPHITE);
        shimmerRow = addRow(KEY_SHIMMER);
        chatTitle = addRow("chat");
        scrollHeaderRow = addRow(KEY_SCROLL_HEADER);
        privacyTitle = addRow("privacy");
        ghostModeRow = addRow("ghostMode");
        ayuTitle = addRow("ayuFeatures");
        deletedRow = addRow(NaConfig.INSTANCE.getEnableSaveDeletedMessages().getKey());
        editsRow = addRow(NaConfig.INSTANCE.getEnableSaveEditsHistory().getKey());
        filtersRow = addRow(NaConfig.INSTANCE.getRegexFiltersEnabled().getKey());
        animationTitle = addRow("animations");
        reduceMotionRow = addRow(KEY_REDUCE_MOTION);
        infoRow = addRow("compatibilityInfo");
    }

    @Override
    protected String getActionBarTitle() {
        return "Aurelia";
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
        return R.drawable.msg_settings_old;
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
        } else if (position == shimmerRow) {
            setPref(KEY_SHIMMER, !pref(KEY_SHIMMER, true));
            listAdapter.notifyItemChanged(position);
        } else if (position == scrollHeaderRow) {
            setPref(KEY_SCROLL_HEADER, !pref(KEY_SCROLL_HEADER, true));
            listAdapter.notifyItemChanged(position);
        } else if (position == reduceMotionRow) {
            setPref(KEY_REDUCE_MOTION, !pref(KEY_REDUCE_MOTION, false));
            listAdapter.notifyItemChanged(position);
        } else if (position == ghostModeRow) {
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

    private void toggle(View view, ConfigItem item) {
        boolean enabled = item.toggleConfigBool();
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(enabled);
        }
    }

    private final class ControlAdapter extends BaseListAdapter {
        ControlAdapter(Context context) {
            super(context);
        }

        @Override
        public int getItemViewType(int position) {
            if (position == appearanceTitle || position == chatTitle || position == privacyTitle
                    || position == ayuTitle || position == animationTitle) return TYPE_TEXT;
            if (position == infoRow) return TYPE_INFO_PRIVACY;
            if (position == graphiteRow || position == shimmerRow || position == scrollHeaderRow
                    || position == ghostModeRow || position == deletedRow || position == editsRow
                    || position == filtersRow || position == reduceMotionRow) return TYPE_CHECK;
            return TYPE_SHADOW;
        }

        @NonNull
        @Override
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            if (viewType == TYPE_AURELIA_INFO) {
                return new RecyclerListView.Holder(new TextInfoPrivacyCell(mContext, resourcesProvider));
            }
            return super.onCreateViewHolder(parent, viewType);
        }

        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position, boolean partial) {
            int type = getItemViewType(position);
            if (type == TYPE_TEXT) {
                TextCell cell = (TextCell) holder.itemView;
                if (position == appearanceTitle) {
                    cell.setTextAndValueAndIcon("Внешний вид", "Стекло и графит", R.drawable.msg_theme, true);
                } else if (position == chatTitle) {
                    cell.setTextAndValueAndIcon("Чат", "Шапка и элементы переписки", R.drawable.msg_discussion, true);
                } else if (position == privacyTitle) {
                    cell.setTextAndValueAndIcon("Приватность", "Режим призрака и сетевые статусы", R.drawable.msg_privacy, true);
                } else if (position == ayuTitle) {
                    cell.setTextAndValueAndIcon("Функции AyuGram", "Сохранение и фильтрация сообщений", R.drawable.ayu_ghost, true);
                } else if (position == animationTitle) {
                    cell.setTextAndValueAndIcon("Анимации", "Движение и визуальные эффекты", R.drawable.msg_fave, false);
                }
            } else if (type == TYPE_CHECK) {
                TextCheckCell cell = (TextCheckCell) holder.itemView;
                if (position == graphiteRow) {
                    cell.setTextAndCheck("Плотный графит вместо блюра", pref(KEY_GRAPHITE, false), true);
                } else if (position == shimmerRow) {
                    cell.setTextAndCheck("Переливающиеся контуры", pref(KEY_SHIMMER, true), false);
                } else if (position == scrollHeaderRow) {
                    cell.setTextAndCheck("Скрывать шапку при прокрутке вниз", pref(KEY_SCROLL_HEADER, true), false);
                } else if (position == ghostModeRow) {
                    cell.setTextAndCheck("Настроить режим призрака", false, true);
                } else if (position == deletedRow) {
                    cell.setTextAndCheck("Сохранять удалённые сообщения", NaConfig.INSTANCE.getEnableSaveDeletedMessages().Bool(), true);
                } else if (position == editsRow) {
                    cell.setTextAndCheck("История правок сообщений", NaConfig.INSTANCE.getEnableSaveEditsHistory().Bool(), true);
                } else if (position == filtersRow) {
                    cell.setTextAndCheck("Фильтры сообщений", NaConfig.INSTANCE.getRegexFiltersEnabled().Bool(), false);
                } else if (position == reduceMotionRow) {
                    cell.setTextAndCheck("Уменьшить анимации", pref(KEY_REDUCE_MOTION, false), false);
                }
            } else if (position == infoRow) {
                TextInfoPrivacyCell cell = (TextInfoPrivacyCell) holder.itemView;
                cell.setText("Блюр отключается автоматически на устройствах с малым объёмом памяти и при системном энергосбережении. Настройки AyuGram используют исходные параметры клиента.");
            }
        }
    }
}
