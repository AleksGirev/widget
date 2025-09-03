package com.example.myapplication

import android.content.Context
import androidx.compose.runtime.LaunchedEffect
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
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.glance.ImageProvider
import androidx.glance.LocalSize
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.currentState
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HelloWidget : GlanceAppWidget() {

    companion object {
        private val SMALL = DpSize(100.dp, 100.dp)
        private val MEDIUM = DpSize(150.dp, 150.dp)
        private val BIG = DpSize(250.dp, 250.dp)
    }

    override val sizeMode = SizeMode.Responsive(
        setOf(SMALL, MEDIUM, BIG)
    )

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        CoroutineScope(Dispatchers.IO).launch {
            while (true) {
                delay(1000) // Обновление каждую секунду
                updateAppWidgetState(context, id) { prefs ->
                    val state = prefs[widgetAnimationStateValueKey] ?: 0
                    val currentState = (state + 1) % 3
                    prefs[widgetAnimationStateValueKey] = currentState
                }
                this@HelloWidget.update(context, id)
            }
        }
        provideContent {
            GlanceTheme {
                val preferences = currentState<Preferences>()
//                LaunchedEffect(Unit) {
//
//                }
                val animationState = preferences[widgetAnimationStateValueKey] ?: 0
                Box(modifier = GlanceModifier.fillMaxSize()
                    .background(
                        ColorProvider(Color.White)
                    )) {
                    Column(
                        GlanceModifier.fillMaxSize().padding(4.dp)
                    ) {
                        Box(
                            modifier = GlanceModifier.height(120.dp).fillMaxWidth()
                                .background(
                                    when (animationState) {
                                        0 -> ColorProvider(Color.Red)
                                        else -> ColorProvider(Color.Gray)
                                    }
                                )
                        ) {}
                        Box(
                            modifier = GlanceModifier.height(2.dp).fillMaxWidth()
                                .background(
                                    ColorProvider(Color.White)
                                )
                        ) {}
                        Box(
                            modifier = GlanceModifier.height(120.dp).fillMaxWidth()
                                .background(
                                    when (animationState) {
                                        1 -> ColorProvider(Color.Yellow)
                                        else -> ColorProvider(Color.Gray)
                                    }
                                )
                        ) {}
                        Box(
                            modifier = GlanceModifier.height(2.dp).fillMaxWidth()
                                .background(
                                    ColorProvider(Color.White)
                                )
                        ) {}
                        Box(
                            modifier = GlanceModifier.height(120.dp).fillMaxWidth()
                                .background(
                                    when (animationState) {
                                        0, 1 -> ColorProvider(Color.Gray)
                                        else -> ColorProvider(Color.Green)
                                    }
                                )
                        ) {}

                    }
                }
//                val size = LocalSize.current
//                Column(
//                    modifier = GlanceModifier
//                        .fillMaxSize()
//                        .background(ImageProvider(R.drawable.purple_gradient)),
//                    horizontalAlignment = Alignment.CenterHorizontally,
//                    verticalAlignment = Alignment.CenterVertically
//                ) {
//                    Text(
//                        text = "Привет, E-code!",
//                        style = TextStyle(
//                            fontSize = 24.sp,
//                            color = ColorProvider(Color.White)
//                        )
//                    )
//                    if(size.width >= BIG.width && size.height >= MEDIUM.height) {
//                        Text(
//                            modifier = GlanceModifier.padding(vertical = 12.dp),
//                            text = "Мы очень рады всех вас видеть!",
//                            style = TextStyle(
//                                fontSize =24.sp,
//                                color = ColorProvider(Color.White)
//                            )
//                        )
//                    }
//                }
            }
        }
    }
}
//}

    val widgetAnimationStateValueKey = intPreferencesKey("animation")
//val widgetCurrentOperationKey = stringPreferencesKey("operation")


    class HelloWidgetReceiver : GlanceAppWidgetReceiver() {
        override val glanceAppWidget: GlanceAppWidget = HelloWidget()
    }