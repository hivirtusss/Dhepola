package com.example.textfetch

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.PowerManager
import android.provider.Settings
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private class ConfigBridge {
        @JavascriptInterface
        fun textUrl(): String = BuildConfig.TEXT_URL
    }

    private val notificationPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) enableKeepAlive()
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<WebView>(R.id.webView).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            addJavascriptInterface(ConfigBridge(), "AndroidConfig")
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
            loadUrl("file:///android_asset/app.html")
        }

        maybePromptKeepAlive()
    }

    private fun maybePromptKeepAlive() {
        if (isKeepAliveEnabled()) {
            ensureKeepAliveRunning()
            return
        }
        AlertDialog.Builder(this)
            .setTitle(R.string.keepalive_title)
            .setMessage(R.string.keepalive_message)
            .setPositiveButton(R.string.keepalive_enable) { _, _ ->
                requestNotificationThenStart()
            }
            .setNegativeButton(android.R.string.cancel, null)
            .setCancelable(false)
            .show()
    }

    private fun requestNotificationThenStart() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)) {
                PackageManager.PERMISSION_GRANTED -> enableKeepAlive()
                else -> notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        } else {
            enableKeepAlive()
        }
    }

    private fun enableKeepAlive() {
        setKeepAliveEnabled(true)
        ensureKeepAliveRunning()
        promptBatteryExemptionIfNeeded()
    }

    private fun ensureKeepAliveRunning() {
        KeepAliveService.start(this)
        KeepAliveScheduler.schedule(this)
    }

    private fun promptBatteryExemptionIfNeeded() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return
        val pm = getSystemService(POWER_SERVICE) as PowerManager
        if (pm.isIgnoringBatteryOptimizations(packageName)) return
        AlertDialog.Builder(this)
            .setTitle(R.string.battery_title)
            .setMessage(R.string.battery_message)
            .setPositiveButton(R.string.battery_open) { _, _ ->
                val intent = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
                    data = Uri.parse("package:$packageName")
                }
                startActivity(intent)
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }
}