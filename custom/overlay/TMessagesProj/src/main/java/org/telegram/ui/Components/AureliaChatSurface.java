package org.telegram.ui.Components;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.View.OnAttachStateChangeListener;
import android.view.animation.AccelerateDecelerateInterpolator;

/**
 * Aurelia's restrained black-glass chat composer shell.
 * The outline breathes slowly; it never flashes or changes hue.
 */
public final class AureliaChatSurface {
    private AureliaChatSurface() {}

    public static void apply(View surface) {
        if (surface == null) return;
        final int density = surface.getResources().getDisplayMetrics().densityDpi;
        final float scale = density / 160f;
        final GradientDrawable background = new GradientDrawable();
        background.setShape(GradientDrawable.RECTANGLE);
        background.setColor(Color.rgb(19, 19, 21));
        background.setCornerRadius(29f * scale);
        background.setStroke(Math.max(1, Math.round(scale)), 0x35FFFFFF);
        surface.setBackground(background);

        surface.addOnAttachStateChangeListener(new OnAttachStateChangeListener() {
            private ValueAnimator animator;

            @Override
            public void onViewAttachedToWindow(View view) {
                if (animator != null) animator.cancel();
                animator = ValueAnimator.ofInt(0x28, 0x68);
                animator.setDuration(3600L);
                animator.setRepeatMode(ValueAnimator.REVERSE);
                animator.setRepeatCount(ValueAnimator.INFINITE);
                animator.setInterpolator(new AccelerateDecelerateInterpolator());
                animator.addUpdateListener(value -> {
                    int alpha = (Integer) value.getAnimatedValue();
                    background.setStroke(Math.max(1, Math.round(scale)), Color.argb(alpha, 255, 255, 255));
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
}
