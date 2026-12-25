package com.example.musify.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musify.data.mock.MockData
import com.example.musify.data.model.Album
import com.example.musify.data.model.Artist
import com.example.musify.data.model.Playlist
import com.example.musify.data.model.Song
import com.example.musify.data.repository.ApiMusicRepository
import com.example.musify.data.repository.MockMusicRepository
import com.example.musify.data.repository.MusicRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

data class SearchUiState(
    val query: String = "",
    val searchHistory: List<String> = listOf("Liquid Sunset", "Aura & The Bubbles", "Golden Hour Vibes"),
    val trendingSearches: List<String> = MockData.trendingSearches,
    val popularArtists: List<Artist> = MockData.sampleArtists,
    val searchResults: List<Song> = emptyList(),
    val matchingAlbums: List<Album> = emptyList(),
    val matchingPlaylists: List<Playlist> = emptyList(),
    val isSearching: Boolean = false
)

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModel(
    private val repository: MusicRepository = ApiMusicRepository()
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _history = MutableStateFlow(listOf("Liquid Sunset", "Aura & The Bubbles", "Golden Hour Vibes"))

    val uiState: StateFlow<SearchUiState> = combine(
        _query,
        _query.flatMapLatest { q -> repository.searchSongs(q) },
        repository.getAlbums(),
        repository.getFeaturedPlaylists(),
        _history
    ) { queryText, songs, albums, playlists, history ->
        val filteredAlbums = if (queryText.isBlank()) emptyList() else albums.filter { it.title.contains(queryText, ignoreCase = true) || it.artist.contains(queryText, ignoreCase = true) }
        val filteredPlaylists = if (queryText.isBlank()) emptyList() else playlists.filter { it.title.contains(queryText, ignoreCase = true) }

        SearchUiState(
            query = queryText,
            searchHistory = history,
            trendingSearches = MockData.trendingSearches,
            popularArtists = MockData.sampleArtists,
            searchResults = songs,
            matchingAlbums = filteredAlbums,
            matchingPlaylists = filteredPlaylists,
            isSearching = queryText.isNotBlank()
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = SearchUiState()
    )

    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
    }

    fun submitSearch(term: String) {
        _query.value = term
        if (term.isNotBlank() && !_history.value.contains(term)) {
            _history.value = listOf(term) + _history.value.take(5)
        }
    }

    fun clearHistoryItem(term: String) {
        _history.value = _history.value.filter { it != term }
    }

    fun clearAllHistory() {
        _history.value = emptyList()
    }
}