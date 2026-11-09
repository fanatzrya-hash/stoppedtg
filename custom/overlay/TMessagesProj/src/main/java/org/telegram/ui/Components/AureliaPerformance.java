package org.telegram.ui.Components;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.PowerManager;

import org.telegram.messenger.ApplicationLoader;

/** Central performance policy for Aurelia visual effects. */
public final class AureliaPerformance {
    private AureliaPerformance() {}

    private static SharedPreferences preferences() {
        Context app = ApplicationLoader.applicationContext;
        return app == null ? null : app.getSharedPreferences("aurelia_ui", Context.MODE_PRIVATE);
    }

    public static boolean shouldUseBlur(Context context) {
        if (context == null || Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return false;
        SharedPreferences prefs = preferences();
        if (prefs != null && prefs.getBoolean("force_graphite", false)) return false;
        try {
            ActivityManager manager =
                (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
            if (manager != null && manager.isLowRamDevice()) return false;
        } catch (Throwable ignored) {
            return false;
        }
        try {
            PowerManager power =
                (PowerManager) context.getSystemService(Context.POWER_SERVICE);
            if (power != null && power.isPowerSaveMode()) return false;
        } catch (Throwable ignored) {
            return false;
        }
        return true;
    }

    public static boolean shouldAnimateShimmer(Context context) {
        SharedPreferences prefs = preferences();
        if (prefs != null && (!prefs.getBoolean("shimmer_enabled", true)
                || prefs.getBoolean("reduce_motion", false))) return false;
        return shouldUseBlur(context);
    }

    public static boolean isReducedMotion(Context context) {
        SharedPreferences prefs = preferences();
        return prefs != null && prefs.getBoolean("reduce_motion", false);
    }

    public static boolean experimentalEffectsEnabled() {
        SharedPreferences prefs = preferences();
        return prefs != null && prefs.getBoolean("experimental_effects", false);
    }

    /** Opaque graphite fallback remains readable without RenderEffect or backdrop blur. */
    public static int surfaceColor(Context context) {
        return 0xFF1C1C1E;
    }
}
