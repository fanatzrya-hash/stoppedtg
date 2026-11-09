package org.telegram.ui.Components;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.View.OnAttachStateChangeListener;
import android.view.animation.AccelerateDecelerateInterpolator;

/** Black graphite surfaces and restrained monochrome controls for Aurelia. */
public final class AureliaChatSurface {
    private AureliaChatSurface() {}

    private static float density(View view) {
        return view.getResources().getDisplayMetrics().density;
    }

    public static boolean shouldUseBlur(View view) {
        return view != null && AureliaPerformance.shouldUseBlur(view.getContext());
    }

    public static void apply(View surface) {
        if (surface == null) return;
        final float scale = density(surface);
        final GradientDrawable background = new GradientDrawable();
        background.setShape(GradientDrawable.RECTANGLE);
        background.setColor(AureliaStyle.SURFACE);
        background.setCornerRadius(29f * scale);
        background.setStroke(Math.max(1, Math.round(scale)), AureliaStyle.GLASS_STROKE);
        surface.setBackground(background);
        surface.setClipToOutline(true);

        surface.addOnAttachStateChangeListener(new OnAttachStateChangeListener() {
            private ValueAnimator animator;

            @Override
            public void onViewAttachedToWindow(View view) {
                if (animator != null) animator.cancel();
                // Decorative shimmer is deliberately disabled on low-RAM devices
                // and while system battery saver is active.
                if (!AureliaPerformance.shouldAnimateShimmer(view.getContext())) {
                    background.setStroke(Math.max(1, Math.round(scale)), AureliaStyle.GLASS_STROKE);
                    return;
                }
                animator = ValueAnimator.ofInt(0x24, AureliaPerformance.shimmerAlphaMax());
                animator.setDuration(5200L);
                animator.setRepeatMode(ValueAnimator.REVERSE);
                animator.setRepeatCount(ValueAnimator.INFINITE);
                animator.setInterpolator(new AccelerateDecelerateInterpolator());
                animator.addUpdateListener(value -> {
                    int alpha = (Integer) value.getAnimatedValue();
                    background.setStroke(Math.max(1, Math.round(scale)),
                        AureliaPerformance.shimmerStrokeColor(alpha));
                });
                animator.start();
            }

            @Override
            public void onViewDetachedFromWindow(View view) {
                if (animator != null) {
                    animator.cancel();
                    animator = null;
                }
            }
        });
    }

    /** Compact graphite button with a fine edge and native Android ripple. */
    public static void styleControl(View control) {
        if (control == null) return;
        float scale = density(control);
        GradientDrawable shape = new GradientDrawable();
        shape.setShape(GradientDrawable.OVAL);
        shape.setColor(AureliaStyle.SURFACE_RAISED);
        shape.setStroke(Math.max(1, Math.round(scale)), 0x42FFFFFF);
        GradientDrawable mask = new GradientDrawable();
        mask.setShape(GradientDrawable.OVAL);
        mask.setColor(Color.WHITE);
        control.setBackground(new RippleDrawable(
            ColorStateList.valueOf(0x35FFFFFF), shape, mask
        ));
        control.setElevation(1.5f * scale);
        control.addOnAttachStateChangeListener(new OnAttachStateChangeListener() {
            private ValueAnimator animator;

            @Override
            public void onViewAttachedToWindow(View view) {
                if (!AureliaPerformance.shouldAnimateShimmer(view.getContext())) return;
                if (animator != null) animator.cancel();
                animator = ValueAnimator.ofInt(0x20, AureliaPerformance.shimmerAlphaMax());
                animator.setDuration(6200L);
                animator.setRepeatMode(ValueAnimator.REVERSE);
                animator.setRepeatCount(ValueAnimator.INFINITE);
                animator.setInterpolator(new AccelerateDecelerateInterpolator());
                animator.addUpdateListener(value -> shape.setStroke(
                    Math.max(1, Math.round(scale)),
                    AureliaPerformance.shimmerStrokeColor((Integer) value.getAnimatedValue())
                ));
                animator.start();
            }

            @Override
            public void onViewDetachedFromWindow(View view) {
                if (animator != null) {
                    animator.cancel();
                    animator = null;
                    shape.setStroke(Math.max(1, Math.round(scale)), 0x42FFFFFF);
                }
            }
        });
    }
}
