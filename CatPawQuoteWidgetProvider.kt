package com.purrfect.theme.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.purrfect.theme.R
import com.purrfect.theme.ui.MainActivity

class CatPawQuoteWidgetProvider : AppWidgetProvider() {

    private val quotes = listOf(
        "Have a purrfect day",
        "Stay cozy & soft",
        "Tiny paws, big joy",
        "Slow blinks only"
    )

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val openIntent = Intent(context, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            context, 1, openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        for ((index, widgetId) in appWidgetIds.withIndex()) {
            val views = RemoteViews(context.packageName, R.layout.widget_cat_paw_deco)
            views.setTextViewText(R.id.tvPawWidgetQuote, quotes[index % quotes.size])
            views.setOnClickPendingIntent(R.id.widgetPawRoot, pendingIntent)
            appWidgetManager.updateAppWidget(widgetId, views)
        }
    }
}
