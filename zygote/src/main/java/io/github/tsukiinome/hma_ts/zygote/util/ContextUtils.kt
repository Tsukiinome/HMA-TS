package io.github.tsukiinome.hma_ts.zygote.util

import android.app.ActivityThread

object ContextUtils {
    val application get() = ActivityThread.currentActivityThread().application!!

    val packageManager get() = application.packageManager!!
}
