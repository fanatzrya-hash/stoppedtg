package org.telegram.ui.Components;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.View.OnAttachStateChangeListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.ui.Cells.DialogCell;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.blur3.BlurredBackgroundDrawableViewFactory;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProvider;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;
import org.telegram.ui.Components.blur3.drawable.color.impl.BlurredBackgroundProviderImpl;
import org.telegram.ui.Components.blur3.source.BlurredBackgroundSourceColor;
import org.telegram.ui.Components.chat.ViewPositionWatcher;

/** Black graphite surfaces and restrained monochrome controls for Aurelia. */
public final class AureliaChatSurface {
    private AureliaChatSurface() {}

    private static float density(View view) {
        return view.getResources().getDisplayMetrics().density;
    }

    public static boolean shouldUseBlur(View view) {
        return view != null && AureliaPerformance.shouldUseBlur(view.getContext());
    }

    private static ViewGroup findBlurRoot(View surface, ViewGroup preferred) {
        if (preferred != null) {
            View current = surface;
            while (current != null) {
                if (current == preferred) return preferred;
                ViewParent parent = current.getParent();
                current = parent instanceof View ? (View) parent : null;
            }
        }
        ViewParent parent = surface.getParent();
        return parent instanceof ViewGroup ? (ViewGroup) parent : preferred;
    }

    private static final class GlassSurface {
        final BlurredBackgroundDrawable drawable;

        GlassSurface(BlurredBackgroundDrawable drawable) {
            this.drawable = drawable;
        }
    }

    private static GlassSurface createGlass(
            View surface,
            ViewGroup root,
            Theme.ResourcesProvider resourcesProvider,
            int sourceColor,
            boolean topPanel
    ) {
        if (surface == null || root == null) return null;
        BlurredBackgroundSourceColor source = new BlurredBackgroundSourceColor();
        source.setColor(sourceColor);
        ViewPositionWatcher watcher = new ViewPositionWatcher(root);
        BlurredBackgroundDrawableViewFactory factory = new BlurredBackgroundDrawableViewFactory(source);
        factory.setSourceRootView(watcher, root);

        BlurredBackgroundProvider base = topPanel
                ? BlurredBackgroundProviderImpl.topPanelChatActivity(resourcesProvider)
                : BlurredBackgroundProviderImpl.bottomPanelChatActivity(resourcesProvider);
        BlurredBackgroundProviderBuilder provider = new BlurredBackgroundProviderBuilder(resourcesProvider)
                .setBackgroundColor((r, isDark) -> base.getBackgroundColor())
                .setShadowColor((r, isDark) -> base.getShadowColor())
                .setStrokeColorTop((r, isDark) -> 0)
                .setStrokeColorBottom((r, isDark) -> 0)
                .setStrokeColorFull((r, isDark) -> 0)
                .setStrokeWidth(0f, 0f)
                .setShadowLayer(base.getShadowRadius(), base.getShadowDx(), base.getShadowDy());
        BlurredBackgroundDrawable drawable = factory.create(surface, provider.build());
        return drawable == null ? null : new GlassSurface(drawable);
    }

    /** Animate a light outline in the ViewOverlay; do not rebuild the blur drawable on every frame. */
    private static void animateBlurStroke(View surface, float radiusDp,
                                          int leftInset, int topInset, int rightInset, int bottomInset) {
        final float scale = density(surface);
        final int strokeWidth = Math.max(1, Math.round(scale));
        final GradientDrawable outline = new GradientDrawable();
        outline.setShape(GradientDrawable.RECTANGLE);
        outline.setColor(Color.TRANSPARENT);
        outline.setCornerRadius(radiusDp * scale);
        outline.setStroke(strokeWidth, AureliaStyle.GLASS_STROKE);

        Runnable updateBounds = () -> outline.setBounds(
                leftInset, topInset,
                Math.max(leftInset, surface.getWidth() - rightInset),
                Math.max(topInset, surface.getHeight() - bottomInset));
        surface.addOnLayoutChangeListener((view, left, top, right, bottom,
                                           oldLeft, oldTop, oldRight, oldBottom) -> updateBounds.run());

        OnAttachStateChangeListener listener = new OnAttachStateChangeListener() {
            private ValueAnimator animator;

            private void attach(View view) {
                updateBounds.run();
                view.getOverlay().add(outline);
                if (!AureliaPerformance.shouldAnimateShimmer(view.getContext())) {
                    outline.setStroke(strokeWidth, AureliaStyle.GLASS_STROKE);
                    return;
                }
                if (animator != null) animator.cancel();
                animator = ValueAnimator.ofInt(0x24, AureliaPerformance.shimmerAlphaMax());
                animator.setDuration(5200L);
                animator.setRepeatMode(ValueAnimator.REVERSE);
                animator.setRepeatCount(ValueAnimator.INFINITE);
                animator.setInterpolator(new AccelerateDecelerateInterpolator());
                animator.addUpdateListener(value -> outline.setStroke(
                        strokeWidth,
                        AureliaPerformance.shimmerStrokeColor((Integer) value.getAnimatedValue())));
                animator.start();
            }

            @Override
            public void onViewAttachedToWindow(View view) {
                attach(view);
            }

            @Override
            public void onViewDetachedFromWindow(View view) {
                if (animator != null) {
                    animator.cancel();
                    animator = null;
                }
                view.getOverlay().remove(outline);
                outline.setStroke(strokeWidth, AureliaStyle.GLASS_STROKE);
            }
        };
        surface.addOnAttachStateChangeListener(listener);
        if (surface.isAttachedToWindow()) listener.onViewAttachedToWindow(surface);
    }

    private static void animateStroke(View surface, GradientDrawable stroke, float scale) {
        OnAttachStateChangeListener listener = new OnAttachStateChangeListener() {
            private ValueAnimator animator;

            @Override
            public void onViewAttachedToWindow(View view) {
                if (animator != null) animator.cancel();
                if (!AureliaPerformance.shouldAnimateShimmer(view.getContext())) {
                    stroke.setStroke(Math.max(1, Math.round(scale)), AureliaStyle.GLASS_STROKE);
                    return;
                }
                animator = ValueAnimator.ofInt(0x24, AureliaPerformance.shimmerAlphaMax());
                animator.setDuration(5200L);
                animator.setRepeatMode(ValueAnimator.REVERSE);
                animator.setRepeatCount(ValueAnimator.INFINITE);
                animator.setInterpolator(new AccelerateDecelerateInterpolator());
                animator.addUpdateListener(value -> stroke.setStroke(
                        Math.max(1, Math.round(scale)),
                        AureliaPerformance.shimmerStrokeColor((Integer) value.getAnimatedValue())));
                animator.start();
            }

            @Override
            public void onViewDetachedFromWindow(View view) {
                if (animator != null) {
                    animator.cancel();
                    animator = null;
                }
                stroke.setStroke(Math.max(1, Math.round(scale)), AureliaStyle.GLASS_STROKE);
            }
        };
        surface.addOnAttachStateChangeListener(listener);
        if (surface.isAttachedToWindow()) listener.onViewAttachedToWindow(surface);
    }

    public static void apply(View surface) {
        if (surface == null) return;
        final float scale = density(surface);
        final GradientDrawable background = new GradientDrawable();
        background.setShape(GradientDrawable.RECTANGLE);
        background.setColor(AureliaStyle.SURFACE);
        background.setCornerRadius(AureliaStyle.CHAT_CAPSULE_RADIUS_DP * scale);
        background.setStroke(Math.max(1, Math.round(scale)), AureliaStyle.GLASS_STROKE);
        surface.setBackground(background);
        surface.setClipToOutline(true);
        animateStroke(surface, background, scale);
    }

    /** One glass capsule around the entire composer; older Android gets a graphite fallback. */
    public static void applyGlass(View surface, ViewGroup root, Theme.ResourcesProvider resourcesProvider) {
        if (surface == null) return;
        float scale = density(surface);
        ViewGroup blurRoot = findBlurRoot(surface, root);
        if (!shouldUseBlur(surface) || blurRoot == null) {
            apply(surface);
            return;
        }
        GlassSurface glassSurface = createGlass(surface, blurRoot, resourcesProvider,
                Theme.getColor(Theme.key_chat_messagePanelBackground, resourcesProvider), false);
        if (glassSurface == null) {
            apply(surface);
            return;
        }
        glassSurface.drawable.setRadius(AureliaStyle.CHAT_CAPSULE_RADIUS_DP * scale);
        glassSurface.drawable.setPadding(Math.max(1, Math.round(scale)));
        surface.setBackground(glassSurface.drawable);
        surface.setClipToOutline(true);
        animateBlurStroke(surface, AureliaStyle.CHAT_CAPSULE_RADIUS_DP, 0, 0, 0, 0);
    }

    /** A single inset capsule for the chat header, not separate back/title/menu pills. */
    public static void applyChatHeader(ActionBar actionBar, ViewGroup root, Theme.ResourcesProvider resourcesProvider) {
        if (actionBar == null) return;
        float scale = density(actionBar);
        ViewGroup blurRoot = findBlurRoot(actionBar, root);
        android.graphics.drawable.Drawable background = null;
        if (shouldUseBlur(actionBar) && blurRoot != null) {
            GlassSurface glassSurface = createGlass(actionBar, blurRoot, resourcesProvider,
                    Theme.getColor(Theme.key_chat_topPanelBackground, resourcesProvider), true);
            if (glassSurface != null) {
                glassSurface.drawable.setRadius(AureliaStyle.HEADER_CAPSULE_RADIUS_DP * scale);
                glassSurface.drawable.setPadding(Math.max(1, Math.round(scale)));
                animateBlurStroke(actionBar, AureliaStyle.HEADER_CAPSULE_RADIUS_DP,
                        Math.round(12f * scale), AndroidUtilities.statusBarHeight + Math.round(4f * scale),
                        Math.round(12f * scale), Math.round(4f * scale));
                background = new InsetDrawable(glassSurface.drawable,
                        Math.round(12f * scale), AndroidUtilities.statusBarHeight + Math.round(4f * scale),
                        Math.round(12f * scale), Math.round(4f * scale));
            }
        }
        if (background == null) {
            GradientDrawable capsule = new GradientDrawable();
            capsule.setShape(GradientDrawable.RECTANGLE);
            capsule.setColor(AureliaStyle.GLASS_FILL);
            capsule.setCornerRadius(AureliaStyle.HEADER_CAPSULE_RADIUS_DP * scale);
            capsule.setStroke(Math.max(1, Math.round(scale)), AureliaStyle.GLASS_STROKE);
            background = new InsetDrawable(capsule,
                    Math.round(12f * scale), AndroidUtilities.statusBarHeight + Math.round(4f * scale),
                    Math.round(12f * scale), Math.round(4f * scale));
        }
        actionBar.setExtraHeight(AndroidUtilities.dp(8));
        actionBar.setBackgroundColor(Color.TRANSPARENT);
        actionBar.setBackButtonImage(org.telegram.messenger.R.drawable.aurelia_ic_back);
        actionBar.setBackground(background);
        actionBar.setTitleColor(AureliaStyle.ACCENT);
        actionBar.setSubtitleColor(AureliaStyle.TEXT_SECONDARY);
        actionBar.setItemsColor(AureliaStyle.ACCENT, false);
        actionBar.setCastShadows(false);
        actionBar.setClipChildren(false);
        actionBar.setElevation(3f * scale);
    }

    /** Attach selectable monochrome outlines to every visible dialog row. */
    public static void attachDialogOutlines(RecyclerView list) {
        if (list == null || "aurelia_dialog_outlines".equals(list.getTag())) return;
        list.setTag("aurelia_dialog_outlines");
        final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(Math.max(1f, density(list)));
        final RecyclerView.ItemDecoration decoration = new RecyclerView.ItemDecoration() {
            @Override
            public void onDrawOver(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
                android.content.Context context = ApplicationLoader.applicationContext;
                if (context == null) return;
                android.content.SharedPreferences prefs = context.getSharedPreferences("aurelia_ui", android.content.Context.MODE_PRIVATE);
                int mode = prefs.getInt("outline_mode", 0);
                if (!prefs.getBoolean("shimmer_enabled", true)) return;
                paint.setColor(AureliaPerformance.shimmerStrokeColor(AureliaPerformance.shimmerAlphaMax()));
                for (int i = 0; i < parent.getChildCount(); i++) {
                    View child = parent.getChildAt(i);
                    if (!(child instanceof DialogCell) || child.getVisibility() != View.VISIBLE) continue;
                    float left = child.getLeft() + AndroidUtilities.dp(8);
                    float right = child.getRight() - AndroidUtilities.dp(8);
                    float top = child.getTop() + AndroidUtilities.dp(3);
                    float bottom = child.getBottom() - AndroidUtilities.dp(3);
                    float radius = AndroidUtilities.dp(13);
                    if (mode == 0) {
                        canvas.drawRoundRect(new RectF(left, top, right, bottom), radius, radius, paint);
                    } else if (mode == 1) {
                        float edge = AndroidUtilities.dp(18);
                        canvas.drawLine(left + radius, top, left + edge, top, paint);
                        canvas.drawLine(left, top + radius, left, top + edge, paint);
                        canvas.drawLine(right - edge, top, right - radius, top, paint);
                        canvas.drawLine(right, top + radius, right, top + edge, paint);
                        canvas.drawLine(left + radius, bottom, left + edge, bottom, paint);
                        canvas.drawLine(left, bottom - radius, left, bottom - edge, paint);
                        canvas.drawLine(right - edge, bottom, right - radius, bottom, paint);
                        canvas.drawLine(right, bottom - radius, right, bottom - edge, paint);
                    } else {
                        float centerY = (top + bottom) * 0.5f;
                        canvas.drawLine(left + radius, centerY, right - radius, centerY, paint);
                    }
                }
            }
        };
        list.addItemDecoration(decoration);
        list.addOnAttachStateChangeListener(new OnAttachStateChangeListener() {
            private ValueAnimator animator;
            @Override
            public void onViewAttachedToWindow(View view) {
                if (!AureliaPerformance.shouldAnimateShimmer(view.getContext())) return;
                animator = ValueAnimator.ofInt(0x22, AureliaPerformance.shimmerAlphaMax());
                animator.setDuration(4600L);
                animator.setRepeatMode(ValueAnimator.REVERSE);
                animator.setRepeatCount(ValueAnimator.INFINITE);
                animator.setInterpolator(new AccelerateDecelerateInterpolator());
                animator.addUpdateListener(value -> {
                    paint.setColor(AureliaPerformance.shimmerStrokeColor((Integer) value.getAnimatedValue()));
                    view.invalidate();
                });
                animator.start();
            }
            @Override
            public void onViewDetachedFromWindow(View view) {
                if (animator != null) { animator.cancel(); animator = null; }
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
        shape.setStroke(Math.max(1, Math.round(scale)), AureliaStyle.CONTROL_STROKE);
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
                    shape.setStroke(Math.max(1, Math.round(scale)), AureliaStyle.CONTROL_STROKE);
                }
            }
        });
    }

    /** Keep every composer action on the same 44dp circular hit target. */
    public static void sizeControl(View control, int sizeDp) {
        if (control == null) return;
        int size = AndroidUtilities.dp(sizeDp);
        control.setMinimumWidth(size);
        control.setMinimumHeight(size);
        ViewGroup.LayoutParams params = control.getLayoutParams();
        if (params == null) {
            // The view can be styled before addView assigns LayoutParams. Wait once for attachment;
            // never repost recursively while an unattached view has no parent.
            control.addOnAttachStateChangeListener(new OnAttachStateChangeListener() {
                @Override
                public void onViewAttachedToWindow(View view) {
                    view.removeOnAttachStateChangeListener(this);
                    ViewGroup.LayoutParams attachedParams = view.getLayoutParams();
                    if (attachedParams == null) return;
                    attachedParams.width = size;
                    attachedParams.height = size;
                    view.setLayoutParams(attachedParams);
                }

                @Override
                public void onViewDetachedFromWindow(View view) {
                    // No work until the view is attached to its parent.
                }
            });
            return;
        }
        if (params.width != size || params.height != size) {
            params.width = size;
            params.height = size;
            control.setLayoutParams(params);
        }
    }

}
