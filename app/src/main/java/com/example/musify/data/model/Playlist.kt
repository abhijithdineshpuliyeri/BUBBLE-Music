package com.example.musify.data.model

data class Playlist(
    val id: String,
    val title: String,
    val description: String,
    val coverUrl: String,
    val songCount: Int,
    val isFeatured: Boolean = false,
    val songs: List<Song> = emptyList()
)