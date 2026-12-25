package com.example.musify.data.model

data class Category(
    val id: String,
    val name: String,
    val iconName: String = "MusicNote",
    val colorHex: String = "#FFF1A8"
)