package com.example.myapplication

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class WidgetConfigActivity : ComponentActivity() {

    private var appWidgetId = AppWidgetManager.INVALID_APPWIDGET_ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Получаем ID виджета из интента
        appWidgetId = intent?.extras?.getInt(
            AppWidgetManager.EXTRA_APPWIDGET_ID,
            AppWidgetManager.INVALID_APPWIDGET_ID
        ) ?: AppWidgetManager.INVALID_APPWIDGET_ID

        // Если ID невалидный, завершаем активность
        if (appWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID) {
            finish()
            return
        }

        setContent {
            WidgetConfigScreen(
                onConfigComplete = { frequency ->
                    saveWidgetConfig(frequency)
                }
            )
        }
    }

    private fun saveWidgetConfig(frequency: Long) {
        val context = this
        lifecycleScope.launch(Dispatchers.IO) {
            GlanceAppWidgetManager(context)
                .getGlanceIds(HelloWidget::class.java)
                .forEach {
                    updateAppWidgetState(context, it) { prefs ->
                        prefs[widgetSettingsValueKey] = frequency
                    }

                    HelloWidget().update(context, it)
                }
        }
        // Возвращаем результат
        val resultValue = Intent().apply {
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
        }
        setResult(Activity.RESULT_OK, resultValue)
        finish()
    }
}

@Composable
fun WidgetConfigScreen(
    onConfigComplete: (Long) -> Unit
) {
    var selectedFrequency by remember { mutableStateOf(150L) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Spacer(modifier = Modifier.height(48.dp))

                Text(
                    text = "Настройка виджета",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 24.sp
                )

                Text(
                    text = "Выберите частоту обновления анимации:",
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Опции частоты обновления
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FrequencyOption(
                        frequency = 50L,
                        label = "50 мс - Очень быстро",
                        selected = selectedFrequency == 50L,
                        onSelect = { selectedFrequency = 50L }
                    )

                    FrequencyOption(
                        frequency = 100L,
                        label = "100 мс - Быстро",
                        selected = selectedFrequency == 100L,
                        onSelect = { selectedFrequency = 100L }
                    )

                    FrequencyOption(
                        frequency = 200L,
                        label = "200 мс - Медленно",
                        selected = selectedFrequency == 200L,
                        onSelect = { selectedFrequency = 200L }
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Кнопка сохранения
                Button(
                    onClick = { onConfigComplete(selectedFrequency) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Text(
                        text = "Сохранить настройки",
                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun FrequencyOption(
    frequency: Long,
    label: String,
    selected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.surface
        ),
        onClick = onSelect
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = selected,
                onClick = onSelect
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 16.sp
            )
        }
    }
}