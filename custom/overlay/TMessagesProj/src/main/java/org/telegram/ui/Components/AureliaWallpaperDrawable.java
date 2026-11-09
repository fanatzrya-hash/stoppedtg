package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

/** Low-contrast embossed concentric rings: Aurelia's quiet, nocturnal chat texture. */
public final class AureliaWallpaperDrawable {
    private static final Paint SHADOW_PAINT = new Paint(Paint.ANTI_ALIAS_FLAG);
    private static final Paint HIGHLIGHT_PAINT = new Paint(Paint.ANTI_ALIAS_FLAG);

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
