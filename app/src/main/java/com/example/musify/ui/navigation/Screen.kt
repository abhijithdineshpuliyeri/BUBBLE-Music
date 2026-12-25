package com.example.musify.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Main : Screen("main")
    object Home : Screen("home")
    object Explore : Screen("explore")
    object Search : Screen("search")
    object Library : Screen("library")
    object Profile : Screen("profile")
    object MoodBubble : Screen("mood_bubble")
    object BubbleVerse : Screen("bubble_verse")
    object MusicDna : Screen("music_dna")
    object BubbleRooms : Screen("bubble_rooms")
}