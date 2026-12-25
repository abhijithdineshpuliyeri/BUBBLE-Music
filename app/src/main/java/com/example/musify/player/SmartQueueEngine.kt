package com.example.musify.player

import com.example.musify.data.mock.MockData
import com.example.musify.data.model.Song

object SmartQueueEngine {

    fun generateSmartQueue(seedSong: Song?, genreFilter: String? = null): List<Song> {
        val allSongs = MockData.sampleSongs
        if (seedSong == null) return allSongs.shuffled()

        val matchingGenre = allSongs.filter { it.genre.equals(seedSong.genre, ignoreCase = true) && it.id != seedSong.id }
        val remaining = allSongs.filter { it.id != seedSong.id && !matchingGenre.contains(it) }

        val smartList = mutableListOf(seedSong)
        smartList.addAll(matchingGenre.shuffled())
        smartList.addAll(remaining.shuffled())
        return smartList
    }

    fun generateMoodQueue(moodId: String): List<Song> {
        val all = MockData.sampleSongs
        return when (moodId) {
            "m1" -> all.filter { it.genre == "Chillout" || it.genre == "Lo-Fi" || it.genre == "Ambient" } // Chill
            "m2" -> all.filter { it.genre == "Electronic" || it.genre == "Synthwave" || it.genre == "Pop" } // Energy
            "m3" -> all.filter { it.genre == "Lo-Fi" || it.genre == "Ambient" } // Focus
            "m4" -> all.filter { it.genre == "Indie" || it.genre == "Chillout" } // Sunset
            else -> all.shuffled()
        }.ifEmpty { all.shuffled() }
    }
}