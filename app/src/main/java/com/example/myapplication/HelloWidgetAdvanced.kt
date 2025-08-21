package com.example.myapplication

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import android.content.Intent
import android.app.PendingIntent
import android.content.ComponentName

/**
 * Улучшенная версия виджета с дополнительной функциональностью
 */
class HelloWidgetAdvanced : AppWidgetProvider() {

    companion object {
        const val ACTION_WIDGET_CLICK = "com.example.myapplication.ACTION_WIDGET_CLICK"
    }

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        // Обновляем каждый экземпляр виджета
        for (appWidgetId in appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId)
        }
    }

    private fun updateAppWidget(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetId: Int
    ) {
        // Создаем RemoteViews для виджета
        val views = RemoteViews(context.packageName, R.layout.widget_layout_advanced)
        
        // Создаем PendingIntent для обработки нажатий
        val intent = Intent(context, HelloWidgetAdvanced::class.java)
        intent.action = ACTION_WIDGET_CLICK
        intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
        
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            appWidgetId,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        // Устанавливаем PendingIntent для всего виджета
        views.setOnClickPendingIntent(R.id.widget_text, pendingIntent)
        
        // Обновляем виджет
        appWidgetManager.updateAppWidget(appWidgetId, views)
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        
        when (intent.action) {
            ACTION_WIDGET_CLICK -> {
                // Обработка нажатия на виджет
                val appWidgetId = intent.getIntExtra(
                    AppWidgetManager.EXTRA_APPWIDGET_ID,
                    AppWidgetManager.INVALID_APPWIDGET_ID
                )
                
                if (appWidgetId != AppWidgetManager.INVALID_APPWIDGET_ID) {
                    // Можно добавить логику для изменения текста или других действий
                    val appWidgetManager = AppWidgetManager.getInstance(context)
                    updateAppWidget(context, appWidgetManager, appWidgetId)
                }
            }
            AppWidgetManager.ACTION_APPWIDGET_UPDATE -> {
                // Обработка обновления виджета
            }
        }
    }
} 