package com.example.musify.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musify.data.mock.MockData
import com.example.musify.data.model.Album
import com.example.musify.data.model.Artist
import com.example.musify.data.model.AudioQuality
import com.example.musify.data.model.PlaybackUiState
import com.example.musify.data.model.Playlist
import com.example.musify.data.model.RepeatMode
import com.example.musify.data.model.Song
import com.example.musify.data.repository.ApiMusicRepository
import com.example.musify.data.repository.MusicRepository
import com.example.musify.player.AudioPlayerEngine
import com.example.musify.player.MediaPlaybackService
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class MusicPlayerViewModel(
    val repository: MusicRepository = ApiMusicRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlaybackUiState())
    val uiState: StateFlow<PlaybackUiState> = _uiState.asStateFlow()

    private var playbackJob: Job? = null

    init {
        MediaPlaybackService.onPlayPauseAction = { togglePlayPause() }
        MediaPlaybackService.onNextAction = { nextSong() }
        MediaPlaybackService.onPreviousAction = { previousSong() }
        AudioPlayerEngine.onCompletion = { nextSong() }

        // Initialize with default queue and first song
        val defaultQueue = MockData.sampleSongs
        if (defaultQueue.isNotEmpty()) {
            val firstSong = defaultQueue.first()
            _uiState.update {
                it.copy(
                    currentSong = firstSong,
                    queue = defaultQueue,
                    queueIndex = 0,
                    durationSeconds = firstSong.durationSeconds.toFloat(),
                    isFavorite = firstSong.isLiked
                )
            }
        }
    }

    fun playSong(song: Song, newQueue: List<Song>? = null) {
        val queue = newQueue ?: _uiState.value.queue.ifEmpty { MockData.sampleSongs }
        val index = queue.indexOfFirst { it.id == song.id }.let { if (it >= 0) it else 0 }

        _uiState.update {
            it.copy(
                currentSong = song,
                queue = queue,
                queueIndex = index,
                progressSeconds = 0f,
                durationSeconds = song.durationSeconds.toFloat(),
                isPlaying = true,
                isFavorite = song.isLiked
            )
        }
        val stream = song.streamUrl.ifBlank { "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3" }
        AudioPlayerEngine.playTrack(stream)
        startPlaybackTimer()
    }

    fun togglePlayPause() {
        val currentPlaying = _uiState.value.isPlaying
        _uiState.update { it.copy(isPlaying = !currentPlaying) }
        if (!currentPlaying) {
            val stream = _uiState.value.currentSong?.streamUrl?.ifBlank { "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3" } ?: ""
            AudioPlayerEngine.playTrack(stream)
            startPlaybackTimer()
        } else {
            AudioPlayerEngine.pauseTrack()
            playbackJob?.cancel()
        }
    }

    fun nextSong() {
        val state = _uiState.value
        if (state.queue.isEmpty()) return

        val nextIndex = if (state.isShuffleEnabled) {
            (state.queue.indices).random()
        } else {
            (state.queueIndex + 1) % state.queue.size
        }

        val nextSong = state.queue[nextIndex]
        _uiState.update {
            it.copy(
                currentSong = nextSong,
                queueIndex = nextIndex,
                progressSeconds = 0f,
                durationSeconds = nextSong.durationSeconds.toFloat(),
                isFavorite = nextSong.isLiked,
                isPlaying = true
            )
        }
        val stream = nextSong.streamUrl.ifBlank { "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3" }
        AudioPlayerEngine.playTrack(stream)
        startPlaybackTimer()
    }

    fun previousSong() {
        val state = _uiState.value
        if (state.queue.isEmpty()) return

        val prevIndex = if (state.queueIndex - 1 < 0) state.queue.size - 1 else state.queueIndex - 1
        val prevSong = state.queue[prevIndex]

        _uiState.update {
            it.copy(
                currentSong = prevSong,
                queueIndex = prevIndex,
                progressSeconds = 0f,
                durationSeconds = prevSong.durationSeconds.toFloat(),
                isFavorite = prevSong.isLiked,
                isPlaying = true
            )
        }
        val stream = prevSong.streamUrl.ifBlank { "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3" }
        AudioPlayerEngine.playTrack(stream)
        startPlaybackTimer()
    }

    fun seekTo(seconds: Float) {
        _uiState.update { it.copy(progressSeconds = seconds.coerceIn(0f, it.durationSeconds)) }
        AudioPlayerEngine.seekToSeconds(seconds)
    }

    fun toggleFavorite() {
        val currentSong = _uiState.value.currentSong ?: return
        repository.toggleSongLiked(currentSong.id)
        val newFav = !_uiState.value.isFavorite
        _uiState.update {
            it.copy(
                isFavorite = newFav,
                currentSong = currentSong.copy(isLiked = newFav)
            )
        }
    }

    fun toggleShuffle() {
        _uiState.update { it.copy(isShuffleEnabled = !it.isShuffleEnabled) }
    }

    fun toggleRepeat() {
        val nextMode = when (_uiState.value.repeatMode) {
            RepeatMode.OFF -> RepeatMode.ALL
            RepeatMode.ALL -> RepeatMode.ONE
            RepeatMode.ONE -> RepeatMode.OFF
        }
        _uiState.update { it.copy(repeatMode = nextMode) }
    }

    fun setQuality(quality: AudioQuality) {
        _uiState.update { it.copy(currentQuality = quality) }
    }

    fun openNowPlayingSheet() {
        _uiState.update { it.copy(showNowPlayingSheet = true) }
    }

    fun closeNowPlayingSheet() {
        _uiState.update { it.copy(showNowPlayingSheet = false) }
    }

    fun openQueueSheet() {
        _uiState.update { it.copy(showQueueSheet = true) }
    }

    fun closeQueueSheet() {
        _uiState.update { it.copy(showQueueSheet = false) }
    }

    fun openAddToPlaylistSheet() {
        _uiState.update { it.copy(showAddToPlaylistSheet = true) }
    }

    fun closeAddToPlaylistSheet() {
        _uiState.update { it.copy(showAddToPlaylistSheet = false) }
    }

    fun openLyricsSheet() {
        _uiState.update { it.copy(showLyricsSheet = true) }
    }

    fun closeLyricsSheet() {
        _uiState.update { it.copy(showLyricsSheet = false) }
    }

    fun openEqualizer() {
        _uiState.update { it.copy(showEqualizerSheet = true) }
    }

    fun closeEqualizer() {
        _uiState.update { it.copy(showEqualizerSheet = false) }
    }

    fun openNotifications() {
        _uiState.update { it.copy(showNotificationsSheet = true) }
    }

    fun closeNotifications() {
        _uiState.update { it.copy(showNotificationsSheet = false) }
    }

    fun openAlbumDetail(album: Album) {
        _uiState.update { it.copy(selectedAlbumDetail = album) }
    }

    fun closeAlbumDetail() {
        _uiState.update { it.copy(selectedAlbumDetail = null) }
    }

    fun openPlaylistDetail(playlist: Playlist) {
        _uiState.update { it.copy(selectedPlaylistDetail = playlist) }
    }

    fun closePlaylistDetail() {
        _uiState.update { it.copy(selectedPlaylistDetail = null) }
    }

    fun openArtistDetail(artist: Artist) {
        _uiState.update { it.copy(selectedArtistDetail = artist) }
    }

    fun closeArtistDetail() {
        _uiState.update { it.copy(selectedArtistDetail = null) }
    }

    fun openBubbleAi() {
        _uiState.update { it.copy(showBubbleAiSheet = true) }
    }

    fun closeBubbleAi() {
        _uiState.update { it.copy(showBubbleAiSheet = false) }
    }

    fun openSleepBubble() {
        _uiState.update { it.copy(showSleepBubbleSheet = true) }
    }

    fun closeSleepBubble() {
        _uiState.update { it.copy(showSleepBubbleSheet = false) }
    }

    fun startSleepTimer(minutes: Int) {
        _uiState.update { it.copy(sleepTimerMinutes = minutes) }
        com.example.musify.player.SleepTimerManager.startTimer(minutes) {
            _uiState.update { it.copy(isPlaying = false, sleepTimerMinutes = 0) }
            playbackJob?.cancel()
        }
    }

    fun cancelSleepTimer() {
        com.example.musify.player.SleepTimerManager.cancelTimer()
        _uiState.update { it.copy(sleepTimerMinutes = 0) }
    }

    fun createPlaylist(name: String) {
        repository.createPlaylist(name)
        closeAddToPlaylistSheet()
    }

    private fun startPlaybackTimer() {
        playbackJob?.cancel()
        playbackJob = viewModelScope.launch {
            while (isActive) {
                delay(1000L)
                val state = _uiState.value
                if (state.isPlaying && state.durationSeconds > 0) {
                    val nextProgress = state.progressSeconds + 1f
                    MediaPlaybackService.instance?.updatePlayback(state.currentSong, state.isPlaying, nextProgress)
                    if (nextProgress >= state.durationSeconds) {
                        if (state.repeatMode == RepeatMode.ONE) {
                            _uiState.update { it.copy(progressSeconds = 0f) }
                        } else {
                            nextSong()
                        }
                    } else {
                        _uiState.update { it.copy(progressSeconds = nextProgress) }
                    }
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        playbackJob?.cancel()
    }
}