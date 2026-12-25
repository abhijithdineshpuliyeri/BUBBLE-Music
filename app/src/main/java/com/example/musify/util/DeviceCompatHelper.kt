package com.example.musify.util

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat

data class DeviceCapabilities(
    val manufacturer: String,
    val model: String,
    val sdkVersion: Int,
    val isRealmeDevice: Boolean,
    val hasNotificationPermission: Boolean,
    val supportsMediaStyleNotification: Boolean = true,
    val recommendedIntegration: String
)

object DeviceCompatHelper {

    fun getDeviceCapabilities(context: Context): DeviceCapabilities {
        val manufacturer = Build.MANUFACTURER ?: "Unknown"
        val model = Build.MODEL ?: "Unknown"
        val sdkVersion = Build.VERSION.SDK_INT

        val isRealme = manufacturer.contains("realme", ignoreCase = true) ||
                manufacturer.contains("oppo", ignoreCase = true) ||
                model.contains("RMX", ignoreCase = true)

        val hasNotifPermission = if (sdkVersion >= 33) {
            ContextCompat.checkSelfPermission(
                context,
                "android.permission.POST_NOTIFICATIONS"
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }

        val integration = if (isRealme) {
            "Realme UI Detected (${model}). Using Native Android MediaStyle Notification + In-App Smart Floating Pill."
        } else {
            "Standard Android MediaStyle Notification + In-App Smart Floating Pill."
        }

        return DeviceCapabilities(
            manufacturer = manufacturer,
            model = model,
            sdkVersion = sdkVersion,
            isRealmeDevice = isRealme,
            hasNotificationPermission = hasNotifPermission,
            supportsMediaStyleNotification = true,
            recommendedIntegration = integration
        )
    }
}