package com.example.musify.data.model

enum class RepeatMode {
    OFF, ALL, ONE
}

enum class AudioQuality(val label: String, val detail: String) {
    NORMAL("Normal", "160 kbps AAC"),
    HIGH("High", "320 kbps MP3"),
    LOSSLESS("Lossless", "24-bit / 96kHz FLAC")
}

data class PlaybackUiState(
    val currentSong: Song? = null,
    val isPlaying: Boolean = false,
    val progressSeconds: Float = 0f,
    val durationSeconds: Float = 0f,
    val isShuffleEnabled: Boolean = false,
    val repeatMode: RepeatMode = RepeatMode.OFF,
    val isFavorite: Boolean = false,
    val queue: List<Song> = emptyList(),
    val queueIndex: Int = 0,
    val showNowPlayingSheet: Boolean = false,
    val showQueueSheet: Boolean = false,
    val showAddToPlaylistSheet: Boolean = false,
    val showLyricsSheet: Boolean = false,
    val showEqualizerSheet: Boolean = false,
    val showNotificationsSheet: Boolean = false,
    val selectedAlbumDetail: Album? = null,
    val selectedPlaylistDetail: Playlist? = null,
    val selectedArtistDetail: Artist? = null,
    val showBubbleAiSheet: Boolean = false,
    val showSleepBubbleSheet: Boolean = false,
    val sleepTimerMinutes: Int = 0,
    val selectedMood: Mood? = null,
    val selectedRoom: BubbleRoom? = null,
    val currentQuality: AudioQuality = AudioQuality.HIGH
) {
    val progressFraction: Float
        get() = if (durationSeconds > 0) (progressSeconds / durationSeconds).coerceIn(0f, 1f) else 0f
}