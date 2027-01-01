package com.purrfect.theme.utils

import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.widget.Toast

object LauncherGuideHelper {

    fun openHomeSettings(context: Context) {
        safeStart(context, Intent(Settings.ACTION_HOME_SETTINGS))
    }

    fun openIconPackSettings(context: Context) {
        if (!tryStart(context, Intent(Settings.ACTION_HOME_SETTINGS))) {
            safeStart(context, Intent(Settings.ACTION_SETTINGS))
        }
    }

    fun openDisplaySettings(context: Context) {
        safeStart(context, Intent(Settings.ACTION_DISPLAY_SETTINGS))
    }

    fun openLockScreenSettings(context: Context) {
        safeStart(context, Intent(Settings.ACTION_SECURITY_SETTINGS))
    }

    private fun safeStart(context: Context, intent: Intent) {
        if (!tryStart(context, intent)) {
            Toast.makeText(
                context,
                "Please open your device Settings app manually.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun tryStart(context: Context, intent: Intent): Boolean {
        return try {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            false
        }
    }
}
