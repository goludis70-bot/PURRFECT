package com.purrfect.theme.utils

import android.content.Context

class ThemePreferencesManager(context: Context) {
    private val prefs = context.getSharedPreferences("purrfect_prefs", Context.MODE_PRIVATE)

    var activeHomeWallpaperId: String
        get() = prefs.getString("home_wp", "cream_dream") ?: "cream_dream"
        set(value) = prefs.edit().putString("home_wp", value).apply()

    var activeLockWallpaperId: String
        get() = prefs.getString("lock_wp", "milk_cloud") ?: "milk_cloud"
        set(value) = prefs.edit().putString("lock_wp", value).apply()

    var isThemeApplied: Boolean
        get() = prefs.getBoolean("theme_applied", false)
        set(value) = prefs.edit().putBoolean("theme_applied", value).apply()

    fun reset() {
        prefs.edit().clear().apply()
    }
}
