package com.dotflux.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.Calendar

class DOTFLUXWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context) {
        // Glance content is a render snapshot. WorkManager requests later snapshots.
        val now = Date()
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)
        val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(now)
        val date = SimpleDateFormat("EEEE, d MMMM", Locale("ru")).format(now)
            .replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale("ru")) else it.toString() }

        provideContent {
            WidgetContent(time = time, date = date, hour = hour, minute = minute)
        }
    }
}