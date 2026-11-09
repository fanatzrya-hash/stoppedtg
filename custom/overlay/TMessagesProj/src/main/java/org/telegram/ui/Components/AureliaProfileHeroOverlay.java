package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;

/** Monochrome vignette and graphite fade for the Aurelia profile hero. */
public final class AureliaProfileHeroOverlay extends View {
    private final Paint dimPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint gradientPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint vignettePaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    public AureliaProfileHeroOverlay(Context context) {
        super(context);
        setClickable(false);
        setFocusable(false);
        setWillNotDraw(false);
    }

    public static int heightForWidth(int width) {
        int target = Math.round(AndroidUtilities.displaySize.y * 0.35f);
        target = Math.max(AndroidUtilities.dp(240), Math.min(AndroidUtilities.dp(360), target));
        return Math.max(AndroidUtilities.dp(220), Math.min(width, target));
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = MeasureSpec.getSize(widthMeasureSpec);
        setMeasuredDimension(width, heightForWidth(width));
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= 0 || height <= 0) return;

        dimPaint.setShader(null);
        dimPaint.setColor(0x35000000);
        canvas.drawRect(0, 0, width, height, dimPaint);

        gradientPaint.setShader(new LinearGradient(
                0f, 0f, 0f, height,
                new int[]{0x18000000, 0x44000000, AureliaStyle.BOTTOM_SURFACE},
                new float[]{0f, 0.58f, 1f},
                Shader.TileMode.CLAMP
        ));
        canvas.drawRect(0, 0, width, height, gradientPaint);
        gradientPaint.setShader(null);

        float radius = Math.max(width, height) * 0.78f;
        vignettePaint.setShader(new RadialGradient(
                width * 0.5f, height * 0.42f, radius,
                new int[]{0x00000000, 0x26000000, 0x99000000},
                new float[]{0f, 0.68f, 1f},
                Shader.TileMode.CLAMP
        ));
        canvas.drawRect(0, 0, width, height, vignettePaint);
        vignettePaint.setShader(null);
    }
}
