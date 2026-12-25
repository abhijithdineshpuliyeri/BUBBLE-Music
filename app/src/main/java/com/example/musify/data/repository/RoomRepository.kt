package com.example.musify.data.repository

import com.example.musify.data.mock.MockData
import com.example.musify.data.model.BubbleRoom
import com.example.musify.data.model.RoomMessage
import com.example.musify.data.model.RoomParticipant
import com.example.musify.data.model.SharedQueue
import com.example.musify.data.model.Song
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

interface RoomRepository {
    fun getAvailableRooms(): Flow<List<BubbleRoom>>
    fun createRoom(name: String): Flow<BubbleRoom>
    fun joinRoom(code: String): Flow<BubbleRoom?>
    fun suggestSong(roomId: String, song: Song)
    fun voteForSong(roomId: String, songId: String)
    fun sendReaction(roomId: String, emoji: String)
    fun leaveRoom(roomId: String)
    fun closeRoom(roomId: String)
}

class LocalRoomRepository : RoomRepository {

    private val _roomsFlow = MutableStateFlow(MockData.sampleBubbleRooms)

    override fun getAvailableRooms(): Flow<List<BubbleRoom>> = _roomsFlow.asStateFlow()

    override fun createRoom(name: String): Flow<BubbleRoom> {
        val newCode = "ROOM-" + (100..999).random()
        val newRoom = BubbleRoom(
            id = "r_${System.currentTimeMillis()}",
            roomCode = newCode,
            roomName = name,
            hostName = "Alex Rivera",
            hostAvatarUrl = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500&auto=format&fit=crop&q=80",
            activeListeners = 1,
            currentSong = MockData.sampleSongs.first(),
            tags = listOf("Collaborative", "Live"),
            participants = listOf(
                RoomParticipant("p1", "Alex Rivera (Host)", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500&auto=format&fit=crop&q=80", isHost = true)
            ),
            sharedQueue = SharedQueue("sq_new", MockData.sampleSongs.take(3)),
            isSimulatedDemo = true
        )
        _roomsFlow.update { listOf(newRoom) + it }
        return MutableStateFlow(newRoom)
    }

    override fun joinRoom(code: String): Flow<BubbleRoom?> {
        return _roomsFlow.map { list ->
            list.find { it.roomCode.equals(code, ignoreCase = true) || code.isBlank() } ?: list.firstOrNull()
        }
    }

    override fun suggestSong(roomId: String, song: Song) {
        _roomsFlow.update { list ->
            list.map { room ->
                if (room.id == roomId) {
                    val updatedSongs = room.sharedQueue.songs + song
                    room.copy(sharedQueue = room.sharedQueue.copy(songs = updatedSongs))
                } else room
            }
        }
    }

    override fun voteForSong(roomId: String, songId: String) {
        _roomsFlow.update { list ->
            list.map { room ->
                if (room.id == roomId) {
                    val currentVotes = room.sharedQueue.votes.toMutableMap()
                    currentVotes[songId] = (currentVotes[songId] ?: 0) + 1
                    room.copy(sharedQueue = room.sharedQueue.copy(votes = currentVotes))
                } else room
            }
        }
    }

    override fun sendReaction(roomId: String, emoji: String) {
        // Local reaction simulation
    }

    override fun leaveRoom(roomId: String) {
        // Local leave simulation
    }

    override fun closeRoom(roomId: String) {
        _roomsFlow.update { list -> list.filter { it.id != roomId } }
    }
}