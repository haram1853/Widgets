package com.dotflux.widget

import androidx.compose.runtime.Composable
import androidx.glance.GlanceComposable
import androidx.glance.GlanceModifier
import androidx.glance.ImageProvider
import androidx.glance.action.clickable
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.defaultWeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider

@Composable
@GlanceComposable
fun WidgetContent(time: String, date: String, hour: Int, minute: Int) {
    val white = ColorProvider(DesignTokens.TextPrimary)
    val secondary = ColorProvider(DesignTokens.TextSecondary)

    Box(
        modifier = GlanceModifier.fillMaxSize()
            .background(ImageProvider(R.drawable.widget_background))
            .padding(DesignTokens.WidgetPadding)
            .clickable(actionRunCallback<RefreshAction>()),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = GlanceModifier.fillMaxSize()
                .background(ImageProvider(ThemeEngine.gradient(hour)))
                .padding(DesignTokens.CardPadding)
        ) {
            Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                // Spaced uppercase lettering evokes Nothing's instrument-panel language.
                Text("D O T F L U X", style = TextStyle(color = white, fontSize = DesignTokens.HeaderSize, fontWeight = FontWeight.Bold))
                Spacer(GlanceModifier.defaultWeight())
                Text(ThemeEngine.label(hour), style = TextStyle(color = secondary, fontSize = DesignTokens.MetadataSize))
            }

            Spacer(GlanceModifier.height(14.dp))

            // Translucent bordered panel approximates spatial glass; Glance cannot apply true live blur.
            Column(
                modifier = GlanceModifier.fillMaxWidth()
                    .background(ImageProvider(R.drawable.glass_overlay))
                    .padding(horizontal = DesignTokens.InnerPadding, vertical = 13.dp)
            ) {
                Text(time, style = TextStyle(color = white, fontSize = DesignTokens.ClockSize, fontWeight = FontWeight.Light))
                Spacer(GlanceModifier.height(2.dp))
                Text(date, style = TextStyle(color = secondary, fontSize = DesignTokens.DateSize, fontWeight = FontWeight.Medium))
                Spacer(GlanceModifier.height(13.dp))
                Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("◌  +18°", style = TextStyle(color = white, fontSize = DesignTokens.TemperatureSize, fontWeight = FontWeight.Light))
                    Spacer(GlanceModifier.defaultWeight())
                    Text("WEATHER · MOCK", style = TextStyle(color = secondary, fontSize = DesignTokens.MetadataSize))
                }
            }

            Spacer(GlanceModifier.defaultWeight())
            Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                // Time Pulse is a low-cost state transition, not a second-by-second animation.
                Text(ThemeEngine.pulse(minute), style = TextStyle(color = white, fontSize = DesignTokens.MetadataSize, fontWeight = FontWeight.Bold))
                Spacer(GlanceModifier.defaultWeight())
                Text("DOT MATRIX INTERFACE", style = TextStyle(color = secondary, fontSize = DesignTokens.MetadataSize))
            }
        }
    }
}