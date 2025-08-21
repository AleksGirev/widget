package com.example.myapplication

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import android.content.Intent

/**
 * Виджет для отображения приветственного сообщения
 */
class HelloWidget : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        // Обновляем каждый экземпляр виджета
        for (appWidgetId in appWidgetIds) {
            // Создаем RemoteViews для виджета
            val views = RemoteViews(context.packageName, R.layout.widget_layout)

            // Устанавливаем текст (хотя он уже установлен в layout)
            views.setTextViewText(R.id.widget_text, "Привет, E-code!")

            // Обновляем виджет
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        
        // Обработка нажатий на виджет (если понадобится в будущем)
        when (intent.action) {
            AppWidgetManager.ACTION_APPWIDGET_UPDATE -> {
                // Обработка обновления виджета
            }
        }
    }
}