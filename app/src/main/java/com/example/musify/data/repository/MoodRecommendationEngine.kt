package com.example.musify.data.repository

import com.example.musify.data.mock.MockData
import com.example.musify.data.model.Mood
import com.example.musify.data.model.Song

interface MoodRecommendationEngine {
    fun getAvailableMoods(): List<Mood>
    fun getRecommendedSongsForMood(moodId: String): List<Song>
}

class MockMoodRecommendationEngine : MoodRecommendationEngine {

    override fun getAvailableMoods(): List<Mood> = MockData.sampleMoods

    override fun getRecommendedSongsForMood(moodId: String): List<Song> {
        val all = MockData.sampleSongs
        return when (moodId) {
            "m_happy" -> all.filter { it.genre == "Pop" || it.genre == "Chillout" }
            "m_sad" -> all.filter { it.genre == "Ambient" || it.genre == "Indie" }
            "m_romantic" -> all.filter { it.genre == "Chillout" || it.genre == "Indie" }
            "m_energetic" -> all.filter { it.genre == "Electronic" || it.genre == "Synthwave" }
            "m_relaxed" -> all.filter { it.genre == "Lo-Fi" || it.genre == "Chillout" }
            "m_focus" -> all.filter { it.genre == "Lo-Fi" || it.genre == "Ambient" }
            "m_nostalgic" -> all.filter { it.genre == "Synthwave" || it.genre == "Pop" }
            "m_motivated" -> all.filter { it.genre == "Electronic" || it.genre == "Pop" }
            "m_peaceful" -> all.filter { it.genre == "Ambient" || it.genre == "Chillout" }
            "m_latenight" -> all.filter { it.genre == "Lo-Fi" || it.genre == "Ambient" }
            else -> all.shuffled()
        }.ifEmpty { all.shuffled() }
    }
}