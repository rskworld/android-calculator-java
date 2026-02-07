package com.rskworld.calculator;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;

/**
 * Central app preferences: theme, haptic, decimal places, history limit, angle mode.
 */
public final class AppPreferences {
    private static final String PREFS_NAME = "CalculatorSettings";
    private static SharedPreferences prefs;

    public static final String KEY_THEME = "theme";           // "light" | "dark" | "system"
    public static final String KEY_HAPTIC = "haptic";         // boolean
    public static final String KEY_DECIMAL_PLACES = "decimal_places"; // 2-10
    public static final String KEY_HISTORY_LIMIT = "history_limit";   // 20-100
    public static final String KEY_ANGLE_MODE_DEGREE = "angle_mode_degree"; // true = DEG

    public static final String THEME_LIGHT = "light";
    public static final String THEME_DARK = "dark";
    public static final String THEME_SYSTEM = "system";

    public static void init(Context context) {
        if (prefs == null) {
            prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        }
    }

    public static SharedPreferences get() {
        return prefs;
    }

    public static String getTheme() {
        if (prefs == null) return THEME_SYSTEM;
        return prefs.getString(KEY_THEME, THEME_SYSTEM);
    }

    public static void setTheme(String theme) {
        prefs.edit().putString(KEY_THEME, theme).apply();
        applyTheme(theme);
    }

    public static void applyTheme(Context context) {
        init(context);
        applyTheme(getTheme());
    }

    private static void applyTheme(String theme) {
        switch (theme) {
            case THEME_LIGHT:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                break;
            case THEME_DARK:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                break;
            default:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                break;
        }
    }

    public static boolean isHapticEnabled() {
        if (prefs == null) return true;
        return prefs.getBoolean(KEY_HAPTIC, true);
    }

    public static void setHapticEnabled(boolean enabled) {
        prefs.edit().putBoolean(KEY_HAPTIC, enabled).apply();
    }

    public static int getDecimalPlaces() {
        if (prefs == null) return 6;
        int v = prefs.getInt(KEY_DECIMAL_PLACES, 6);
        if (v < 2 || v > 10) v = 6;
        return v;
    }

    public static void setDecimalPlaces(int places) {
        prefs.edit().putInt(KEY_DECIMAL_PLACES, Math.max(2, Math.min(10, places))).apply();
    }

    public static int getHistoryLimit() {
        if (prefs == null) return 50;
        int v = prefs.getInt(KEY_HISTORY_LIMIT, 50);
        if (v < 20 || v > 100) v = 50;
        return v;
    }

    public static void setHistoryLimit(int limit) {
        prefs.edit().putInt(KEY_HISTORY_LIMIT, Math.max(20, Math.min(100, limit))).apply();
    }

    public static boolean isAngleModeDegree() {
        if (prefs == null) return true;
        return prefs.getBoolean(KEY_ANGLE_MODE_DEGREE, true);
    }

    public static void setAngleModeDegree(boolean degree) {
        prefs.edit().putBoolean(KEY_ANGLE_MODE_DEGREE, degree).apply();
    }
}
