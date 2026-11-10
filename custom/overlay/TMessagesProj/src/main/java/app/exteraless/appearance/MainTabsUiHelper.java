package app.exteraless.appearance;

import android.graphics.RectF;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View.OnAttachStateChangeListener;
import android.widget.FrameLayout;
import android.widget.ImageView;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.LaunchActivity;
import com.exteragram.messenger.plugins.ui.PluginsActivity;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import me.vkryl.android.animator.BoolAnimator;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.AureliaStyle;
import org.telegram.ui.Components.AureliaPerformance;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;
import org.telegram.ui.MainTabsLayout;

import tw.nekomimi.nekogram.helpers.MainTabsHelper;

/**
 * Aurelia Nocturne navigation: a single floating graphite-glass capsule.
 * Tab captions are suppressed by the guarded MainTabsActivity patch; this class
 * owns the capsule geometry, restrained selection surface and safe-area spacing.
 */
public final class MainTabsUiHelper {

    private MainTabsUiHelper() {
    }

    public static boolean isMaterial3NavigationBar() {
        return AppearanceConfig.newNavigationBarStyle() && !MainTabsLayout.isBottomNavigationFloating();
    }

    /** Aurelia uses the floating capsule path; Material 3 remains an explicit opt-in. */
    public static boolean isIosNavigationBar() {
        return AppearanceConfig.iosNavigationBarStyle() && !isMaterial3NavigationBar();
    }

    /** В iOS-стиле обёртка добавляет к системным инсетам ещё 8dp по бокам — вместе с подложкой выходит 16dp. */
    private static int getWrapperSideInset() {
        // Aurelia keeps a real floating margin on both sides, not an edge-to-edge bar.
        return isIosNavigationBar() ? AndroidUtilities.dp(AureliaStyle.NAV_CAPSULE_SIDE_INSET_DP) : 0;
    }

    /** A calm 60dp capsule leaves room for the gesture area without crowding chat content. */
    public static int getTabsViewHeightDp() {
        return isMaterial3NavigationBar() ? 64 : AureliaStyle.NAV_CAPSULE_HEIGHT_DP;
    }

    public static int getTabsViewHeight(int bottomInset) {
        return AndroidUtilities.dp(isMaterial3NavigationBar() ? 64 : AureliaStyle.NAV_CAPSULE_HEIGHT_DP)
                + (isMaterial3NavigationBar() ? bottomInset : 0);
    }

    /** Icon-only items are centered vertically inside the capsule. */
    public static int getTabsInnerPaddingVertical() {
        return isMaterial3NavigationBar() ? 0 : AndroidUtilities.dp(6);
    }

    public static int getTabsInnerPaddingHorizontal() {
        return isMaterial3NavigationBar() ? 0 : AndroidUtilities.dp(8);
    }

    /** Keep the glass capsule inset from both screen edges. */
    public static int getBackgroundInset() {
        return isMaterial3NavigationBar() ? 0 : AndroidUtilities.dp(2);
    }

    public static float getBackgroundRadius() {
        return isMaterial3NavigationBar() ? 0 : AndroidUtilities.dp(AureliaStyle.NAV_CAPSULE_RADIUS_DP);
    }

    /** В M3 и iOS-стиле панель растянута на всю ширину. */
    public static int getTabsViewWidth() {
        if (isMaterial3NavigationBar()) {
            return LayoutHelper.MATCH_PARENT;
        }
        if (isIosNavigationBar()) {
            final int screenWidth = AndroidUtilities.displaySize.x;
            return Math.max(AndroidUtilities.dp(280), Math.min(AndroidUtilities.dp(AureliaStyle.NAV_CAPSULE_MAX_WIDTH_DP), screenWidth - AndroidUtilities.dp(AureliaStyle.NAV_CAPSULE_SIDE_INSET_DP * 2)));
        }
        return MainTabsHelper.getTabsViewWidth();
    }

    /**
     * Subtle non-uniform rhythm for Aurelia's six icon-only floating tabs.
     * Outer tabs get a little more breathing room; the inner pair stays compact.
     */
    public static float getAureliaTabWidthWeight(int index) {
        switch (index) {
            case 0:
            case 5:
                return 1.12f;
            case 2:
            case 3:
                return 1.04f;
            default:
                return 0.92f;
        }
    }

    /** Keep the compose FAB above the 60dp floating capsule. */
    public static int getTabsFabOffsetDp() {
        return isMaterial3NavigationBar() ? 64 : 72;
    }

    /** В M3 и iOS-стиле панель во всю ширину (в M3 ещё и без внутренних отступов). */
    public static void applyTabsLayoutStyle(MainTabsLayout layout, int legacyMaxWidthPx) {
        final int paddingH = getTabsInnerPaddingHorizontal();
        final int paddingV = getTabsInnerPaddingVertical();
        layout.setPadding(paddingH, paddingV, paddingH, paddingV);
        layout.setMaxWidth(isMaterial3NavigationBar() || isIosNavigationBar() ? 0 : legacyMaxWidthPx);
    }

    /**
     * В M3 нижний системный отступ уходит внутрь панели, а обёртка его не держит.
     * Левый и правый инсеты несёт обёртка, поэтому переданы отдельно.
     */
    public static void applyTabsBottomInset(MainTabsLayout layout, View wrapper, int bottomInset, int leftInset, int rightInset) {
        applyTabsBottomInset(layout, bottomInset);
        final int side = getWrapperSideInset();
        wrapper.setPadding(leftInset + side, 0, rightInset + side, isMaterial3NavigationBar() ? 0 : bottomInset);
        ensureQuickActions(layout, wrapper);
    }

    public static void applyTabsBottomInset(MainTabsLayout layout, int bottomInset) {
        final int height = getTabsViewHeight(bottomInset);
        final ViewGroup.LayoutParams lp = layout.getLayoutParams();
        if (lp != null && lp.height != height) {
            lp.height = height;
            layout.setLayoutParams(lp);
        }
        final int paddingBottom = getTabsInnerPaddingVertical() + (isMaterial3NavigationBar() ? bottomInset : 0);
        if (layout.getPaddingBottom() != paddingBottom) {
            layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), paddingBottom);
        }
    }

    /** В M3 обводки у панели нет; значения не-M3 ветки — те же, что в mainTabs. */
    public static BlurredBackgroundProviderBuilder applyBackgroundStroke(BlurredBackgroundProviderBuilder builder) {
        if (isMaterial3NavigationBar()) {
            return builder
                    .setStrokeColorTop(0, 0)
                    .setStrokeColorBottom(0, 0)
                    .setStrokeWidth(0, 0);
        }
        return builder
                .setStrokeColorTop(0x0AFFFFFF, 0x18FFFFFF)
                .setStrokeColorBottom(0x1AFFFFFF, 0x26FFFFFF)
                .setStrokeWidth(AndroidUtilities.dpf2(0.5f), AndroidUtilities.dpf2(0.5f));
    }

    public static void setBlurBounds(RectF rectF, View view, int bottomInset) {
        final int bottom;
        final int top;
        if (isMaterial3NavigationBar()) {
            bottom = view.getMeasuredHeight();
            top = bottom - AndroidUtilities.dp(64) - bottomInset;
        } else {
            bottom = view.getMeasuredHeight() - bottomInset - AndroidUtilities.dp(MainTabsHelper.getMainTabsMargin());
            top = bottom - AndroidUtilities.dp(MainTabsHelper.getMainTabsHeight());
        }
        rectF.set(0, top, view.getMeasuredWidth(), bottom);
    }

    public static void setMainTabSelectedIndicatorBounds(RectF rectF, float width, int height) {
        final float w = Math.min(AndroidUtilities.dp(46), Math.max(0, width - AndroidUtilities.dp(8) * 2));
        final float h = Math.min(AndroidUtilities.dp(38), height);
        final float x = (width - w) / 2f;
        final float y = MainTabsHelper.isMainTabsHideTitleStyle()
                ? (height - h) / 2f
                : AndroidUtilities.dp(6);
        rectF.set(x, y, w + x, h + y);
    }

    public static int getMainTabSelectedIndicatorColor(int color, float factor) {
        return Theme.multAlpha(AureliaStyle.ACCENT, Math.min(0.30f, Math.max(0f, factor * 0.24f)));
    }

    public static float getMaterial3MainTabIconTopDp() {
        return 10.0f;
    }

    public static float getMaterial3MainTabAvatarTopDp() {
        return getMaterial3MainTabIconTopDp() + 1.0f;
    }

    public static float getMainTabCounterCenterY(boolean material3, int height) {
        if (!material3) {
            return AndroidUtilities.dpf2(10.0f);
        }
        return MainTabsHelper.isMainTabsHideTitleStyle()
                ? height / 2f - AndroidUtilities.dpf2(6.0f)
                : AndroidUtilities.dp(getMaterial3MainTabIconTopDp() + 6.0f);
    }

    public static float getSelectedBackgroundScaleX(boolean material3, float factor) {
        return AndroidUtilities.lerp(material3 ? 0.5f : 0.72f, 1.0f, factor);
    }

    public static float getSelectedBackgroundScaleY(boolean material3, float factor) {
        return AndroidUtilities.lerp(material3 ? 0.75f : 0.82f, 1.0f, factor);
    }

    public static void applyMaterial3MainTabStyle(TextView textView, BoolAnimator animator) {
        animator.setDuration(500L);
        animator.setInterpolator(CubicBezierInterpolator.Emphasized);
        textView.setIncludeFontPadding(false);
        textView.setLetterSpacing(0.04166667f);
        textView.setLayoutParams(LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 16.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
    }

    public static void setMaterial3MainTabSelected(BoolAnimator selected, BoolAnimator background, boolean value, boolean animated) {
        selected.setValue(value, animated);
        background.setDuration(value ? 100L : 200L);
        background.setInterpolator(value ? CubicBezierInterpolator.Emphasized : CubicBezierInterpolator.EmphasizedAccelerate);
        background.setValue(value, animated);
    }

    public static Drawable createMainTabsScrimBackground(Theme.ResourcesProvider resourcesProvider, boolean circle) {
        final int color = circle ? Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider) : AureliaStyle.GLASS_ACTIVE_FILL;
        final ShapeDrawable drawable = circle
                ? Theme.createCircleDrawable(AndroidUtilities.dp(40), color)
                : Theme.createRoundRectDrawable(AndroidUtilities.dp(19), color);
        drawable.getPaint().setShadowLayer(AndroidUtilities.dp(8), 0, AndroidUtilities.dp(2), Theme.multAlpha(0xFF000000, 0.28f));
        if (!isMaterial3NavigationBar()) {
            return drawable;
        }
        return new InsetDrawable(drawable, AndroidUtilities.dp(8), 0, AndroidUtilities.dp(8), 0);
    }
    private static final String PREFS_NAME = "aurelia_ui";
    private static final String KEY_QUICK_SAVED = "nav_quick_saved";
    private static final String KEY_QUICK_ARCHIVE = "nav_quick_archive";
    private static final String KEY_QUICK_PLUGINS = "nav_quick_plugins";
    private static final String KEY_QUICK_SHIMMER = "nav_quick_shimmer";
    private static final String KEY_TAB_ORDER = "nav_tab_order";

    /** Returns a validated permutation of the six existing native tab slots. */
    public static int[] getAureliaTabOrder() {
        final int[] defaults = {0, 1, 2, 3, 4, 5};
        final SharedPreferences prefs = quickPreferences();
        if (prefs == null) return defaults;
        final String raw = prefs.getString(KEY_TAB_ORDER, "");
        if (raw == null || raw.trim().isEmpty()) return defaults;
        final String[] parts = raw.split(",");
        if (parts.length != defaults.length) return defaults;
        final int[] order = new int[defaults.length];
        final boolean[] seen = new boolean[defaults.length];
        try {
            for (int i = 0; i < parts.length; i++) {
                final int value = Integer.parseInt(parts[i].trim());
                if (value < 0 || value >= defaults.length || seen[value]) return defaults;
                seen[value] = true;
                order[i] = value;
            }
            return order;
        } catch (NumberFormatException ignored) {
            return defaults;
        }
    }

    public static void setAureliaTabOrder(int[] order) {
        if (order == null || order.length != 6) return;
        final boolean[] seen = new boolean[6];
        final StringBuilder value = new StringBuilder();
        for (int i = 0; i < order.length; i++) {
            final int slot = order[i];
            if (slot < 0 || slot >= 6 || seen[slot]) return;
            seen[slot] = true;
            if (i > 0) value.append(',');
            value.append(slot);
        }
        final SharedPreferences prefs = quickPreferences();
        if (prefs != null) prefs.edit().putString(KEY_TAB_ORDER, value.toString()).apply();
    }

    public static void resetAureliaTabOrder() {
        final SharedPreferences prefs = quickPreferences();
        if (prefs != null) prefs.edit().remove(KEY_TAB_ORDER).apply();
    }
    private static WeakReference<QuickActionController> activeQuickActions = new WeakReference<>(null);

    private static SharedPreferences quickPreferences() {
        Context context = ApplicationLoader.applicationContext;
        return context == null ? null : context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    /** Called by the Abysside settings screen after a quick-action preference changes. */
    public static void refreshQuickActions() {
        QuickActionController controller = activeQuickActions.get();
        if (controller != null) {
            controller.refresh();
        }
    }

    private static void ensureQuickActions(MainTabsLayout layout, View wrapperView) {
        if (!(wrapperView instanceof FrameLayout)) {
            return;
        }
        QuickActionController controller = activeQuickActions.get();
        if (controller == null || controller.layout() != layout || controller.wrapper() != wrapperView) {
            controller = new QuickActionController(layout, (FrameLayout) wrapperView);
            activeQuickActions = new WeakReference<>(controller);
        }
        controller.refresh();
    }

    /**
     * Native equivalent of the CompactNavPlus shortcuts. The buttons are children of the
     * existing tabs wrapper, so they follow its visibility/translation without polling the
     * view tree or installing a per-frame listener.
     */
    private static final class QuickActionController {
        private final WeakReference<MainTabsLayout> layoutRef;
        private final WeakReference<FrameLayout> wrapperRef;
        private final Map<String, QuickButton> buttons = new HashMap<>();
        private final View.OnLayoutChangeListener layoutListener = (v, l, t, r, b, ol, ot, or, ob) -> sync();

        QuickActionController(MainTabsLayout layout, FrameLayout wrapper) {
            layoutRef = new WeakReference<>(layout);
            wrapperRef = new WeakReference<>(wrapper);
            wrapper.setClipChildren(false);
            wrapper.setClipToPadding(false);
            wrapper.addOnLayoutChangeListener(layoutListener);
            layout.addOnLayoutChangeListener(layoutListener);
        }

        MainTabsLayout layout() {
            return layoutRef.get();
        }

        FrameLayout wrapper() {
            return wrapperRef.get();
        }

        void refresh() {
            MainTabsLayout layout = layout();
            FrameLayout wrapper = wrapper();
            if (layout == null || wrapper == null) {
                removeAll();
                return;
            }
            SharedPreferences prefs = quickPreferences();
            if (prefs == null || !isIosNavigationBar() || !MainTabsLayout.isBottomNavigationVisible()) {
                removeAll();
                return;
            }
            ensure("saved", prefs.getBoolean(KEY_QUICK_SAVED, true), R.drawable.msg_saved_solar);
            ensure("archive", prefs.getBoolean(KEY_QUICK_ARCHIVE, false), R.drawable.msg_archive_solar);
            ensure("plugins", prefs.getBoolean(KEY_QUICK_PLUGINS, true), R.drawable.msg_plugins_solar);
            boolean shimmer = prefs.getBoolean(KEY_QUICK_SHIMMER, true);
            for (QuickButton button : buttons.values()) {
                button.setShimmer(shimmer);
            }
            sync();
        }

        private void ensure(String key, boolean enabled, int icon) {
            if (!enabled) {
                remove(key);
                return;
            }
            if (buttons.containsKey(key)) {
                return;
            }
            FrameLayout wrapper = wrapper();
            if (wrapper == null) {
                return;
            }
            ImageView view = new ImageView(wrapper.getContext());
            view.setImageResource(icon);
            view.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int inset = AndroidUtilities.dp(10);
            view.setPadding(inset, inset, inset, inset);
            view.setColorFilter(AureliaStyle.TEXT_PRIMARY, PorterDuff.Mode.SRC_IN);
            view.setContentDescription(key.equals("saved") ? "الرسائل المحفوظة"
                    : key.equals("archive") ? "الأرشيف" : "الإضافات");
            GradientDrawable background = new GradientDrawable();
            background.setShape(GradientDrawable.OVAL);
            background.setColor(AureliaStyle.GLASS_FILL);
            background.setStroke(Math.max(1, AndroidUtilities.dp(1)), AureliaStyle.GLASS_STROKE);
            view.setBackground(background);
            view.setElevation(AndroidUtilities.dp(5));
            QuickButton button = new QuickButton(key, view, background);
            view.setOnClickListener(v -> open(key));
            view.addOnAttachStateChangeListener(button.attachListener);
            wrapper.addView(view, new FrameLayout.LayoutParams(AndroidUtilities.dp(42),
                    AndroidUtilities.dp(42), Gravity.LEFT | Gravity.TOP));
            buttons.put(key, button);
            if (view.isAttachedToWindow()) {
                button.startShimmer();
            }
        }

        private void remove(String key) {
            QuickButton button = buttons.remove(key);
            FrameLayout wrapper = wrapper();
            if (button == null) return;
            button.stopShimmer();
            if (wrapper != null) wrapper.removeView(button.view);
        }

        private void removeAll() {
            for (String key : new ArrayList<>(buttons.keySet())) {
                remove(key);
            }
        }

        void sync() {
            MainTabsLayout layout = layout();
            FrameLayout wrapper = wrapper();
            if (layout == null || wrapper == null || buttons.isEmpty()) {
                return;
            }
            boolean visible = isIosNavigationBar() && MainTabsLayout.isBottomNavigationVisible()
                    && layout.isShown() && layout.getAlpha() > 0.05f
                    && layout.getWidth() > 0 && wrapper.getWidth() > 0;
            for (QuickButton button : buttons.values()) {
                button.view.setVisibility(visible ? View.VISIBLE : View.GONE);
            }
            if (!visible) return;

            final int size = AndroidUtilities.dp(42);
            final int gap = AndroidUtilities.dp(8);
            final int rightInset = AndroidUtilities.dp(40);
            final float pluginsCenter = layout.getX() + layout.getWidth() - rightInset;
            ArrayList<String> shown = new ArrayList<>();
            for (String key : new String[]{"saved", "archive", "plugins"}) {
                if (buttons.containsKey(key)) shown.add(key);
            }
            if (shown.isEmpty()) return;
            int pluginsIndex = shown.indexOf("plugins");
            if (pluginsIndex < 0) pluginsIndex = shown.size() - 1;
            final float x0 = pluginsCenter - size / 2f - pluginsIndex * (size + gap);
            final float y0 = layout.getY() - size - AndroidUtilities.dp(10);
            for (int i = 0; i < shown.size(); i++) {
                QuickButton button = buttons.get(shown.get(i));
                FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) button.view.getLayoutParams();
                if (lp.width != size || lp.height != size) {
                    lp.width = size;
                    lp.height = size;
                    button.view.setLayoutParams(lp);
                }
                button.view.setX(x0 + i * (size + gap));
                button.view.setY(y0);
            }
        }

        private void open(String key) {
            var fragment = LaunchActivity.getSafeLastFragment();
            if (fragment == null) return;
            try {
                if ("saved".equals(key)) {
                    Bundle args = new Bundle();
                    args.putLong("user_id", UserConfig.getInstance(UserConfig.selectedAccount).getClientUserId());
                    fragment.presentFragment(new ChatActivity(args));
                } else if ("archive".equals(key)) {
                    Bundle args = new Bundle();
                    args.putInt("folderId", 1);
                    fragment.presentFragment(new DialogsActivity(args));
                } else if ("plugins".equals(key)) {
                    fragment.presentFragment(new PluginsActivity());
                }
            } catch (Exception ignored) {
            }
        }

        private final class QuickButton {
            final String key;
            final ImageView view;
            final GradientDrawable background;
            ValueAnimator animator;
            final OnAttachStateChangeListener attachListener = new OnAttachStateChangeListener() {
                @Override public void onViewAttachedToWindow(View v) { startShimmer(); }
                @Override public void onViewDetachedFromWindow(View v) { stopShimmer(); }
            };

            QuickButton(String key, ImageView view, GradientDrawable background) {
                this.key = key;
                this.view = view;
                this.background = background;
            }

            void setShimmer(boolean enabled) {
                if (enabled) startShimmer();
                else {
                    stopShimmer();
                    background.setStroke(Math.max(1, AndroidUtilities.dp(1)), AureliaStyle.GLASS_STROKE);
                }
            }

            void startShimmer() {
                if (animator != null || !view.isAttachedToWindow()
                        || !AureliaPerformance.shouldAnimateShimmer(view.getContext())) return;
                SharedPreferences prefs = quickPreferences();
                if (prefs == null || !prefs.getBoolean(KEY_QUICK_SHIMMER, true)) return;
                animator = ValueAnimator.ofInt(0x28, AureliaPerformance.shimmerAlphaMax());
                animator.setDuration(5200L);
                animator.setRepeatMode(ValueAnimator.REVERSE);
                animator.setRepeatCount(ValueAnimator.INFINITE);
                animator.setInterpolator(CubicBezierInterpolator.Emphasized);
                animator.addUpdateListener(value -> background.setStroke(
                        Math.max(1, AndroidUtilities.dp(1)),
                        AureliaPerformance.shimmerStrokeColor((Integer) value.getAnimatedValue())));
                animator.start();
            }

            void stopShimmer() {
                if (animator != null) {
                    animator.cancel();
                    animator = null;
                }
            }
        }
    }

}
