package com.example.musify.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.musify.ui.components.AddToPlaylistDialog
import com.example.musify.ui.components.EqualizerSheet
import com.example.musify.ui.components.FloatingMiniPlayer
import com.example.musify.ui.components.GlassBottomBar
import com.example.musify.ui.components.LyricsSheet
import com.example.musify.ui.components.NotificationsSheet
import com.example.musify.ui.components.QueueBottomSheet
import com.example.musify.ui.screens.ai.BubbleAiModal
import com.example.musify.ui.screens.details.AlbumDetailScreen
import com.example.musify.ui.screens.details.ArtistDetailScreen
import com.example.musify.ui.screens.details.PlaylistDetailScreen
import com.example.musify.ui.screens.dna.MusicDnaScreen
import com.example.musify.ui.screens.explore.ExploreScreen
import com.example.musify.ui.screens.home.HomeScreen
import com.example.musify.ui.screens.library.LibraryScreen
import com.example.musify.ui.screens.mood.MoodBubbleScreen
import com.example.musify.ui.screens.player.NowPlayingScreen
import com.example.musify.ui.screens.profile.ProfileScreen
import com.example.musify.ui.screens.rooms.BubbleRoomScreen
import com.example.musify.ui.screens.search.SearchScreen
import com.example.musify.ui.screens.sleep.SleepBubbleSheet
import com.example.musify.ui.screens.splash.SplashScreen
import com.example.musify.ui.screens.verse.BubbleVerseScreen
import com.example.musify.viewmodel.HomeViewModel
import com.example.musify.viewmodel.MusicPlayerViewModel
import com.example.musify.viewmodel.SearchViewModel

@Composable
fun MusifyNavGraph(
    navController: NavHostController = rememberNavController(),
    playerViewModel: MusicPlayerViewModel = viewModel()
) {
    val playbackState by playerViewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            MainAppLayout(
                currentRoute = Screen.Home.route,
                navController = navController,
                playerViewModel = playerViewModel
            ) {
                val homeViewModel: HomeViewModel = viewModel()
                HomeScreen(
                    onNavigateToSearch = { navController.navigate(Screen.Search.route) },
                    onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                    onSongClick = { song, queue ->
                        playerViewModel.playSong(song, queue)
                    },
                    onNotificationClick = { playerViewModel.openNotifications() },
                    onAlbumClick = { album -> playerViewModel.openAlbumDetail(album) },
                    onPlaylistClick = { playlist -> playerViewModel.openPlaylistDetail(playlist) },
                    onNavigateToMood = { navController.navigate(Screen.MoodBubble.route) },
                    onNavigateToVerse = { navController.navigate(Screen.BubbleVerse.route) },
                    onNavigateToDna = { navController.navigate(Screen.MusicDna.route) },
                    onNavigateToAi = { playerViewModel.openBubbleAi() },
                    onNavigateToRooms = { navController.navigate(Screen.BubbleRooms.route) },
                    homeViewModel = homeViewModel,
                    currentPlayingSong = playbackState.currentSong
                )
            }
        }

        composable(Screen.MoodBubble.route) {
            MainAppLayout(
                currentRoute = Screen.MoodBubble.route,
                navController = navController,
                playerViewModel = playerViewModel
            ) {
                MoodBubbleScreen(
                    onBackClick = { navController.popBackStack() },
                    onSongClick = { song, queue ->
                        playerViewModel.playSong(song, queue)
                    },
                    onSaveMoodPlaylist = { mood, _ ->
                        playerViewModel.createPlaylist("${mood.name} Mood Mix")
                    },
                    currentPlayingSong = playbackState.currentSong
                )
            }
        }

        composable(Screen.BubbleVerse.route) {
            MainAppLayout(
                currentRoute = Screen.BubbleVerse.route,
                navController = navController,
                playerViewModel = playerViewModel
            ) {
                BubbleVerseScreen(
                    onBackClick = { navController.popBackStack() },
                    onNavigateToMood = { navController.navigate(Screen.MoodBubble.route) },
                    onNavigateToArtists = { navController.navigate(Screen.Search.route) },
                    onNavigateToPlaylists = { navController.navigate(Screen.Library.route) },
                    onNavigateToDiscover = { navController.navigate(Screen.Explore.route) },
                    onNavigateToDna = { navController.navigate(Screen.MusicDna.route) },
                    onNavigateToTrending = { navController.navigate(Screen.Home.route) },
                    onOpenSleepBubble = { playerViewModel.openSleepBubble() }
                )
            }
        }

        composable(Screen.MusicDna.route) {
            MainAppLayout(
                currentRoute = Screen.MusicDna.route,
                navController = navController,
                playerViewModel = playerViewModel
            ) {
                MusicDnaScreen(
                    onBackClick = { navController.popBackStack() }
                )
            }
        }

        composable(Screen.BubbleRooms.route) {
            MainAppLayout(
                currentRoute = Screen.BubbleRooms.route,
                navController = navController,
                playerViewModel = playerViewModel
            ) {
                val room = com.example.musify.data.mock.MockData.sampleBubbleRooms.first()
                BubbleRoomScreen(
                    room = room,
                    onBackClick = { navController.popBackStack() },
                    onSongClick = { song, queue ->
                        playerViewModel.playSong(song, queue)
                    },
                    currentPlayingSong = playbackState.currentSong
                )
            }
        }

        composable(Screen.Explore.route) {
            MainAppLayout(
                currentRoute = Screen.Explore.route,
                navController = navController,
                playerViewModel = playerViewModel
            ) {
                ExploreScreen(
                    onSongClick = { song, queue ->
                        playerViewModel.playSong(song, queue)
                    },
                    currentPlayingSong = playbackState.currentSong
                )
            }
        }

        composable(Screen.Search.route) {
            MainAppLayout(
                currentRoute = Screen.Search.route,
                navController = navController,
                playerViewModel = playerViewModel
            ) {
                val searchViewModel: SearchViewModel = viewModel()
                SearchScreen(
                    onSongClick = { song, queue ->
                        playerViewModel.playSong(song, queue)
                    },
                    searchViewModel = searchViewModel,
                    currentPlayingSong = playbackState.currentSong
                )
            }
        }

        composable(Screen.Library.route) {
            MainAppLayout(
                currentRoute = Screen.Library.route,
                navController = navController,
                playerViewModel = playerViewModel
            ) {
                LibraryScreen(
                    onSongClick = { song, queue ->
                        playerViewModel.playSong(song, queue)
                    },
                    onCreatePlaylistClick = {
                        playerViewModel.openAddToPlaylistSheet()
                    },
                    currentPlayingSong = playbackState.currentSong
                )
            }
        }

        composable(Screen.Profile.route) {
            MainAppLayout(
                currentRoute = Screen.Profile.route,
                navController = navController,
                playerViewModel = playerViewModel
            ) {
                ProfileScreen(
                    currentQuality = playbackState.currentQuality,
                    onQualitySelected = { playerViewModel.setQuality(it) },
                    onEqualizerClick = { playerViewModel.openEqualizer() },
                    onNavigateToDna = { navController.navigate(Screen.MusicDna.route) }
                )
            }
        }
    }
}

@Composable
private fun MainAppLayout(
    currentRoute: String,
    navController: NavHostController,
    playerViewModel: MusicPlayerViewModel,
    content: @Composable () -> Unit
) {
    val playbackState by playerViewModel.uiState.collectAsState()

    val isAnyOverlayOpen = playbackState.showNowPlayingSheet ||
            playbackState.selectedAlbumDetail != null ||
            playbackState.selectedPlaylistDetail != null ||
            playbackState.selectedArtistDetail != null ||
            playbackState.showQueueSheet ||
            playbackState.showAddToPlaylistSheet ||
            playbackState.showLyricsSheet ||
            playbackState.showEqualizerSheet ||
            playbackState.showNotificationsSheet ||
            playbackState.showBubbleAiSheet ||
            playbackState.showSleepBubbleSheet

    BackHandler(enabled = isAnyOverlayOpen || currentRoute != Screen.Home.route) {
        when {
            playbackState.showNowPlayingSheet -> playerViewModel.closeNowPlayingSheet()
            playbackState.selectedAlbumDetail != null -> playerViewModel.closeAlbumDetail()
            playbackState.selectedPlaylistDetail != null -> playerViewModel.closePlaylistDetail()
            playbackState.selectedArtistDetail != null -> playerViewModel.closeArtistDetail()
            playbackState.showQueueSheet -> playerViewModel.closeQueueSheet()
            playbackState.showAddToPlaylistSheet -> playerViewModel.closeAddToPlaylistSheet()
            playbackState.showLyricsSheet -> playerViewModel.closeLyricsSheet()
            playbackState.showEqualizerSheet -> playerViewModel.closeEqualizer()
            playbackState.showNotificationsSheet -> playerViewModel.closeNotifications()
            playbackState.showBubbleAiSheet -> playerViewModel.closeBubbleAi()
            playbackState.showSleepBubbleSheet -> playerViewModel.closeSleepBubble()
            currentRoute != Screen.Home.route -> {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Home.route) { inclusive = true }
                }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            bottomBar = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    FloatingMiniPlayer(
                        song = playbackState.currentSong,
                        isPlaying = playbackState.isPlaying,
                        progressFraction = playbackState.progressFraction,
                        onPlayPauseClick = { playerViewModel.togglePlayPause() },
                        onNextClick = { playerViewModel.nextSong() },
                        onPreviousClick = { playerViewModel.previousSong() },
                        onPlayerClick = { playerViewModel.openNowPlayingSheet() },
                        modifier = Modifier.padding(bottom = 2.dp)
                    )

                    GlassBottomBar(
                        currentRoute = currentRoute,
                        onNavigate = { targetRoute ->
                            if (targetRoute != currentRoute) {
                                navController.navigate(targetRoute) {
                                    popUpTo(Screen.Home.route) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                content()
            }
        }

        // 40% Dark Translucent Scrim / Blur Backdrop
        AnimatedVisibility(
            visible = playbackState.showNowPlayingSheet,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.40f))
                    .blur(16.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = { playerViewModel.closeNowPlayingSheet() }
                    )
            )
        }

        // Full Screen Now Playing Overlay
        AnimatedVisibility(
            visible = playbackState.showNowPlayingSheet,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it })
        ) {
            NowPlayingScreen(
                playbackState = playbackState,
                onCollapseClick = { playerViewModel.closeNowPlayingSheet() },
                onPlayPauseClick = { playerViewModel.togglePlayPause() },
                onNextClick = { playerViewModel.nextSong() },
                onPreviousClick = { playerViewModel.previousSong() },
                onSeek = { playerViewModel.seekTo(it) },
                onFavoriteClick = { playerViewModel.toggleFavorite() },
                onShuffleClick = { playerViewModel.toggleShuffle() },
                onRepeatClick = { playerViewModel.toggleRepeat() },
                onQueueClick = { playerViewModel.openQueueSheet() },
                onAddToPlaylistClick = { playerViewModel.openAddToPlaylistSheet() },
                onLyricsClick = { playerViewModel.openLyricsSheet() },
                onSleepClick = { playerViewModel.openSleepBubble() },
                onSongSelected = { song -> playerViewModel.playSong(song, playbackState.queue) }
            )
        }

        // Queue Modal Bottom Sheet
        if (playbackState.showQueueSheet) {
            QueueBottomSheet(
                queue = playbackState.queue,
                currentIndex = playbackState.queueIndex,
                onSongSelected = { song ->
                    playerViewModel.playSong(song, playbackState.queue)
                    playerViewModel.closeQueueSheet()
                },
                onDismiss = { playerViewModel.closeQueueSheet() }
            )
        }

        // Add To Playlist Sheet
        if (playbackState.showAddToPlaylistSheet) {
            AddToPlaylistDialog(
                onPlaylistSelected = {
                    playerViewModel.closeAddToPlaylistSheet()
                },
                onCreateNewPlaylist = { name ->
                    playerViewModel.createPlaylist(name)
                },
                onDismiss = { playerViewModel.closeAddToPlaylistSheet() }
            )
        }

        // Lyrics Sheet
        if (playbackState.showLyricsSheet && playbackState.currentSong != null) {
            LyricsSheet(
                song = playbackState.currentSong!!,
                onDismiss = { playerViewModel.closeLyricsSheet() }
            )
        }

        // Equalizer Sheet
        if (playbackState.showEqualizerSheet) {
            EqualizerSheet(
                onDismiss = { playerViewModel.closeEqualizer() }
            )
        }

        // Notifications Sheet
        if (playbackState.showNotificationsSheet) {
            NotificationsSheet(
                onDismiss = { playerViewModel.closeNotifications() }
            )
        }

        // Bubble AI Modal
        if (playbackState.showBubbleAiSheet) {
            BubbleAiModal(
                currentSong = playbackState.currentSong,
                onPlaySongs = { songs ->
                    if (songs.isNotEmpty()) {
                        playerViewModel.playSong(songs.first(), songs)
                    }
                },
                onAddToQueue = { songs ->
                    val newQueue = playbackState.queue + songs
                    playerViewModel.playSong(playbackState.currentSong ?: songs.first(), newQueue)
                },
                onSavePlaylist = { name, _ ->
                    playerViewModel.createPlaylist(name)
                },
                onDismiss = { playerViewModel.closeBubbleAi() }
            )
        }

        // SleepBubble Sheet
        if (playbackState.showSleepBubbleSheet) {
            SleepBubbleSheet(
                activeTimerMinutes = playbackState.sleepTimerMinutes,
                onStartTimer = { mins -> playerViewModel.startSleepTimer(mins) },
                onCancelTimer = { playerViewModel.cancelSleepTimer() },
                onDismiss = { playerViewModel.closeSleepBubble() }
            )
        }

        // Album Detail Screen Overlay
        AnimatedVisibility(
            visible = playbackState.selectedAlbumDetail != null,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it })
        ) {
            playbackState.selectedAlbumDetail?.let { album ->
                AlbumDetailScreen(
                    album = album,
                    songs = com.example.musify.data.mock.MockData.sampleSongs,
                    onBackClick = { playerViewModel.closeAlbumDetail() },
                    onSongClick = { song, queue ->
                        playerViewModel.playSong(song, queue)
                    },
                    currentPlayingSong = playbackState.currentSong
                )
            }
        }

        // Playlist Detail Screen Overlay
        AnimatedVisibility(
            visible = playbackState.selectedPlaylistDetail != null,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it })
        ) {
            playbackState.selectedPlaylistDetail?.let { playlist ->
                PlaylistDetailScreen(
                    playlist = playlist,
                    onBackClick = { playerViewModel.closePlaylistDetail() },
                    onSongClick = { song, queue ->
                        playerViewModel.playSong(song, queue)
                    },
                    currentPlayingSong = playbackState.currentSong
                )
            }
        }

        // Artist Detail Screen Overlay
        AnimatedVisibility(
            visible = playbackState.selectedArtistDetail != null,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it })
        ) {
            playbackState.selectedArtistDetail?.let { artist ->
                ArtistDetailScreen(
                    artist = artist,
                    songs = com.example.musify.data.mock.MockData.sampleSongs,
                    onBackClick = { playerViewModel.closeArtistDetail() },
                    onSongClick = { song, queue ->
                        playerViewModel.playSong(song, queue)
                    },
                    currentPlayingSong = playbackState.currentSong
                )
            }
        }
    }
}