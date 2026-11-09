package org.telegram.ui.Components;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.PowerManager;

/**
 * Central performance policy for Aurelia visual effects.
 *
 * Blur is an enhancement, never a requirement: older Android versions,
 * low-RAM devices and battery-saver mode use opaque graphite surfaces.
 */
public final class AureliaPerformance {
    private AureliaPerformance() {}

    public static boolean shouldUseBlur(Context context) {
        if (context == null || Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
            return false;
        }
        try {
            ActivityManager activityManager =
                (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
            if (activityManager != null && activityManager.isLowRamDevice()) {
                return false;
            }
        } catch (Throwable ignored) {
            return false;
        }
        try {
            PowerManager powerManager =
                (PowerManager) context.getSystemService(Context.POWER_SERVICE);
            if (powerManager != null && powerManager.isPowerSaveMode()) {
                return false;
            }
        } catch (Throwable ignored) {
            return false;
        }
        return true;
    }

    /** Graphite fallback is deliberately opaque and independent of RenderEffect. */
    public static int surfaceColor(Context context) {
        return 0xFF1C1C1E;
    }
}
