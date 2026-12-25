package com.example.musify.data.model

data class MusicDna(
    val totalListeningTimeSeconds: Long,
    val acousticness: Float,
    val danceability: Float,
    val energy: Float,
    val valence: Float,
    val instrumentalness: Float,
    val dominantGenre: String,
    val listeningPersonality: String,
    val personalityDescription: String,
    val mostPlayedSongs: List<Song>,
    val favoriteArtists: List<Artist>,
    val topGenres: List<Pair<String, Int>>,
    val activeHoursStart: Int,
    val activeHoursEnd: Int,
    val weeklyTrendsMinutes: List<Pair<String, Int>>,
    val monthlyTrendsHours: List<Pair<String, Int>>,
    val recentlyDiscoveredArtists: List<Artist>,
    val moodDistribution: List<Pair<String, Float>>,
    val topSongsOfMonth: List<Song>,
    val isSampleData: Boolean = true
) {
    val formattedTotalTime: String
        get() {
            val hours = totalListeningTimeSeconds / 3600
            val mins = (totalListeningTimeSeconds % 3600) / 60
            return "${hours}h ${mins}m"
        }
}