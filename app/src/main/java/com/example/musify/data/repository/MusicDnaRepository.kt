package com.example.musify.data.repository

import com.example.musify.data.mock.MockData
import com.example.musify.data.model.MusicDna
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

interface MusicDnaRepository {
    fun getMusicDna(): Flow<MusicDna>
    fun recordPlayback(songId: String, durationSeconds: Int)
}

class LocalMusicDnaRepository : MusicDnaRepository {

    private val _dnaFlow = MutableStateFlow(MockData.sampleMusicDna)

    override fun getMusicDna(): Flow<MusicDna> = _dnaFlow.asStateFlow()

    override fun recordPlayback(songId: String, durationSeconds: Int) {
        _dnaFlow.update { current ->
            current.copy(
                totalListeningTimeSeconds = current.totalListeningTimeSeconds + durationSeconds,
                isSampleData = false
            )
        }
    }
}