package com.example.navigation_and_menus.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatDelegate;

public class ThemeUtils {
    public static final String PREFS_NAME = "app_settings";
    public static final String KEY_THEME_MODE = "theme_mode"; // 0: System, 1: Light, 2: Dark
    public static final String KEY_FONT_SIZE = "font_size"; // 0: Small (0.85f), 1: Medium (1.0f), 2: Large (1.15f)
    public static final String KEY_VIEW_MODE = "view_mode"; // 0: List, 1: Grid
    public static final String KEY_SORT_ORDER = "sort_order"; // "title_asc", "title_desc", "year_asc", "year_desc"

    public static void applyTheme(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        int themeMode = prefs.getInt(KEY_THEME_MODE, 0);

        switch (themeMode) {
            case 1:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                break;
            case 2:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                break;
            default:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
                break;
        }
    }

    public static void applyFontSize(Activity activity) {
        SharedPreferences prefs = activity.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        int fontSizeIndex = prefs.getInt(KEY_FONT_SIZE, 1);
        float scale = 1.0f;
        if (fontSizeIndex == 0) {
            scale = 0.85f;
        } else if (fontSizeIndex == 2) {
            scale = 1.15f;
        }

        Resources resources = activity.getResources();
        Configuration configuration = resources.getConfiguration();
        if (configuration.fontScale != scale) {
            configuration.fontScale = scale;
            activity.createConfigurationContext(configuration);
        }
    }

    public static int getThemeMode(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).getInt(KEY_THEME_MODE, 0);
    }

    public static void setThemeMode(Context context, int mode) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit().putInt(KEY_THEME_MODE, mode).apply();
        applyTheme(context);
    }

    public static int getFontSize(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).getInt(KEY_FONT_SIZE, 1);
    }

    public static void setFontSize(Context context, int fontSizeIndex) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit().putInt(KEY_FONT_SIZE, fontSizeIndex).apply();
    }

    public static boolean isGridView(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).getInt(KEY_VIEW_MODE, 0) == 1;
    }

    public static void setGridView(Context context, boolean isGrid) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit().putInt(KEY_VIEW_MODE, isGrid ? 1 : 0).apply();
    }

    public static String getSortOrder(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).getString(KEY_SORT_ORDER, "title_asc");
    }

    public static void setSortOrder(Context context, String sortOrder) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit().putString(KEY_SORT_ORDER, sortOrder).apply();
    }
}
