package com.purrfect.theme.data

import androidx.annotation.DrawableRes

data class CatWallpaper(
    val id: String,
    val name: String,
    val roleLabel: String,
    @DrawableRes val drawableRes: Int
)

data class CatIconItem(
    val appName: String,
    val packageHint: String,
    @DrawableRes val drawableRes: Int
)

data class SetupStep(
    val number: Int,
    val title: String,
    val description: String,
    val actionLabel: String,
    val actionType: SetupActionType
)

enum class SetupActionType {
    HOME_SETTINGS,
    DISPLAY_SETTINGS,
    LOCK_SECURITY_SETTINGS,
    WIDGET_TIP
}
