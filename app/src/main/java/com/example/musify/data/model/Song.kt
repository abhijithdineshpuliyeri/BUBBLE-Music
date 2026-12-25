package com.example.musify.data.model

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val coverUrl: String,
    val durationSeconds: Int,
    val streamUrl: String = "",
    val isLiked: Boolean = false,
    val isTrending: Boolean = false,
    val isRecommended: Boolean = false,
    val lyrics: List<String> = emptyList(),
    val genre: String = "Pop"
) {
    val formattedDuration: String
        get() {
            val mins = durationSeconds / 60
            val secs = durationSeconds % 60
            return "%d:%02d".format(mins, secs)
        }
}