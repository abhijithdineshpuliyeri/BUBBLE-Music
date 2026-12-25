package com.example.musify.data.model

data class Album(
    val id: String,
    val title: String,
    val artist: String,
    val coverUrl: String,
    val releaseYear: Int,
    val songCount: Int
)