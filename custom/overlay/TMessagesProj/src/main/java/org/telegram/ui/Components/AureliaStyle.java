package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import android.view.View;
import android.view.ViewGroup;

/** Shared Aurelia design tokens. Keep all custom surfaces on this palette. */
public final class AureliaStyle {
    private AureliaStyle() {}

    public static final int BACKGROUND = 0xFF000000;
    public static final int SURFACE = 0xFF1C1C1E;
    public static final int SURFACE_RAISED = 0xFF232323;
    public static final int BOTTOM_SURFACE = 0xFF1A1A1A;
    public static final int TEXT_PRIMARY = 0xFFFFFFFF;
    public static final int TEXT_SECONDARY = 0xFF8E8E93;
    public static final int ACCENT = 0xFFF2E6D8;
    public static final int GLASS_FILL = 0xD91C1C1E;
    public static final int GLASS_ACTIVE_FILL = 0x2EF2E6D8;
    public static final int GLASS_STROKE = 0x24FFFFFF;
    public static final int CONTROL_STROKE = 0x42FFFFFF;
    public static final int NAV_CAPSULE_HEIGHT_DP = 60;
    public static final int NAV_CAPSULE_MAX_WIDTH_DP = 520;
    public static final int NAV_CAPSULE_SIDE_INSET_DP = 16;
    public static final float NAV_CAPSULE_RADIUS_DP = 30f;
    public static final float CHAT_CAPSULE_RADIUS_DP = 29f;
    public static final float HEADER_CAPSULE_RADIUS_DP = 28f;

    public static Typeface regular(Context context) {
        return Typeface.create("sans-serif", Typeface.NORMAL);
    }

    public static Typeface medium(Context context) {
        return Typeface.create("sans-serif-medium", Typeface.NORMAL);
    }

    public static GradientDrawable capsule(Context context, int color, float radiusDp, int strokeColor) {
        float density = context.getResources().getDisplayMetrics().density;
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.RECTANGLE);
        drawable.setColor(color);
        drawable.setCornerRadius(radiusDp * density);
        drawable.setStroke(Math.max(1, Math.round(density)), strokeColor);
        return drawable;
    }

    public static void applyTypefaceTree(View root) {
        if (root instanceof TextView) {
            TextView text = (TextView) root;
            int style = text.getTypeface() == null ? Typeface.NORMAL : text.getTypeface().getStyle();
            text.setTypeface(Typeface.create("sans-serif", style));
        } else if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) applyTypefaceTree(group.getChildAt(i));
        }
    }

    public static void applyPrimaryText(TextView view) {
        if (view == null) return;
        view.setTextColor(TEXT_PRIMARY);
        view.setTypeface(regular(view.getContext()));
    }

    public static void applySecondaryText(TextView view) {
        if (view == null) return;
        view.setTextColor(TEXT_SECONDARY);
        view.setTypeface(regular(view.getContext()));
    }
}
