package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

/** Minimal monochrome concentric-ring wallpaper for Aurelia chats. */
public final class AureliaWallpaperDrawable {
    private static final Paint RING_PAINT = new Paint(Paint.ANTI_ALIAS_FLAG);

    private AureliaWallpaperDrawable() {}

    public static void draw(Canvas canvas, int width, int height, float density) {
        if (canvas == null || width <= 0 || height <= 0) return;
        canvas.drawColor(AureliaStyle.BACKGROUND);
        RING_PAINT.setStyle(Paint.Style.STROKE);
        RING_PAINT.setStrokeWidth(Math.max(1f, density));
        RING_PAINT.setColor(Color.argb(10, 255, 255, 255));

        final float spacing = 27f * density;
        final float firstX = -width * 0.10f;
        final float firstY = height * 0.27f;
        final float firstBase = width * 0.16f;
        for (int i = 0; i < 7; i++) {
            canvas.drawCircle(firstX, firstY, firstBase + spacing * i, RING_PAINT);
        }

        final float secondX = width * 1.08f;
        final float secondY = height * 0.72f;
        final float secondBase = width * 0.22f;
        for (int i = 0; i < 7; i++) {
            canvas.drawCircle(secondX, secondY, secondBase + spacing * i, RING_PAINT);
        }
    }
}
