package com.example.musify.player

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Bundle
import android.support.v4.media.MediaBrowserCompat
import android.support.v4.media.MediaMetadataCompat
import android.support.v4.media.session.MediaSessionCompat
import android.support.v4.media.session.PlaybackStateCompat
import androidx.media.MediaBrowserServiceCompat
import com.example.musify.data.model.Song

class MediaPlaybackService : MediaBrowserServiceCompat() {

    companion object {
        var instance: MediaPlaybackService? = null

        var onPlayPauseAction: (() -> Unit)? = null
        var onNextAction: (() -> Unit)? = null
        var onPreviousAction: (() -> Unit)? = null

        fun updateState(context: Context, song: Song?, isPlaying: Boolean, progressSeconds: Float = 0f) {
            instance?.updatePlayback(song, isPlaying, progressSeconds)
        }
    }

    private lateinit var mediaSession: MediaSessionCompat
    private lateinit var notificationManager: MediaNotificationManager
    private var mediaPlayer: MediaPlayer? = null
    private var currentSongId: String? = null
    private var isPrepared = false

    private val mediaControlReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            when (intent?.action) {
                MediaNotificationManager.ACTION_PLAY,
                MediaNotificationManager.ACTION_PAUSE -> {
                    onPlayPauseAction?.invoke()
                }
                MediaNotificationManager.ACTION_NEXT -> {
                    onNextAction?.invoke()
                }
                MediaNotificationManager.ACTION_PREVIOUS -> {
                    onPreviousAction?.invoke()
                }
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        instance = this

        initMediaPlayer()

        mediaSession = MediaSessionCompat(this, "BubbleMusicMediaSession").apply {
            setCallback(object : MediaSessionCompat.Callback() {
                override fun onPlay() {
                    onPlayPauseAction?.invoke()
                }
                override fun onPause() {
                    onPlayPauseAction?.invoke()
                }
                override fun onSkipToNext() {
                    onNextAction?.invoke()
                }
                override fun onSkipToPrevious() {
                    onPreviousAction?.invoke()
                }
            })
            setFlags(
                MediaSessionCompat.FLAG_HANDLES_MEDIA_BUTTONS or
                MediaSessionCompat.FLAG_HANDLES_TRANSPORT_CONTROLS
            )
            setPlaybackState(
                PlaybackStateCompat.Builder()
                    .setActions(
                        PlaybackStateCompat.ACTION_PLAY or
                        PlaybackStateCompat.ACTION_PAUSE or
                        PlaybackStateCompat.ACTION_SKIP_TO_NEXT or
                        PlaybackStateCompat.ACTION_SKIP_TO_PREVIOUS
                    )
                    .setState(PlaybackStateCompat.STATE_PAUSED, 0L, 1.0f)
                    .build()
            )
            isActive = true
        }

        sessionToken = mediaSession.sessionToken
        notificationManager = MediaNotificationManager(this, mediaSession.sessionToken)

        val filter = IntentFilter().apply {
            addAction(MediaNotificationManager.ACTION_PLAY)
            addAction(MediaNotificationManager.ACTION_PAUSE)
            addAction(MediaNotificationManager.ACTION_NEXT)
            addAction(MediaNotificationManager.ACTION_PREVIOUS)
        }
        androidx.core.content.ContextCompat.registerReceiver(
            this,
            mediaControlReceiver,
            filter,
            androidx.core.content.ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    private fun initMediaPlayer() {
        try {
            mediaPlayer?.release()
        } catch (_: Exception) {}

        mediaPlayer = MediaPlayer().apply {
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build()
            )
            setOnPreparedListener { mp ->
                isPrepared = true
                try {
                    val vol = SleepTimerManager.volumeFactor.value
                    mp.setVolume(vol, vol)
                    mp.start()
                } catch (_: Exception) {}
            }
            setOnCompletionListener {
                onNextAction?.invoke()
            }
            setOnErrorListener { _, _, _ ->
                isPrepared = false
                true
            }
        }
    }

    fun updatePlayback(song: Song?, isPlaying: Boolean, progressSeconds: Float) {
        val state = if (isPlaying) PlaybackStateCompat.STATE_PLAYING else PlaybackStateCompat.STATE_PAUSED
        mediaSession.setPlaybackState(
            PlaybackStateCompat.Builder()
                .setActions(
                    PlaybackStateCompat.ACTION_PLAY or
                    PlaybackStateCompat.ACTION_PAUSE or
                    PlaybackStateCompat.ACTION_SKIP_TO_NEXT or
                    PlaybackStateCompat.ACTION_SKIP_TO_PREVIOUS or
                    PlaybackStateCompat.ACTION_SEEK_TO
                )
                .setState(state, (progressSeconds * 1000).toLong(), 1.0f)
                .build()
        )

        if (song != null) {
            val metadata = MediaMetadataCompat.Builder()
                .putString(MediaMetadataCompat.METADATA_KEY_TITLE, song.title)
                .putString(MediaMetadataCompat.METADATA_KEY_ARTIST, song.artist)
                .putString(MediaMetadataCompat.METADATA_KEY_ALBUM, song.album)
                .putLong(MediaMetadataCompat.METADATA_KEY_DURATION, (song.durationSeconds * 1000).toLong())
                .build()
            mediaSession.setMetadata(metadata)

            val streamUrl = song.streamUrl.ifBlank { "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3" }

            // Audio Stream Handling
            if (currentSongId != song.id) {
                currentSongId = song.id
                isPrepared = false
                try {
                    if (mediaPlayer == null) initMediaPlayer()
                    mediaPlayer?.reset()
                    mediaPlayer?.setDataSource(streamUrl)
                    mediaPlayer?.prepareAsync()
                } catch (_: Exception) {
                    isPrepared = false
                }
            } else {
                if (isPrepared) {
                    try {
                        if (isPlaying && mediaPlayer?.isPlaying == false) {
                            mediaPlayer?.start()
                        } else if (!isPlaying && mediaPlayer?.isPlaying == true) {
                            mediaPlayer?.pause()
                        }
                    } catch (_: Exception) {}
                }
            }
        }

        // Apply Volume Factor from SleepTimerManager
        val vol = SleepTimerManager.volumeFactor.value
        mediaPlayer?.setVolume(vol, vol)

        val notification = notificationManager.buildNotification(song, isPlaying)
        if (isPlaying) {
            startForeground(MediaNotificationManager.NOTIFICATION_ID, notification)
        } else {
            stopForeground(STOP_FOREGROUND_DETACH)
            notificationManager.showNotification(song, isPlaying)
        }
    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        super.onTaskRemoved(rootIntent)
        // Keep media notification active when app is swiped away
    }

    override fun onGetRoot(
        clientPackageName: String,
        clientUid: Int,
        rootHints: Bundle?
    ): BrowserRoot {
        return BrowserRoot("bubble_music_root", null)
    }

    override fun onLoadChildren(
        parentId: String,
        result: Result<MutableList<MediaBrowserCompat.MediaItem>>
    ) {
        result.sendResult(mutableListOf())
    }

    override fun onDestroy() {
        try {
            unregisterReceiver(mediaControlReceiver)
        } catch (_: Exception) {}
        try {
            mediaPlayer?.release()
            mediaPlayer = null
        } catch (_: Exception) {}
        mediaSession.release()
        instance = null
        super.onDestroy()
    }
}