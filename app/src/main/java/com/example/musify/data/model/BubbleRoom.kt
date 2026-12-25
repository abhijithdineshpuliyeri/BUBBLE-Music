package com.example.musify.data.model

data class RoomParticipant(
    val id: String,
    val name: String,
    val avatarUrl: String,
    val isHost: Boolean = false,
    val isListening: Boolean = true
)

data class RoomMessage(
    val id: String,
    val senderName: String,
    val text: String,
    val timestamp: String,
    val isReaction: Boolean = false
)

data class SongVote(
    val songId: String,
    var voteCount: Int,
    val voters: MutableList<String> = mutableListOf()
)

data class SharedQueue(
    val queueId: String,
    val songs: List<Song>,
    val votes: Map<String, Int> = emptyMap()
)

data class BubbleRoom(
    val id: String,
    val roomCode: String,
    val roomName: String,
    val hostName: String,
    val hostAvatarUrl: String,
    val activeListeners: Int,
    val currentSong: Song,
    val tags: List<String>,
    val participants: List<RoomParticipant> = emptyList(),
    val sharedQueue: SharedQueue = SharedQueue("q1", emptyList()),
    val isSimulatedDemo: Boolean = true
)