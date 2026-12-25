package com.example.musify.data.repository

import com.example.musify.data.mock.MockData
import com.example.musify.data.model.Song
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

data class AiChatMessage(
    val id: String,
    val text: String,
    val isUser: Boolean,
    val recommendedSongs: List<Song> = emptyList(),
    val createdPlaylistName: String? = null,
    val timestamp: String = "Just now"
)

interface BubbleAIRepository {
    fun processPrompt(prompt: String, currentSong: Song?): Flow<AiChatMessage>
}

class LocalBubbleAIRepository : BubbleAIRepository {

    override fun processPrompt(prompt: String, currentSong: Song?): Flow<AiChatMessage> = flow {
        delay(1200L) // Simulate AI inference typing latency

        val songs = MockData.sampleSongs
        val lower = prompt.lowercase()

        val response = when {
            lower.contains("relax") || lower.contains("chill") -> {
                val recs = songs.filter { it.genre == "Chillout" || it.genre == "Lo-Fi" || it.genre == "Ambient" }
                AiChatMessage(
                    id = "ai_${System.currentTimeMillis()}",
                    text = "Here are soothing liquid chillout tracks to help you relax and unwind ✨",
                    isUser = false,
                    recommendedSongs = recs
                )
            }
            lower.contains("similar") -> {
                val seedGenre = currentSong?.genre ?: "Lo-Fi"
                val recs = songs.filter { it.genre.equals(seedGenre, ignoreCase = true) }
                AiChatMessage(
                    id = "ai_${System.currentTimeMillis()}",
                    text = "Based on '${currentSong?.title ?: "current track"}', I selected tracks with matching $seedGenre acoustics!",
                    isUser = false,
                    recommendedSongs = recs
                )
            }
            lower.contains("underrated") || lower.contains("hidden") -> {
                val recs = songs.shuffled().take(3)
                AiChatMessage(
                    id = "ai_${System.currentTimeMillis()}",
                    text = "Found 3 hidden golden gems from independent artists on BubbleMusic 🌟",
                    isUser = false,
                    recommendedSongs = recs
                )
            }
            lower.contains("rainy") || lower.contains("rain") -> {
                val recs = songs.filter { it.genre == "Lo-Fi" || it.genre == "Ambient" }
                AiChatMessage(
                    id = "ai_${System.currentTimeMillis()}",
                    text = "Created 'Rainy Evening Glass Mix' with cozy lo-fi beats and soft raindrops 🌧️",
                    isUser = false,
                    recommendedSongs = recs,
                    createdPlaylistName = "Rainy Evening Glass Mix"
                )
            }
            lower.contains("history") || lower.contains("listening") -> {
                val recs = songs.take(4)
                AiChatMessage(
                    id = "ai_${System.currentTimeMillis()}",
                    text = "Analyzed your Music DNA: Here are recommended tracks matching your 9 PM peak listening pattern 🧬",
                    isUser = false,
                    recommendedSongs = recs
                )
            }
            lower.contains("road") || lower.contains("trip") || lower.contains("drive") -> {
                val recs = songs.filter { it.genre == "Synthwave" || it.genre == "Pop" || it.genre == "Electronic" }
                AiChatMessage(
                    id = "ai_${System.currentTimeMillis()}",
                    text = "High-energy synthwave and driving beats ready for your road trip 🚗💨",
                    isUser = false,
                    recommendedSongs = recs
                )
            }
            lower.contains("artist") || lower.contains("favourite") -> {
                val artistName = currentSong?.artist ?: "Aura & The Bubbles"
                val recs = songs.filter { it.artist.contains(artistName, ignoreCase = true) || it.genre == "Chillout" }
                AiChatMessage(
                    id = "ai_${System.currentTimeMillis()}",
                    text = "More tracks and related releases from $artistName 🎤",
                    isUser = false,
                    recommendedSongs = recs
                )
            }
            else -> {
                AiChatMessage(
                    id = "ai_${System.currentTimeMillis()}",
                    text = "I generated a custom liquid glass mix based on: '$prompt' ✨",
                    isUser = false,
                    recommendedSongs = songs.shuffled().take(3)
                )
            }
        }

        emit(response)
    }
}