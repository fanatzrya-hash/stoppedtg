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
        if (prefs != null && !prefs.getBoolean("shimmer_enabled", true)) return false;
        if (isReducedMotion(context)) return false;
        // Graphite mode disables backdrop blur, not the shimmer itself.
        // Keep motion available on older Android versions, but respect low-RAM
        // devices and system battery saver to avoid unnecessary frame work.
        if (context == null) return false;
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

    public static boolean isReducedMotion(Context context) {
        SharedPreferences prefs = preferences();
        if (prefs != null && prefs.getBoolean("reduce_motion", false)) return true;
        // Respect Android's system-wide "remove/disable animations" setting as well.
        // ValueAnimator.areAnimatorsEnabled() is available from API 26; older versions
        // keep the explicit Aurelia preference as the deterministic fallback.
        if (context != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            try {
                return !android.animation.ValueAnimator.areAnimatorsEnabled();
            } catch (Throwable ignored) {
                return false;
            }
        }
        return false;
    }

    public static boolean experimentalEffectsEnabled() {
        SharedPreferences prefs = preferences();
        return prefs != null && prefs.getBoolean("experimental_effects", false);
    }

    /** 0 = pearl, 1 = ice silver-blue, 2 = champagne. */
    public static int shimmerStrokeColor(int alpha) {
        SharedPreferences prefs = preferences();
        int profile = prefs == null ? 0 : prefs.getInt("shimmer_profile", 0);
        int red = 255, green = 255, blue = 255;
        if (profile == 1) {
            // Neutral moon-silver: no blue cast in the monochrome palette.
            red = 218; green = 218; blue = 218;
        } else if (profile == 2) {
            red = 242; green = 230; blue = 216;
        }
        return android.graphics.Color.argb(alpha, red, green, blue);
    }

    public static int shimmerAlphaMax() {
        SharedPreferences prefs = preferences();
        int profile = prefs == null ? 0 : prefs.getInt("shimmer_profile", 0);
        int alpha = profile == 1 ? 0x62 : profile == 2 ? 0x58 : 0x50;
        int strength = prefs == null ? 1 : prefs.getInt("effect_strength", 1);
        alpha = strength == 0 ? Math.max(0x24, alpha - 0x20)
                : strength == 2 ? Math.min(0x78, alpha + 0x18) : alpha;
        return Math.min(0x90, alpha + (experimentalEffectsEnabled() ? 0x18 : 0));
    }

    /** Opaque graphite fallback remains readable without RenderEffect or backdrop blur. */
    public static int surfaceColor(Context context) {
        return 0xFF1C1C1E;
    }
}
