package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Path;
import android.content.Context;

import org.telegram.messenger.ApplicationLoader;

/** Low-contrast embossed concentric rings: Aurelia's quiet, nocturnal chat texture. */
public final class AureliaWallpaperDrawable {
    private static final Paint SHADOW_PAINT = new Paint(Paint.ANTI_ALIAS_FLAG);
    private static final Paint HIGHLIGHT_PAINT = new Paint(Paint.ANTI_ALIAS_FLAG);
    private static final Paint TOP_FADE_PAINT = new Paint(Paint.ANTI_ALIAS_FLAG);
    private static final Paint EYE_PAINT = new Paint(Paint.ANTI_ALIAS_FLAG);
    private static final Paint BLOOD_PAINT = new Paint(Paint.ANTI_ALIAS_FLAG);

    private AureliaWallpaperDrawable() {}

    public static void draw(Canvas canvas, int width, int height, float density) {
        if (canvas == null || width <= 0 || height <= 0) return;
        canvas.drawColor(AureliaStyle.BACKGROUND);
        SHADOW_PAINT.setStyle(Paint.Style.STROKE);
        HIGHLIGHT_PAINT.setStyle(Paint.Style.STROKE);
        SHADOW_PAINT.setStrokeWidth(Math.max(1f, density));
        HIGHLIGHT_PAINT.setStrokeWidth(Math.max(1f, density));

        final float spacing = 27f * density;
        final float firstX = -width * 0.10f;
        final float firstY = height * 0.27f;
        final float firstBase = width * 0.16f;
        drawRingSet(canvas, firstX, firstY, firstBase, spacing, density);

        final float secondX = width * 1.08f;
        final float secondY = height * 0.72f;
        final float secondBase = width * 0.22f;
        drawRingSet(canvas, secondX, secondY, secondBase, spacing, density);
        drawNocturneEye(canvas, width, height, density);

        final float fadeHeight = 120f * density;
        TOP_FADE_PAINT.setShader(new LinearGradient(
                0f, 0f, 0f, fadeHeight,
                Color.BLACK, Color.TRANSPARENT, Shader.TileMode.CLAMP
        ));
        canvas.drawRect(0f, 0f, width, Math.min(height, fadeHeight), TOP_FADE_PAINT);
        TOP_FADE_PAINT.setShader(null);
    }

    private static void drawNocturneEye(Canvas canvas, int width, int height, float density) {
        Context context = ApplicationLoader.applicationContext;
        if (context == null || !context.getSharedPreferences("aurelia_ui", Context.MODE_PRIVATE)
                .getBoolean("blood_eye", false)) return;
        float cx = width * 0.52f;
        float cy = height * 0.53f;
        float rx = width * 0.19f;
        float ry = 22f * density;
        Path eye = new Path();
        eye.moveTo(cx - rx, cy);
        eye.cubicTo(cx - rx * 0.42f, cy - ry * 1.55f, cx + rx * 0.42f, cy - ry * 1.55f, cx + rx, cy);
        eye.cubicTo(cx + rx * 0.42f, cy + ry * 1.55f, cx - rx * 0.42f, cy + ry * 1.55f, cx - rx, cy);
        EYE_PAINT.setStyle(Paint.Style.STROKE);
        EYE_PAINT.setStrokeWidth(Math.max(1f, density * 1.15f));
        EYE_PAINT.setColor(Color.argb(42, 235, 235, 235));
        canvas.drawPath(eye, EYE_PAINT);
        EYE_PAINT.setStyle(Paint.Style.FILL);
        EYE_PAINT.setColor(Color.argb(28, 230, 230, 230));
        canvas.drawCircle(cx, cy, 7f * density, EYE_PAINT);
        BLOOD_PAINT.setStyle(Paint.Style.STROKE);
        BLOOD_PAINT.setStrokeCap(Paint.Cap.ROUND);
        BLOOD_PAINT.setStrokeWidth(1.4f * density);
        BLOOD_PAINT.setColor(Color.argb(58, 112, 12, 20));
        canvas.drawLine(cx + rx * 0.66f, cy + 5f * density, cx + rx * 0.58f,
                cy + 24f * density, BLOOD_PAINT);
        BLOOD_PAINT.setStyle(Paint.Style.FILL);
        BLOOD_PAINT.setColor(Color.argb(36, 112, 12, 20));
        canvas.drawCircle(cx + rx * 0.58f, cy + 24f * density, 2f * density, BLOOD_PAINT);
    }

    private static void drawRingSet(Canvas canvas, float cx, float cy, float base,
                                    float spacing, float density) {
        for (int i = 0; i < 7; i++) {
            float radius = base + spacing * i;
            int alpha = 5 + i * 2;
            SHADOW_PAINT.setColor(Color.argb(16, 0, 0, 0));
            canvas.drawCircle(cx, cy + density, radius, SHADOW_PAINT);
            HIGHLIGHT_PAINT.setColor(Color.argb(alpha, 255, 255, 255));
            canvas.drawCircle(cx, cy, radius, HIGHLIGHT_PAINT);
        }
    }
}
