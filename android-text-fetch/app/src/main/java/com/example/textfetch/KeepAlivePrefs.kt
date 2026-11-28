package com.example.textfetch

import android.content.Context

fun Context.setKeepAliveEnabled(enabled: Boolean) {
    getSharedPreferences(BootReceiver.PREFS, Context.MODE_PRIVATE)
        .edit()
        .putBoolean(BootReceiver.KEY_KEEPALIVE_ENABLED, enabled)
        .apply()
}

fun Context.isKeepAliveEnabled(): Boolean =
    getSharedPreferences(BootReceiver.PREFS, Context.MODE_PRIVATE)
        .getBoolean(BootReceiver.KEY_KEEPALIVE_ENABLED, false)