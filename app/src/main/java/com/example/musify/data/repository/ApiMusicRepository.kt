package com.example.musify.data.repository

import com.example.musify.data.mock.MockData
import com.example.musify.data.model.Album
import com.example.musify.data.model.Artist
import com.example.musify.data.model.Category
import com.example.musify.data.model.Playlist
import com.example.musify.data.model.Song
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

class ApiMusicRepository : MusicRepository {

    private val likedSongIds = MutableStateFlow(setOf("s1", "s3", "s5", "s7"))
    private val customPlaylists = MutableStateFlow(MockData.samplePlaylists)

    override fun getTrendingSongs(): Flow<List<Song>> = flow {
        val songs = fetchApiSongs("youtube music global chart hits")
        emit(songs.ifEmpty { MockData.sampleSongs })
    }.flowOn(Dispatchers.IO)

    override fun getRecommendedSongs(): Flow<List<Song>> = flow {
        val songs = fetchApiSongs("lofi hip hop chill beats")
        emit(songs.ifEmpty { MockData.sampleSongs })
    }.flowOn(Dispatchers.IO)

    override fun getRecentlyPlayedSongs(): Flow<List<Song>> = flow {
        val songs = fetchApiSongs("synthwave cyberpunk neon")
        emit(songs.ifEmpty { MockData.sampleSongs })
    }.flowOn(Dispatchers.IO)

    override fun getLikedSongs(): Flow<List<Song>> = flow {
        val songs = fetchApiSongs("top chart hits")
        val liked = songs.filter { likedSongIds.value.contains(it.id) }
        emit(liked.ifEmpty { MockData.sampleSongs.filter { it.isLiked } })
    }.flowOn(Dispatchers.IO)

    override fun getFeaturedPlaylists(): Flow<List<Playlist>> = MutableStateFlow(MockData.samplePlaylists).asStateFlow()

    override fun getAlbums(): Flow<List<Album>> = MutableStateFlow(MockData.sampleAlbums).asStateFlow()

    override fun getArtists(): Flow<List<Artist>> = MutableStateFlow(MockData.sampleArtists).asStateFlow()

    override fun getCategories(): Flow<List<Category>> = MutableStateFlow(MockData.sampleCategories).asStateFlow()

    override fun searchSongs(query: String): Flow<List<Song>> = flow {
        if (query.isBlank()) {
            emit(MockData.sampleSongs)
        } else {
            val apiResults = fetchApiSongs(query)
            emit(apiResults.ifEmpty { MockData.sampleSongs.filter { it.title.contains(query, true) || it.artist.contains(query, true) } })
        }
    }.flowOn(Dispatchers.IO)

    override fun toggleSongLiked(songId: String) {
        val current = likedSongIds.value.toMutableSet()
        if (current.contains(songId)) current.remove(songId) else current.add(songId)
        likedSongIds.value = current
    }

    override fun createPlaylist(name: String) {
        val current = customPlaylists.value
        val newPlaylist = Playlist(
            id = "p_${System.currentTimeMillis()}",
            title = name,
            description = "Custom playlist created in BubbleMusic",
            coverUrl = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=500&auto=format&fit=crop&q=80",
            songCount = 0,
            isFeatured = false,
            songs = emptyList()
        )
        customPlaylists.value = listOf(newPlaylist) + current
    }

    private suspend fun fetchApiSongs(searchQuery: String): List<Song> = withContext(Dispatchers.IO) {
        try {
            val encoded = URLEncoder.encode(searchQuery, "UTF-8")
            val url = URL("https://itunes.apple.com/search?term=$encoded&entity=song&limit=30")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 8000
            connection.readTimeout = 8000

            if (connection.responseCode == 200) {
                val jsonString = connection.inputStream.bufferedReader().use { it.readText() }
                val root = JSONObject(jsonString)
                val results = root.getJSONArray("results")
                val parsedList = mutableListOf<Song>()

                for (i in 0 until results.length()) {
                    val item = results.getJSONObject(i)
                    val trackId = item.optLong("trackId").toString()
                    val trackName = item.optString("trackName", "Unknown Track")
                    val artistName = item.optString("artistName", "Unknown Artist")
                    val collectionName = item.optString("collectionName", "Single")
                    val rawArtwork = item.optString("artworkUrl100", "")
                    val highResArtwork = rawArtwork.replace("100x100bb", "600x600bb")
                    val previewUrl = item.optString("previewUrl", "")
                    val primaryGenre = item.optString("primaryGenreName", "Pop")
                    val trackMillis = item.optInt("trackTimeMillis", 180000)

                    if (trackId.isNotBlank() && previewUrl.isNotBlank()) {
                        parsedList.add(
                            Song(
                                id = "yt_$trackId",
                                title = trackName,
                                artist = artistName,
                                album = collectionName,
                                coverUrl = highResArtwork.ifBlank { rawArtwork },
                                durationSeconds = trackMillis / 1000,
                                streamUrl = previewUrl,
                                isLiked = likedSongIds.value.contains("yt_$trackId"),
                                isTrending = i < 4,
                                isRecommended = i % 2 == 0,
                                lyrics = MockData.sampleLyricsList,
                                genre = primaryGenre
                            )
                        )
                    }
                }
                parsedList
            } else {
                emptyList()
            }
        } catch (_: Exception) {
            emptyList()
        }
    }
}