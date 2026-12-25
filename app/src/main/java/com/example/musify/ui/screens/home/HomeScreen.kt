package com.example.musify.ui.screens.home

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BubbleChart
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.musify.data.model.Song
import com.example.musify.ui.components.AlbumCard
import com.example.musify.ui.components.FeaturedPlaylistCard
import com.example.musify.ui.components.GlassSearchBar
import com.example.musify.ui.components.SongListItem
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentCardBg
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowSoftPastel
import com.example.musify.ui.theme.YellowWarm
import com.example.musify.ui.theme.bubbleAppBackground
import com.example.musify.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    onNavigateToSearch: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onSongClick: (Song, List<Song>) -> Unit,
    onNotificationClick: () -> Unit = {},
    onAlbumClick: (com.example.musify.data.model.Album) -> Unit = {},
    onPlaylistClick: (com.example.musify.data.model.Playlist) -> Unit = {},
    onNavigateToMood: () -> Unit = {},
    onNavigateToVerse: () -> Unit = {},
    onNavigateToDna: () -> Unit = {},
    onNavigateToAi: () -> Unit = {},
    onNavigateToRooms: () -> Unit = {},
    homeViewModel: HomeViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    currentPlayingSong: Song? = null,
    modifier: Modifier = Modifier
) {
    val uiState by homeViewModel.uiState.collectAsState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .bubbleAppBackground()
    ) {
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = YellowWarm)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 16.dp, bottom = 180.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // 1. Top Header: Greeting, Profile & Notification Icons
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = uiState.greeting,
                                fontWeight = FontWeight.Bold,
                                fontSize = 24.sp,
                                color = AlmostBlack
                            )
                            Text(
                                text = "Welcome to BubbleMusic",
                                fontSize = 13.sp,
                                color = SoftGrey
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Notification Icon Button
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .background(PureWhite.copy(alpha = 0.8f))
                                    .border(1.dp, TranslucentGlassBorder, CircleShape)
                                    .clickable { onNotificationClick() },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Notifications,
                                    contentDescription = "Notifications",
                                    tint = AlmostBlack,
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(10.dp))

                            // Profile Avatar
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(YellowWarm)
                                    .border(1.5.dp, PureWhite, CircleShape)
                                    .clickable { onNavigateToProfile() },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Profile",
                                    tint = AlmostBlack,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                }

                // 2. Search Bar Preview (Tap opens Search Screen)
                item {
                    GlassSearchBar(
                        query = "",
                        onQueryChange = {},
                        readOnly = true,
                        onSearchBarClick = onNavigateToSearch,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                }

                // 3. Category Filter Chips
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(uiState.categories) { category ->
                            val isSelected = uiState.selectedCategoryId == category.id
                            val chipBg by animateColorAsState(
                                targetValue = if (isSelected) YellowWarm else PureWhite.copy(alpha = 0.8f),
                                label = "chipBg"
                            )

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(chipBg)
                                    .border(
                                        1.dp,
                                        if (isSelected) PureWhite else TranslucentGlassBorder,
                                        RoundedCornerShape(20.dp)
                                    )
                                    .clickable { homeViewModel.selectCategory(category.id) }
                                    .padding(horizontal = 18.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = category.name,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    fontSize = 13.sp,
                                    color = AlmostBlack
                                )
                            }
                        }
                    }
                }

                // 3.5. Liquid Feature Experience Dock
                item {
                    val featureItems = listOf(
                        Triple("MoodBubble", Icons.Default.BubbleChart, onNavigateToMood),
                        Triple("BubbleVerse", Icons.Default.Public, onNavigateToVerse),
                        Triple("Music DNA", Icons.Default.Fingerprint, onNavigateToDna),
                        Triple("Bubble AI", Icons.Default.AutoAwesome, onNavigateToAi),
                        Triple("Sound Rooms", Icons.Default.Groups, onNavigateToRooms)
                    )

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(featureItems) { (label, icon, onClick) ->
                            val dockShape = RoundedCornerShape(22.dp)
                            Box(
                                modifier = Modifier
                                    .clip(dockShape)
                                    .background(YellowLightLemon.copy(alpha = 0.85f))
                                    .border(1.dp, PureWhite, dockShape)
                                    .clickable { onClick() }
                                    .padding(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = icon, contentDescription = label, tint = AlmostBlack, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = label, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = AlmostBlack)
                                }
                            }
                        }
                    }
                }

                // 4. Trending Music Section
                item {
                    Column {
                        SectionHeader(title = "Trending Right Now", subtitle = "Top played across BubbleMusic")
                        Spacer(modifier = Modifier.height(12.dp))
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 20.dp),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            items(uiState.trendingSongs) { song ->
                                TrendingSongCard(
                                    song = song,
                                    isPlayingCurrent = song.id == currentPlayingSong?.id,
                                    onSongClick = { onSongClick(song, uiState.trendingSongs) }
                                )
                            }
                        }
                    }
                }

                // 5. Personalised Mixes & Featured Playlists
                item {
                    Column {
                        SectionHeader(title = "Featured Mixes", subtitle = "Curated playlists tailored for you")
                        Spacer(modifier = Modifier.height(12.dp))
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 20.dp),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            items(uiState.featuredPlaylists) { playlist ->
                                FeaturedPlaylistCard(
                                    playlist = playlist,
                                    onPlaylistClick = { onPlaylistClick(playlist) }
                                )
                            }
                        }
                    }
                }

                // 6. Recommended For You (Vertical List)
                item {
                    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                        SectionHeader(title = "Recommended For You", subtitle = "Based on your recent listening")
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }

                items(uiState.recommendedSongs) { song ->
                    Box(modifier = Modifier.padding(horizontal = 20.dp)) {
                        SongListItem(
                            song = song,
                            isPlayingCurrent = song.id == currentPlayingSong?.id,
                            onSongClick = { onSongClick(song, uiState.recommendedSongs) }
                        )
                    }
                }

                // 7. Popular Albums Horizontal Scroll
                item {
                    Column {
                        Spacer(modifier = Modifier.height(10.dp))
                        SectionHeader(title = "Hot Albums", subtitle = "Fresh drops and classic records")
                        Spacer(modifier = Modifier.height(12.dp))
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 20.dp),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            items(uiState.albums) { album ->
                                AlbumCard(
                                    album = album,
                                    onAlbumClick = { onAlbumClick(album) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, subtitle: String) {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            fontSize = 19.sp,
            color = AlmostBlack
        )
        Text(
            text = subtitle,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            color = SoftGrey
        )
    }
}

@Composable
private fun TrendingSongCard(
    song: Song,
    isPlayingCurrent: Boolean = false,
    onSongClick: () -> Unit
) {
    val shape = RoundedCornerShape(22.dp)

    Box(
        modifier = Modifier
            .width(160.dp)
            .shadow(6.dp, shape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
            .clip(shape)
            .background(if (isPlayingCurrent) YellowWarm.copy(alpha = 0.95f) else YellowLightLemon.copy(alpha = 0.85f))
            .border(if (isPlayingCurrent) 2.dp else 1.dp, if (isPlayingCurrent) YellowGolden else PureWhite, shape)
            .clickable { onSongClick() }
            .padding(10.dp)
    ) {
        Column {
            Box(contentAlignment = Alignment.BottomEnd) {
                AsyncImage(
                    model = song.coverUrl,
                    contentDescription = song.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier
                        .padding(6.dp)
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(YellowWarm)
                        .border(1.dp, PureWhite, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Play",
                        tint = AlmostBlack,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = song.title,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = AlmostBlack,
                maxLines = 1
            )
            Text(
                text = song.artist,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                color = SoftGrey,
                maxLines = 1
            )
        }
    }
}