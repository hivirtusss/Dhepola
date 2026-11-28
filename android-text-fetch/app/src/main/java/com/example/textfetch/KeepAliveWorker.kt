package com.example.textfetch

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class KeepAliveWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val prefs = applicationContext.getSharedPreferences(BootReceiver.PREFS, Context.MODE_PRIVATE)
        if (prefs.getBoolean(BootReceiver.KEY_KEEPALIVE_ENABLED, false)) {
            KeepAliveService.start(applicationContext)
        }
        return Result.success()
    }
}