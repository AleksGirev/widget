package com.example.myapplication

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.background
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HelloWidget : GlanceAppWidget() {

    private val coroutineScope = CoroutineScope(Dispatchers.IO)
    private var updateJob: Job? = null

    companion object {
        private val SMALL = DpSize(100.dp, 100.dp)
        private val MEDIUM = DpSize(150.dp, 150.dp)
        private val BIG = DpSize(250.dp, 250.dp)
    }

    override val sizeMode = SizeMode.Responsive(
        setOf(SMALL, MEDIUM, BIG)
    )

    private fun updateAnimation(frequency: Long, context: Context, id: GlanceId) {
        updateJob?.cancel()
        updateJob = coroutineScope.launch {
            while (true) {
                delay(frequency) // Медленнее для предотвращения мерцания
                updateAppWidgetState(context, id) { prefs ->
                    val state = prefs[widgetAnimationStateValueKey] ?: 0
                    val currentState = (state + 1) % 60 // Много состояний для плавности
                    prefs[widgetAnimationStateValueKey] = currentState
                }
                this@HelloWidget.update(context, id)
            }
        }
    }

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            GlanceTheme {
                val preferences = currentState<Preferences>()
                val animationFrequency = preferences[widgetSettingsValueKey] ?: 150L
                updateAnimation(animationFrequency, context, id)
                val animationState = preferences[widgetAnimationStateValueKey] ?: 0

                // Базовые цвета для интерполяции
                val baseColors = listOf(
                    Color(0xFFE91E63), // Розовый
                    Color(0xFF9C27B0), // Фиолетовый
                    Color(0xFF673AB7), // Темно-фиолетовый
                    Color(0xFF3F51B5), // Индиго
                    Color(0xFF2196F3), // Синий
                    Color(0xFF03A9F4), // Голубой
                    Color(0xFF00BCD4), // Циан
                    Color(0xFF009688), // Бирюзовый
                    Color(0xFF4CAF50), // Зеленый
                    Color(0xFF8BC34A), // Светло-зеленый
                    Color(0xFFCDDC39), // Лайм
                    Color(0xFFFFEB3B), // Желтый
                    Color(0xFFFF9800), // Оранжевый
                    Color(0xFFFF5722), // Красно-оранжевый
                    Color(0xFFE91E63)  // Возврат к розовому для замыкания цикла
                )

                // Создаем интерполированные цвета между базовыми
                val interpolatedColors = mutableListOf<Color>()
                for (i in 0 until baseColors.size - 1) {
                    val color1 = baseColors[i]
                    val color2 = baseColors[i + 1]

                    // Создаем 5 промежуточных цветов между каждыми двумя базовыми
                    for (step in 0..4) {
                        val ratio = step / 4f
                        val interpolatedColor = Color(
                            red = lerp(color1.red, color2.red, ratio),
                            green = lerp(color1.green, color2.green, ratio),
                            blue = lerp(color1.blue, color2.blue, ratio),
                            alpha = 1f
                        )
                        interpolatedColors.add(interpolatedColor)
                    }
                }

                val currentColor = interpolatedColors[animationState % interpolatedColors.size]

                Box(
                    modifier = GlanceModifier
                        .height(120.dp)
                        .fillMaxWidth()
                        .background(ColorProvider(currentColor))
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Привет, E-code!",
                        style = TextStyle(
                            fontSize = 18.sp,
                            color = ColorProvider(Color.White)
                        )
                    )
                }
            }
        }
    }

    // Функция для линейной интерполяции цветов
    private fun lerp(start: Float, end: Float, ratio: Float): Float {
        return start + (end - start) * ratio
    }
}

val widgetAnimationStateValueKey = intPreferencesKey("animation")
val widgetSettingsValueKey = longPreferencesKey("settings")


class HelloWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = HelloWidget()
}