package com.example.myapplication

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.fillMaxSize
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.glance.ImageProvider
import androidx.glance.LocalSize
import androidx.glance.appwidget.SizeMode
import androidx.glance.layout.Column
import androidx.glance.layout.padding
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.width
import androidx.glance.action.Action
import androidx.glance.action.ActionParameters
import androidx.glance.action.clickable
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.currentState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CalculatorWidget : GlanceAppWidget() {

    companion object {
        private val SMALL = DpSize(130.dp, 130.dp)
        private val MEDIUM = DpSize(195.dp, 195.dp)
        private val BIG = DpSize(325.dp, 325.dp)
    }

    override val sizeMode = SizeMode.Responsive(
        setOf(SMALL, MEDIUM, BIG)
    )

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            GlanceTheme {
                val size = LocalSize.current

                val preferences = currentState<Preferences>()

                val currentText = preferences[widgetCurrentValueKey] ?: "0"
                Column(
                    modifier = GlanceModifier
                        .fillMaxSize()
                        .background(ImageProvider(R.drawable.purple_gradient)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Поле отображения калькулятора
                    Box(
                        modifier = GlanceModifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .padding(10.dp)
                            .background(ColorProvider(Color(0x80000000))),
                        contentAlignment = Alignment.TopStart
                    ) {
                        Text(
                            text = currentText.toString(),
                            style = TextStyle(
                                fontSize = 20.sp,
                                color = ColorProvider(Color.White)
                            ),
                            modifier = GlanceModifier.padding(10.dp)
                        )
                    }

                    Spacer(modifier = GlanceModifier.height(10.dp))

                    // Кнопки калькулятора
                    if (size.width >= MEDIUM.width) {
                        // Первый ряд кнопок
                        Row(
                            modifier = GlanceModifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable { /* Логика кнопки 7 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "7",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable { /* Логика кнопки 8 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "8",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable { /* Логика кнопки 9 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "9",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable { /* Логика кнопки ÷ */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "÷",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }
                        }

                        Spacer(modifier = GlanceModifier.height(5.dp))

                        // Второй ряд кнопок
                        Row(
                            modifier = GlanceModifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable(onClick = actionRunCallback<CalculatorPress4Button>()),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "4",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable(onClick = actionRunCallback<CalculatorPress5Button>()),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "5",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable { /* Логика кнопки 6 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "6",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable { /* Логика кнопки × */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "×",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }
                        }

                        Spacer(modifier = GlanceModifier.height(5.dp))

                        // Третий ряд кнопок
                        Row(
                            modifier = GlanceModifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable(onClick = actionRunCallback<CalculatorPress1Button>()),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "1",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable(onClick = actionRunCallback<CalculatorPress2Button>()),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "2",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable(onClick = actionRunCallback<CalculatorPress3Button>()),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "3",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable { /* Логика кнопки - */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "-",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }
                        }

                        Spacer(modifier = GlanceModifier.height(5.dp))

                        // Четвертый ряд кнопок
                        Row(
                            modifier = GlanceModifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable { /* Логика кнопки 0 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "0",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable { /* Логика кнопки . */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = ".",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable(onClick = actionRunCallback<CalculatorPressEqualsButton>()),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "=",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(5.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(10.dp)
                                    .clickable(onClick = actionRunCallback<CalculatorPressPlusButton>()),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "+",
                                    style = TextStyle(
                                        fontSize = 21.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }
                        }
                    } else {
                        // Для маленького размера - только основные кнопки
                        Row(
                            modifier = GlanceModifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(8.dp)
                                    .clickable { /* Логика кнопки 1 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "1",
                                    style = TextStyle(
                                        fontSize = 18.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(3.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(8.dp)
                                    .clickable { /* Логика кнопки 2 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "2",
                                    style = TextStyle(
                                        fontSize = 18.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(3.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(8.dp)
                                    .clickable { /* Логика кнопки 3 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "3",
                                    style = TextStyle(
                                        fontSize = 18.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }
                        }

                        Spacer(modifier = GlanceModifier.height(5.dp))

                        Row(
                            modifier = GlanceModifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(8.dp)
                                    .clickable { /* Логика кнопки 4 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "4",
                                    style = TextStyle(
                                        fontSize = 18.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(3.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(8.dp)
                                    .clickable { /* Логика кнопки 5 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "5",
                                    style = TextStyle(
                                        fontSize = 18.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }

                            Spacer(modifier = GlanceModifier.width(3.dp))

                            Box(
                                modifier = GlanceModifier
                                    .background(ColorProvider(Color(0x80FFFFFF)))
                                    .padding(8.dp)
                                    .clickable { /* Логика кнопки 6 */ },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "6",
                                    style = TextStyle(
                                        fontSize = 18.sp,
                                        color = ColorProvider(Color.Black)
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


class CalculatorWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = CalculatorWidget()
}

enum class CalculatorButton(val displayText: String) {
    DIGIT_0("0"),
    DIGIT_1("1"),
    DIGIT_2("2"),
    DIGIT_3("3"),
    DIGIT_4("4"),
    DIGIT_5("5"),
    DIGIT_6("6"),
    DIGIT_7("7"),
    DIGIT_8("8"),
    DIGIT_9("9"),
    DECIMAL_POINT("."),
    ADD("+"),
    SUBTRACT("-"),
    MULTIPLY("×"),
    DIVIDE("÷"),
    EQUALS("="),
    CLEAR("C")
}

class CalculatorPressButton(val type: CalculatorButton) : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {

        CoroutineScope(Dispatchers.IO).launch {
            updateAppWidgetState(context, glanceId) { prefs ->
                val value = prefs[widgetCurrentValueKey] ?: "0"
                prefs[widgetCurrentValueKey] = "$value ${type.displayText}"
            }
        }
        CalculatorWidget().update(context, glanceId)
    }
}

internal class CalculatorPress1Button : ActionCallback {

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        CoroutineScope(Dispatchers.IO).launch {
            updateAppWidgetState(context, glanceId) { prefs ->
                prefs[widgetCurrentValueKey] = "1"
            }
            CalculatorWidget().update(context, glanceId)
        }
    }
}

internal class CalculatorPress2Button : ActionCallback {

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {

        CoroutineScope(Dispatchers.IO).launch {
            updateAppWidgetState(context, glanceId) { prefs ->
                val value: String = prefs[widgetCurrentValueKey] ?: "0"
                val newValue = value + 2
                prefs[widgetCurrentValueKey] = "$value 2"
            }
            CalculatorWidget().update(context, glanceId)
        }
    }
}

internal class CalculatorPress3Button : ActionCallback {

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {

        CoroutineScope(Dispatchers.IO).launch {
            updateAppWidgetState(context, glanceId) { prefs ->
                val value: String = prefs[widgetCurrentValueKey] ?: "0"
                val newValue = value + 2
                prefs[widgetCurrentValueKey] = "$value 3"
            }
            CalculatorWidget().update(context, glanceId)
        }

    }
}

internal class CalculatorPress4Button : ActionCallback {

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {

        CoroutineScope(Dispatchers.IO).launch {
            updateAppWidgetState(context, glanceId) { prefs ->
                val value: String = prefs[widgetCurrentValueKey] ?: "0"
                val newValue = value + 2
                prefs[widgetCurrentValueKey] = "$value 4"
            }
            CalculatorWidget().update(context, glanceId)
        }

    }
}

internal class CalculatorPress5Button : ActionCallback {

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {

        CoroutineScope(Dispatchers.IO).launch {
            updateAppWidgetState(context, glanceId) { prefs ->
                val value: String = prefs[widgetCurrentValueKey] ?: "0"
                val newValue = value + 2
                prefs[widgetCurrentValueKey] = "$value 5"
            }
            CalculatorWidget().update(context, glanceId)
        }
    }
}

internal class CalculatorPressPlusButton : ActionCallback {

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {

        CoroutineScope(Dispatchers.IO).launch {
            updateAppWidgetState(context, glanceId) { prefs ->
                val value: String = prefs[widgetCurrentValueKey] ?: "0"
                if (value != "0") {
                    prefs[widgetCurrentOperationKey] = "sum"
                    prefs[widgetCurrentValueKey] = "$value +"
                }
            }
            CalculatorWidget().update(context, glanceId)
        }
    }
}

internal class CalculatorPressEqualsButton : ActionCallback {

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        CoroutineScope(Dispatchers.IO).launch {
            updateAppWidgetState(context, glanceId) { prefs ->
                val value: String = prefs[widgetCurrentValueKey] ?: "0"
                if (value != "0") {
                    val currentOperator = prefs[widgetCurrentValueKey]
                    currentOperator?.let {
                        val numbers = value.split(" + ").map { it.toInt() }
                        prefs[widgetCurrentValueKey] = numbers.sum().toString()
                    }
                }
            }
            CalculatorWidget().update(context, glanceId)
        }

    }
}


val widgetCurrentValueKey = stringPreferencesKey("sum")
val widgetCurrentOperationKey = stringPreferencesKey("operation")

internal enum class CalculatorStateKeyName(val value: String) {
    SUM("sum")
}