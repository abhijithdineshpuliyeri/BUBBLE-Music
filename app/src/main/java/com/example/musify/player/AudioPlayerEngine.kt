package com.example.musify.player

import android.media.AudioAttributes
import android.media.MediaPlayer

object AudioPlayerEngine {

    private var mediaPlayer: MediaPlayer? = null
    private var currentUrl: String? = null
    private var isPrepared = false
    private var isPreparing = false

    var onCompletion: (() -> Unit)? = null

    init {
        initPlayer()
    }

    private fun initPlayer() {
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
                isPreparing = false
                try {
                    val vol = SleepTimerManager.volumeFactor.value
                    mp.setVolume(vol, vol)
                    mp.start()
                } catch (_: Exception) {}
            }
            setOnCompletionListener {
                onCompletion?.invoke()
            }
            setOnErrorListener { _, _, _ ->
                isPrepared = false
                isPreparing = false
                true
            }
        }
    }

    fun playTrack(streamUrl: String) {
        if (streamUrl.isBlank()) return

        if (currentUrl == streamUrl && isPrepared) {
            resumeTrack()
            return
        }

        currentUrl = streamUrl
        isPrepared = false
        isPreparing = true

        try {
            if (mediaPlayer == null) initPlayer()
            mediaPlayer?.reset()
            mediaPlayer?.setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build()
            )
            mediaPlayer?.setDataSource(streamUrl)
            mediaPlayer?.prepareAsync()
        } catch (_: Exception) {
            isPrepared = false
            isPreparing = false
        }
    }

    fun pauseTrack() {
        if (isPrepared && mediaPlayer?.isPlaying == true) {
            try {
                mediaPlayer?.pause()
            } catch (_: Exception) {}
        }
    }

    fun resumeTrack() {
        if (isPrepared && mediaPlayer?.isPlaying == false) {
            try {
                val vol = SleepTimerManager.volumeFactor.value
                mediaPlayer?.setVolume(vol, vol)
                mediaPlayer?.start()
            } catch (_: Exception) {}
        }
    }

    fun seekToSeconds(seconds: Float) {
        if (isPrepared) {
            try {
                mediaPlayer?.seekTo((seconds * 1000).toInt())
            } catch (_: Exception) {}
        }
    }

    fun updateVolume(volume: Float) {
        if (isPrepared) {
            try {
                mediaPlayer?.setVolume(volume, volume)
            } catch (_: Exception) {}
        }
    }
}