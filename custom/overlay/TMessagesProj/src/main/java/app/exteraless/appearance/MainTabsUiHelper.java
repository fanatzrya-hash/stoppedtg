package app.exteraless.appearance;

import android.graphics.RectF;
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
}
