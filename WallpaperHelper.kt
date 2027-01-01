package com.purrfect.theme.utils

import android.app.WallpaperManager
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Build
import androidx.annotation.DrawableRes
import androidx.core.content.ContextCompat

object WallpaperHelper {

    fun renderToBitmap(
        context: Context,
        @DrawableRes drawableRes: Int,
        widthPx: Int = 1080,
        heightPx: Int = 2160
    ): Bitmap? {
        val drawable = ContextCompat.getDrawable(context, drawableRes) ?: return null
        val bitmap = Bitmap.createBitmap(widthPx, heightPx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val drawableWidth = drawable.intrinsicWidth.coerceAtLeast(1)
        val drawableHeight = drawable.intrinsicHeight.coerceAtLeast(1)
        val scale = maxOf(
            widthPx.toFloat() / drawableWidth,
            heightPx.toFloat() / drawableHeight
        )
        val scaledWidth = (drawableWidth * scale).toInt().coerceAtLeast(widthPx)
        val scaledHeight = (drawableHeight * scale).toInt().coerceAtLeast(heightPx)
        val left = (widthPx - scaledWidth) / 2
        val top = (heightPx - scaledHeight) / 2
        drawable.setBounds(left, top, left + scaledWidth, top + scaledHeight)
        drawable.draw(canvas)
        return bitmap
    }

    fun applyWallpaper(
        context: Context,
        @DrawableRes drawableRes: Int,
        applyHome: Boolean,
        applyLock: Boolean
    ): Boolean {
        val wallpaperManager = WallpaperManager.getInstance(context)
        val metrics = context.resources.displayMetrics
        val targetW = metrics.widthPixels.coerceAtLeast(1080)
        val targetH = metrics.heightPixels.coerceAtLeast(1920)
        val bitmap = renderToBitmap(context, drawableRes, targetW, targetH) ?: return false

        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                var flags = 0
                if (applyHome) flags = flags or WallpaperManager.FLAG_SYSTEM
                if (applyLock) flags = flags or WallpaperManager.FLAG_LOCK
                wallpaperManager.setBitmap(bitmap, null, true, flags)
            } else {
                wallpaperManager.setBitmap(bitmap)
            }
            true
        } catch (_: Exception) {
            false
        } finally {
            if (!bitmap.isRecycled) bitmap.recycle()
        }
    }

    fun restoreDefaultWallpapers(context: Context): Boolean {
        val wallpaperManager = WallpaperManager.getInstance(context)
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                wallpaperManager.clear(WallpaperManager.FLAG_SYSTEM)
                wallpaperManager.clear(WallpaperManager.FLAG_LOCK)
            } else {
                wallpaperManager.clear()
            }
            true
        } catch (_: Exception) {
            false
        }
    }
}
