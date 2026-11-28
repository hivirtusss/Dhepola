package com.example.textfetch

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** Starts background service after reboot (if user had opened the app before). */
class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != Intent.ACTION_BOOT_COMPLETED) return
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (!prefs.getBoolean(KEY_KEEPALIVE_ENABLED, false)) return
        KeepAliveService.start(context)
    }

    companion object {
        const val PREFS = "app_prefs"
        const val KEY_KEEPALIVE_ENABLED = "keepalive_enabled"
    }
}