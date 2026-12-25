package com.example.musify.data.mock

import com.example.musify.data.model.Album
import com.example.musify.data.model.Artist
import com.example.musify.data.model.BubbleRoom
import com.example.musify.data.model.Category
import com.example.musify.data.model.Mood
import com.example.musify.data.model.MusicDna
import com.example.musify.data.model.Playlist
import com.example.musify.data.model.Song

object MockData {

    val sampleLyricsList = listOf(
        "Floating through translucent skies",
        "Golden light inside your eyes",
        "Every beat a liquid glow",
        "Feel the rhythm start to flow",
        "Soft yellow glass under moonlight",
        "We fade into the starry night",
        "Bass drop bouncing like a sphere",
        "Sound so crisp, clean and clear",
        "Melodies that shine like sun",
        "BubbleMusic phase one has begun"
    )

    val sampleSongs = listOf(
        Song(
            id = "s1",
            title = "Liquid Sunset",
            artist = "Aura & The Bubbles",
            album = "Golden Glow",
            coverUrl = "https://images.unsplash.com/photo-1614613535308-eb5fbd3d2c17?w=500&auto=format&fit=crop&q=80",
            durationSeconds = 214,
            streamUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3",
            isLiked = true,
            isTrending = true,
            isRecommended = true,
            lyrics = sampleLyricsList,
            genre = "Chillout"
        ),
        Song(
            id = "s2",
            title = "Lemonade Dreams",
            artist = "Solaris Beat",
            album = "Citrus Waves",
            coverUrl = "https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4?w=500&auto=format&fit=crop&q=80",
            durationSeconds = 188,
            streamUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3",
            isLiked = false,
            isTrending = true,
            isRecommended = true,
            lyrics = sampleLyricsList,
            genre = "Lo-Fi"
        ),
        Song(
            id = "s3",
            title = "Glass Horizon",
            artist = "Prism Light",
            album = "Translucent",
            coverUrl = "https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=500&auto=format&fit=crop&q=80",
            durationSeconds = 245,
            streamUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3",
            isLiked = true,
            isTrending = true,
            isRecommended = false,
            lyrics = sampleLyricsList,
            genre = "Synthwave"
        ),
        Song(
            id = "s4",
            title = "Velvet Bubble",
            artist = "Echo Park",
            album = "Soft Surfaces",
            coverUrl = "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=500&auto=format&fit=crop&q=80",
            durationSeconds = 196,
            streamUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-4.mp3",
            isLiked = false,
            isTrending = false,
            isRecommended = true,
            lyrics = sampleLyricsList,
            genre = "Pop"
        ),
        Song(
            id = "s5",
            title = "Golden Hour Echoes",
            artist = "Luna Bay",
            album = "Sunburst",
            coverUrl = "https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=500&auto=format&fit=crop&q=80",
            durationSeconds = 230,
            streamUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-5.mp3",
            isLiked = true,
            isTrending = true,
            isRecommended = true,
            lyrics = sampleLyricsList,
            genre = "Indie"
        ),
        Song(
            id = "s6",
            title = "Amber Resonance",
            artist = "Neon Horizon",
            album = "Yellow Pulse",
            coverUrl = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=500&auto=format&fit=crop&q=80",
            durationSeconds = 205,
            streamUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-6.mp3",
            isLiked = false,
            isTrending = false,
            isRecommended = true,
            lyrics = sampleLyricsList,
            genre = "Electronic"
        ),
        Song(
            id = "s7",
            title = "Translucent Heart",
            artist = "Crystal Tide",
            album = "Pure Reflections",
            coverUrl = "https://images.unsplash.com/photo-1518609878373-06d740f60d8b?w=500&auto=format&fit=crop&q=80",
            durationSeconds = 228,
            isLiked = true,
            isTrending = false,
            isRecommended = true,
            lyrics = sampleLyricsList,
            genre = "Ambient"
        )
    )

    val sampleAlbums = listOf(
        Album("a1", "Golden Glow", "Aura & The Bubbles", "https://images.unsplash.com/photo-1614613535308-eb5fbd3d2c17?w=500&auto=format&fit=crop&q=80", 2024, 12),
        Album("a2", "Citrus Waves", "Solaris Beat", "https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4?w=500&auto=format&fit=crop&q=80", 2023, 10),
        Album("a3", "Translucent", "Prism Light", "https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=500&auto=format&fit=crop&q=80", 2024, 8),
        Album("a4", "Sunburst", "Luna Bay", "https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=500&auto=format&fit=crop&q=80", 2022, 14)
    )

    val samplePlaylists = listOf(
        Playlist(
            id = "p1",
            title = "Morning Liquid Chill",
            description = "Start your day with soft translucent acoustics and smooth ambient beats.",
            coverUrl = "https://images.unsplash.com/photo-1494232410401-ad00d5433cfa?w=500&auto=format&fit=crop&q=80",
            songCount = 28,
            isFeatured = true,
            songs = sampleSongs.take(4)
        ),
        Playlist(
            id = "p2",
            title = "Golden Hour Vibes",
            description = "Warm yellow sunset tracks to relax and unwind.",
            coverUrl = "https://images.unsplash.com/photo-1508700115892-45ecd05ae2ad?w=500&auto=format&fit=crop&q=80",
            songCount = 45,
            isFeatured = true,
            songs = sampleSongs.takeLast(4)
        ),
        Playlist(
            id = "p3",
            title = "Bubble Electronics",
            description = "Bouncy synthwave, energetic beats and liquid basslines.",
            coverUrl = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=500&auto=format&fit=crop&q=80",
            songCount = 32,
            isFeatured = false,
            songs = sampleSongs
        ),
        Playlist(
            id = "p4",
            title = "Focus & Flow State",
            description = "Instrumental tracks designed for deep concentration.",
            coverUrl = "https://images.unsplash.com/photo-1518609878373-06d740f60d8b?w=500&auto=format&fit=crop&q=80",
            songCount = 50,
            isFeatured = true,
            songs = sampleSongs.shuffled()
        )
    )

    val sampleArtists = listOf(
        Artist("ar1", "Aura & The Bubbles", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500&auto=format&fit=crop&q=80", "1.4M followers", "Ambient / Pop"),
        Artist("ar2", "Solaris Beat", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=500&auto=format&fit=crop&q=80", "890K followers", "Lo-Fi"),
        Artist("ar3", "Prism Light", "https://images.unsplash.com/photo-1517841905240-472988babdf9?w=500&auto=format&fit=crop&q=80", "2.1M followers", "Synthwave"),
        Artist("ar4", "Luna Bay", "https://images.unsplash.com/photo-1539571696357-5a69c17a67c6?w=500&auto=format&fit=crop&q=80", "650K followers", "Indie Folk")
    )

    val sampleCategories = listOf(
        Category("c1", "All", "MusicNote", "#FFF1A8"),
        Category("c2", "Music", "Headphones", "#FFF7CF"),
        Category("c3", "Podcasts", "Mic", "#FFD84D"),
        Category("c4", "Playlists", "QueueMusic", "#F5C928")
    )

    val exploreGenres = listOf(
        "Lo-Fi Beats", "Synthwave", "Ambient & Chill", "Indie Pop",
        "Golden Acoustics", "Liquid Drum & Bass", "Jazz Fusion", "Deep House"
    )

    val trendingSearches = listOf(
        "Liquid Sunset", "Aura & The Bubbles", "Golden Hour", "Lo-Fi Chill", "Solaris Beat"
    )

    val sampleMoods = listOf(
        Mood("m_happy", "Happy", "😊", "Upbeat acoustic pop & joyful melodies", "#FFF1A8"),
        Mood("m_sad", "Sad", "🌧️", "Soft emotional acoustics & melancholic ambient", "#E2E8F0"),
        Mood("m_romantic", "Romantic", "🌹", "Warm love songs & cozy acoustics", "#FFD1DC"),
        Mood("m_energetic", "Energetic", "⚡", "High BPM synthwave & electro beats", "#FFD84D"),
        Mood("m_relaxed", "Relaxed", "🍵", "Calm lo-fi chillout & soothing sounds", "#FFF7CF"),
        Mood("m_focus", "Focus", "🧠", "Deep focus instrumental study tracks", "#E0F2FE"),
        Mood("m_nostalgic", "Nostalgic", "📻", "Classic retro golden oldies", "#F5C928"),
        Mood("m_motivated", "Motivated", "🔥", "Driving rhythms to power through goals", "#FFE4E6"),
        Mood("m_peaceful", "Peaceful", "🌿", "Serene nature chillout & peaceful acoustic", "#DCFCE7"),
        Mood("m_latenight", "Late Night", "🌙", "Midnight lo-fi & late night soul", "#DDD6FE")
    )

    val sampleMusicDna = MusicDna(
        totalListeningTimeSeconds = 142800L,
        acousticness = 0.82f,
        danceability = 0.68f,
        energy = 0.74f,
        valence = 0.85f,
        instrumentalness = 0.55f,
        dominantGenre = "Chillout & Lo-Fi",
        listeningPersonality = "The Golden Liquid Seeker 🌟",
        personalityDescription = "You thrive on warm liquid acoustics, soothing sunset melodies, and late-night lo-fi focus soundscapes.",
        mostPlayedSongs = sampleSongs.take(4),
        favoriteArtists = sampleArtists.take(3),
        topGenres = listOf("Lo-Fi Beats" to 42, "Chillout" to 28, "Synthwave" to 18, "Indie" to 12),
        activeHoursStart = 21,
        activeHoursEnd = 24,
        weeklyTrendsMinutes = listOf("Mon" to 140, "Tue" to 185, "Wed" to 210, "Thu" to 160, "Fri" to 290, "Sat" to 340, "Sun" to 220),
        monthlyTrendsHours = listOf("Jan" to 28, "Feb" to 34, "Mar" to 42, "Apr" to 39),
        recentlyDiscoveredArtists = sampleArtists.takeLast(2),
        moodDistribution = listOf("Chill" to 0.45f, "Focus" to 0.25f, "Energy" to 0.20f, "Melancholy" to 0.10f),
        topSongsOfMonth = sampleSongs,
        isSampleData = true
    )

    val sampleBubbleRooms = listOf(
        BubbleRoom("r1", "ROOM-101", "Midnight Lo-Fi Chill Room 🌙", "Alex Rivera", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500&auto=format&fit=crop&q=80", 142, sampleSongs[0], listOf("Lo-Fi", "Study", "Chill")),
        BubbleRoom("r2", "ROOM-202", "Golden Hour Sunset Beats 🌅", "Sophia Chen", "https://images.unsplash.com/photo-1517841905240-472988babdf9?w=500&auto=format&fit=crop&q=80", 89, sampleSongs[1], listOf("Acoustic", "Sunset")),
        BubbleRoom("r3", "ROOM-303", "Synthwave Cyber Room 🚀", "Marcus Vance", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=500&auto=format&fit=crop&q=80", 210, sampleSongs[2], listOf("Synthwave", "Retro"))
    )
}