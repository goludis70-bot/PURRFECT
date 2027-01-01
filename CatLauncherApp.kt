package com.purrfect.theme.data

import android.graphics.drawable.Drawable

data class CatLauncherApp(
    val label: String,
    val packageName: String,
    val activityName: String,
    val iconRes: Int,
    val icon: Drawable? = null
)
