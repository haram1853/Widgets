package com.dotflux.widget

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Central design system: Nothing's monochrome base, ColorOS accents and glass-inspired surfaces. */
object DesignTokens {
    const val Background = 0xFF050608.toInt()
    const val TextPrimary = 0xFFFFFFFF.toInt()
    const val TextSecondary = 0xD9FFFFFF.toInt()
    const val GlassFill = 0x36FFFFFF.toInt()
    const val GlassBorder = 0x55FFFFFF.toInt()

    val WidgetPadding = 10.dp
    val CardPadding = 16.dp
    val InnerPadding = 15.dp
    val ClockSize = 48.sp
    val DateSize = 12.sp
    val HeaderSize = 11.sp
    val MetadataSize = 9.sp
    val TemperatureSize = 21.sp
}
