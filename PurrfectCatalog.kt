package com.purrfect.theme.data

import com.purrfect.theme.R

object PurrfectCatalog {

    val photoWallpapers = listOf(
        CatWallpaper(
            id = "cloud_kitten",
            name = "Cloud Kitten",
            roleLabel = "Internet Photo",
            drawableRes = R.drawable.cat_photo_cloud_kitten
        ),
        CatWallpaper(
            id = "kitten_trio",
            name = "Kitten Trio",
            roleLabel = "Internet Photo",
            drawableRes = R.drawable.cat_photo_kitten_trio
        ),
        CatWallpaper(
            id = "bronze_kitten",
            name = "Bronze Kitten",
            roleLabel = "Internet Photo",
            drawableRes = R.drawable.cat_photo_bronze_kitten
        ),
        CatWallpaper(
            id = "white_gray_kitten",
            name = "White & Gray Kitten",
            roleLabel = "Internet Photo",
            drawableRes = R.drawable.cat_photo_white_gray_kitten
        )
    )

    val wallpapers = listOf(
        CatWallpaper(
            id = "cream_dream",
            name = "Cream Dream",
            roleLabel = "Home Screen",
            drawableRes = R.drawable.wp_cream_kittens
        ),
        CatWallpaper(
            id = "milk_cloud",
            name = "Milk Cloud",
            roleLabel = "Lock Screen",
            drawableRes = R.drawable.wp_milk_cloud
        ),
        CatWallpaper(
            id = "pastel_blush",
            name = "Pastel Blush",
            roleLabel = "Whiskers Edition",
            drawableRes = R.drawable.wp_pastel_blush
        ),
        CatWallpaper(
            id = "mocha_cozy",
            name = "Mocha Cozy",
            roleLabel = "Paw Trail Edition",
            drawableRes = R.drawable.wp_mocha_paws
        )
    )

    val icons = listOf(
        CatIconItem("Phone", "com.google.android.dialer", R.drawable.icon_phone),
        CatIconItem("Messages", "com.google.android.apps.messaging", R.drawable.icon_messages),
        CatIconItem("Camera", "com.google.android.GoogleCamera", R.drawable.icon_camera),
        CatIconItem("Gallery", "com.google.android.apps.photos", R.drawable.icon_gallery),
        CatIconItem("Settings", "com.android.settings", R.drawable.icon_settings),
        CatIconItem("Chrome", "com.android.chrome", R.drawable.icon_chrome),
        CatIconItem("YouTube", "com.google.android.youtube", R.drawable.icon_youtube),
        CatIconItem("Instagram", "com.instagram.android", R.drawable.icon_instagram),
        CatIconItem("WhatsApp", "com.whatsapp", R.drawable.icon_whatsapp),
        CatIconItem("Spotify", "com.spotify.music", R.drawable.icon_spotify),
        CatIconItem("Play Store", "com.android.vending", R.drawable.icon_play_store),
        CatIconItem("Google", "com.google.android.googlequicksearchbox", R.drawable.icon_chrome),
        CatIconItem("Gmail", "com.google.android.gm", R.drawable.icon_messages),
        CatIconItem("Telegram", "org.telegram.messenger", R.drawable.icon_messages),
        CatIconItem("Clock", "com.android.deskclock", R.drawable.ic_cat_mascot_welcome),
        CatIconItem("Calculator", "com.android.calculator2", R.drawable.ic_cat_mascot_welcome),
        CatIconItem("Browser", "com.android.browser", R.drawable.icon_chrome),
        CatIconItem("Facebook", "com.facebook.katana", R.drawable.ic_cat_mascot_welcome),
        CatIconItem("Maps", "com.google.android.apps.maps", R.drawable.ic_cat_mascot_welcome),
        CatIconItem("Contacts", "com.android.contacts", R.drawable.icon_phone),
        CatIconItem("Calendar", "com.android.calendar", R.drawable.ic_cat_mascot_welcome),
        CatIconItem("Reddit", "com.reddit.frontpage", R.drawable.ic_cat_mascot_welcome),
        CatIconItem("LinkedIn", "com.linkedin.android", R.drawable.ic_cat_mascot_welcome),
        CatIconItem("TikTok", "com.zhiliaoapp.musically", R.drawable.ic_cat_mascot_welcome)
    )

    val setupSteps = listOf(
        SetupStep(
            number = 1,
            title = "Apply Custom Icon Pack",
            description = "Choose Nova, Lawnchair, or Smart Launcher and select PURRFECT under Icon Style. Supported apps will use the cat design.",
            actionLabel = "Launchers",
            actionType = SetupActionType.HOME_SETTINGS
        ),
        SetupStep(
            number = 2,
            title = "Add Cat Widgets & Folders",
            description = "Long-press your home screen → Widgets → PURRFECT to place Clock, Paw Deco, and Folder cards.",
            actionLabel = "Guide",
            actionType = SetupActionType.WIDGET_TIP
        ),
        SetupStep(
            number = 3,
            title = "Match Display & Soft Tones",
            description = "Fine-tune brightness, dark/light mode, and screen style to match cream & blush tones.",
            actionLabel = "Display",
            actionType = SetupActionType.DISPLAY_SETTINGS
        ),
        SetupStep(
            number = 4,
            title = "Lock Screen Preferences",
            description = "Adjust supported Android lock-screen clock styles and notifications for a serene look.",
            actionLabel = "Lock",
            actionType = SetupActionType.LOCK_SECURITY_SETTINGS
        )
    )
}
