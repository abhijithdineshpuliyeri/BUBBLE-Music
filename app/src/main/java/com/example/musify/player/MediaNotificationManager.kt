package com.example.musify.player

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.support.v4.media.session.MediaSessionCompat
import androidx.core.app.NotificationCompat
import androidx.media.app.NotificationCompat.MediaStyle
import com.example.musify.MainActivity
import com.example.musify.R
import com.example.musify.data.model.Song

class MediaNotificationManager(
    private val context: Context,
    private val mediaSessionToken: MediaSessionCompat.Token
) {

    companion object {
        const val CHANNEL_ID = "bubble_music_playback_channel"
        const val NOTIFICATION_ID = 1001

        const val ACTION_PLAY = "com.example.musify.ACTION_PLAY"
        const val ACTION_PAUSE = "com.example.musify.ACTION_PAUSE"
        const val ACTION_NEXT = "com.example.musify.ACTION_NEXT"
        const val ACTION_PREVIOUS = "com.example.musify.ACTION_PREVIOUS"
    }

    private val notificationManager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    init {
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "BubbleMusic Playback",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Media controls and current playing song notification"
                setShowBadge(false)
            }
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun buildNotification(song: Song?, isPlaying: Boolean): Notification {
        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val contentPendingIntent = PendingIntent.getActivity(
            context,
            0,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val playPauseAction = if (isPlaying) {
            createAction(ACTION_PAUSE, "Pause", android.R.drawable.ic_media_pause)
        } else {
            createAction(ACTION_PLAY, "Play", android.R.drawable.ic_media_play)
        }

        val prevAction = createAction(ACTION_PREVIOUS, "Previous", android.R.drawable.ic_media_previous)
        val nextAction = createAction(ACTION_NEXT, "Next", android.R.drawable.ic_media_next)

        return NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(song?.title ?: "BubbleMusic")
            .setContentText(song?.artist ?: "Liquid Glass Player")
            .setSubText(song?.album ?: "BubbleMusic Gold")
            .setContentIntent(contentPendingIntent)
            .setOngoing(isPlaying)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .addAction(prevAction)
            .addAction(playPauseAction)
            .addAction(nextAction)
            .setStyle(
                MediaStyle()
                    .setMediaSession(mediaSessionToken)
                    .setShowActionsInCompactView(0, 1, 2)
            )
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }

    private fun createAction(actionName: String, title: String, iconRes: Int): NotificationCompat.Action {
        val intent = Intent(actionName).setPackage(context.packageName)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            actionName.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        return NotificationCompat.Action.Builder(iconRes, title, pendingIntent).build()
    }

    fun showNotification(song: Song?, isPlaying: Boolean) {
        notificationManager.notify(NOTIFICATION_ID, buildNotification(song, isPlaying))
    }

    fun cancelNotification() {
        notificationManager.cancel(NOTIFICATION_ID)
    }
}