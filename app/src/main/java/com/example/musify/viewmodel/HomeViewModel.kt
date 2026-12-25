package com.example.musify.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musify.data.model.Album
import com.example.musify.data.model.Category
import com.example.musify.data.model.Playlist
import com.example.musify.data.model.Song
import com.example.musify.data.repository.MockMusicRepository
import com.example.musify.data.repository.MusicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val categories: List<Category> = emptyList(),
    val selectedCategoryId: String = "c1",
    val trendingSongs: List<Song> = emptyList(),
    val recommendedSongs: List<Song> = emptyList(),
    val recentlyPlayed: List<Song> = emptyList(),
    val featuredPlaylists: List<Playlist> = emptyList(),
    val albums: List<Album> = emptyList(),
    val greeting: String = "Good Morning",
    val isLoading: Boolean = false
)

class HomeViewModel(
    private val repository: MusicRepository = MockMusicRepository()
) : ViewModel() {

    private val _selectedCategoryId = MutableStateFlow("c1")

    val uiState: StateFlow<HomeUiState> = combine(
        repository.getCategories(),
        _selectedCategoryId,
        repository.getTrendingSongs(),
        repository.getRecommendedSongs(),
        repository.getRecentlyPlayedSongs(),
        repository.getFeaturedPlaylists(),
        repository.getAlbums()
    ) { flows: Array<Any> ->
        @Suppress("UNCHECKED_CAST")
        HomeUiState(
            categories = flows[0] as List<Category>,
            selectedCategoryId = flows[1] as String,
            trendingSongs = flows[2] as List<Song>,
            recommendedSongs = flows[3] as List<Song>,
            recentlyPlayed = flows[4] as List<Song>,
            featuredPlaylists = flows[5] as List<Playlist>,
            albums = flows[6] as List<Album>,
            greeting = getGreetingForTime(),
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = HomeUiState(isLoading = true)
    )

    fun selectCategory(categoryId: String) {
        _selectedCategoryId.value = categoryId
    }

    private fun getGreetingForTime(): String {
        val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 4..11 -> "Good Morning ☀️"
            in 12..16 -> "Good Afternoon 🌤️"
            in 17..22 -> "Good Evening 🌙"
            else -> "Night Grooves 🌌"
        }
    }
}