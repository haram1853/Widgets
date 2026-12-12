package com.dotflux.widget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidgetReceiver

class DOTFLUXReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget = DOTFLUXWidget()

    override fun onEnabled(context: Context) {
        super.onEnabled(context)
        WidgetRefreshScheduler.schedule(context)
    }

    override fun onDisabled(context: Context) {
        WidgetRefreshScheduler.cancel(context)
        super.onDisabled(context)
    }
}