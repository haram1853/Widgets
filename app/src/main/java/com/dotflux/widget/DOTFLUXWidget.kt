package com.dotflux.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class DOTFLUXWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        // Glance content is a render snapshot. WorkManager requests later snapshots.
        val now = Date()
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)
        val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(now)
        val russianLocale = Locale("ru")
        val date = SimpleDateFormat("EEEE, d MMMM", russianLocale).format(now)
            .replaceFirstChar { if (it.isLowerCase()) it.titlecase(russianLocale) else it.toString() }

        provideContent {
            WidgetContent(time = time, date = date, hour = hour, minute = minute)
        }
    }
}
