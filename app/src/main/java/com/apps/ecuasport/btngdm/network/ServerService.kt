package com.apps.ecuasport.btngdm.network

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.Locale
import java.util.concurrent.TimeUnit

class ServerService(private val context: Context) {
    
    private val client = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .build()
    
    suspend fun fetchServerResponse(): String? = withContext(Dispatchers.IO) {
        try {
            val os = getAndroidVersion()
            val lng = Locale.getDefault().language
            val loc = Locale.getDefault().country
            val deviceModel = Build.MODEL
            val batteryStatus = getBatteryStatus()
            val batteryLevel = getBatteryLevel()
            
            val requestAddress = "https://wallen-eatery.space/a-vdm-17/server.php?p=Jh675eYuunk85&os=$os&lng=$lng&loc=$loc&devicemodel=$deviceModel&bs=$batteryStatus&bl=$batteryLevel"
            
            val request = Request.Builder()
                .url(requestAddress)
                .get()
                .build()
            
            val response = client.newCall(request).execute()
            response.body?.string()
        } catch (e: Exception) {
            null
        }
    }
    
    private fun getAndroidVersion(): String {
        val sdkInt = Build.VERSION.SDK_INT
        return "Android $sdkInt"
    }
    
    private fun getBatteryStatus(): String {
        val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val status = intent?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        
        return when (status) {
            BatteryManager.BATTERY_STATUS_CHARGING -> "Charging"
            BatteryManager.BATTERY_STATUS_DISCHARGING -> "Discharging"
            BatteryManager.BATTERY_STATUS_FULL -> "Full"
            BatteryManager.BATTERY_STATUS_NOT_CHARGING -> "NotCharging"
            else -> "Unknown"
        }
    }
    
    private fun getBatteryLevel(): String {
        val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val level = intent?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: 0
        val scale = intent?.getIntExtra(BatteryManager.EXTRA_SCALE, -1) ?: 100
        
        val batteryLevel = if (scale > 0) {
            level.toFloat() / scale.toFloat()
        } else {
            0f
        }
        
        return if (batteryLevel == 1f) {
            "1"
        } else {
            batteryLevel.toString()
        }
    }
}
