package com.example.musify

import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.example.musify.player.MediaPlaybackService
import com.example.musify.ui.navigation.MusifyNavGraph
import com.example.musify.ui.theme.BubbleMusicTheme

class MainActivity : ComponentActivity() {

    private val requestNotificationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { _ ->
        // Permission result handled
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        checkAndRequestNotificationPermission()
        startMediaPlaybackService()

        setContent {
            BubbleMusicTheme {
                MusifyNavGraph()
            }
        }
    }

    private fun startMediaPlaybackService() {
        try {
            val serviceIntent = Intent(this, MediaPlaybackService::class.java)
            startForegroundService(serviceIntent)
        } catch (_: Exception) {}
    }

    private fun checkAndRequestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            val permission = "android.permission.POST_NOTIFICATIONS"
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                requestNotificationPermissionLauncher.launch(permission)
            }
        }
    }
}