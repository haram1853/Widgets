package com.dotflux.widget

import androidx.annotation.DrawableRes

/** Time-of-day palette selector; Glance renders a snapshot rather than a continuously animated view. */
object ThemeEngine {
    enum class Phase { MORNING, DAY, EVENING, NIGHT }

    fun phase(hour: Int): Phase = when (hour) {
        in 5..10 -> Phase.MORNING
        in 11..16 -> Phase.DAY
        in 17..20 -> Phase.EVENING
        else -> Phase.NIGHT
    }

    @DrawableRes
    fun gradient(hour: Int): Int = when (phase(hour)) {
        Phase.MORNING -> R.drawable.gradient_morning
        Phase.DAY -> R.drawable.gradient_day
        Phase.EVENING -> R.drawable.gradient_evening
        Phase.NIGHT -> R.drawable.gradient_night
    }

    fun label(hour: Int): String = when (phase(hour)) {
        Phase.MORNING -> "MORNING / 01"
        Phase.DAY -> "DAYLIGHT / 02"
        Phase.EVENING -> "AFTERGLOW / 03"
        Phase.NIGHT -> "NIGHT MODE / 04"
    }

    /** Four-step Time Pulse: the quarter-hour marker changes on scheduled widget refresh. */
    fun pulse(minute: Int): String = when (minute / 15) {
        0 -> "● ○ ○ ●"
        1 -> "○ ● ○ ●"
        2 -> "○ ○ ● ●"
        else -> "● ● ○ ○"
    }
}