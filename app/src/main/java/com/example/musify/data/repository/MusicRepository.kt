package com.example.musify.data.repository

import com.example.musify.data.mock.MockData
import com.example.musify.data.model.Album
import com.example.musify.data.model.Artist
import com.example.musify.data.model.Category
import com.example.musify.data.model.Playlist
import com.example.musify.data.model.Song
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

interface MusicRepository {
    fun getTrendingSongs(): Flow<List<Song>>
    fun getRecommendedSongs(): Flow<List<Song>>
    fun getRecentlyPlayedSongs(): Flow<List<Song>>
    fun getLikedSongs(): Flow<List<Song>>
    fun getFeaturedPlaylists(): Flow<List<Playlist>>
    fun getAlbums(): Flow<List<Album>>
    fun getArtists(): Flow<List<Artist>>
    fun getCategories(): Flow<List<Category>>
    fun searchSongs(query: String): Flow<List<Song>>
    fun toggleSongLiked(songId: String)
    fun createPlaylist(name: String)
}

class MockMusicRepository : MusicRepository {

    private val songsFlow = MutableStateFlow(MockData.sampleSongs)
    private val playlistsFlow = MutableStateFlow(MockData.samplePlaylists)
    private val albumsFlow = MutableStateFlow(MockData.sampleAlbums)
    private val artistsFlow = MutableStateFlow(MockData.sampleArtists)
    private val categoriesFlow = MutableStateFlow(MockData.sampleCategories)

    override fun getTrendingSongs(): Flow<List<Song>> {
        return songsFlow.map { list -> list.filter { it.isTrending } }
    }

    override fun getRecommendedSongs(): Flow<List<Song>> {
        return songsFlow.map { list -> list.filter { it.isRecommended } }
    }

    override fun getRecentlyPlayedSongs(): Flow<List<Song>> {
        return songsFlow.map { list -> list.take(5) }
    }

    override fun getLikedSongs(): Flow<List<Song>> {
        return songsFlow.map { list -> list.filter { it.isLiked } }
    }

    override fun getFeaturedPlaylists(): Flow<List<Playlist>> {
        return playlistsFlow.map { list -> list.filter { it.isFeatured } }
    }

    override fun getAlbums(): Flow<List<Album>> = albumsFlow.asStateFlow()

    override fun getArtists(): Flow<List<Artist>> = artistsFlow.asStateFlow()

    override fun getCategories(): Flow<List<Category>> = categoriesFlow.asStateFlow()

    override fun searchSongs(query: String): Flow<List<Song>> {
        return songsFlow.map { list ->
            if (query.isBlank()) list
            else list.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.artist.contains(query, ignoreCase = true) ||
                it.album.contains(query, ignoreCase = true) ||
                it.genre.contains(query, ignoreCase = true)
            }
        }
    }

    override fun toggleSongLiked(songId: String) {
        val current = songsFlow.value
        val updated = current.map { song ->
            if (song.id == songId) song.copy(isLiked = !song.isLiked)
            else song
        }
        songsFlow.value = updated
    }

    override fun createPlaylist(name: String) {
        val current = playlistsFlow.value
        val newPlaylist = Playlist(
            id = "p_${System.currentTimeMillis()}",
            title = name,
            description = "Custom created playlist",
            coverUrl = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=500&auto=format&fit=crop&q=80",
            songCount = 0,
            isFeatured = false,
            songs = emptyList()
        )
        playlistsFlow.value = listOf(newPlaylist) + current
    }
}