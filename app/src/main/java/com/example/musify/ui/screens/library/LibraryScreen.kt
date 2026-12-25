package com.example.musify.ui.screens.library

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.data.mock.MockData
import com.example.musify.data.model.Song
import com.example.musify.ui.components.AlbumCard
import com.example.musify.ui.components.CompactPlaylistListItem
import com.example.musify.ui.components.SongListItem
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentCardBg
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowWarm
import com.example.musify.ui.theme.bubbleAppBackground

enum class LibraryTab(val title: String) {
    LIKED("Liked"),
    PLAYLISTS("Playlists"),
    ALBUMS("Albums"),
    DOWNLOADS("Downloaded"),
    RECENT("Recent")
}

@Composable
fun LibraryScreen(
    onSongClick: (Song, List<Song>) -> Unit,
    onCreatePlaylistClick: () -> Unit,
    currentPlayingSong: Song? = null,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(LibraryTab.LIKED) }
    var isSortAscending by remember { mutableStateOf(true) }

    val allSongs = MockData.sampleSongs
    val likedSongs = allSongs.filter { it.isLiked }
    val playlists = MockData.samplePlaylists
    val albums = MockData.sampleAlbums

    val displayedSongs = remember(selectedTab, isSortAscending) {
        val base = when (selectedTab) {
            LibraryTab.LIKED -> likedSongs
            LibraryTab.DOWNLOADS -> allSongs.take(3)
            LibraryTab.RECENT -> allSongs.takeLast(4)
            else -> emptyList()
        }
        if (isSortAscending) base.sortedBy { it.title } else base.sortedByDescending { it.title }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .bubbleAppBackground(),
        contentPadding = PaddingValues(top = 20.dp, bottom = 180.dp, start = 20.dp, end = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(YellowWarm)
                            .border(1.5.dp, PureWhite, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.Default.LibraryMusic, contentDescription = null, tint = AlmostBlack)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Your Library", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = AlmostBlack)
                        Text(text = "Collection & Saved Tracks", fontSize = 13.sp, color = SoftGrey)
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { isSortAscending = !isSortAscending }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.Sort, contentDescription = "Sort", tint = AlmostBlack)
                    }

                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(YellowWarm)
                            .border(1.dp, PureWhite, CircleShape)
                            .clickable { onCreatePlaylistClick() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Create Playlist", tint = AlmostBlack)
                    }
                }
            }
        }

        // Library Sub-tabs Filter Chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LibraryTab.entries) { tab ->
                    val isSelected = selectedTab == tab
                    val chipBg by animateColorAsState(
                        targetValue = if (isSelected) YellowWarm else PureWhite.copy(alpha = 0.85f),
                        label = "libTabBg"
                    )

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(chipBg)
                            .border(1.dp, if (isSelected) PureWhite else TranslucentGlassBorder, RoundedCornerShape(20.dp))
                            .clickable { selectedTab = tab }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = tab.title,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.sp,
                            color = AlmostBlack
                        )
                    }
                }
            }
        }

        // Content based on tab
        when (selectedTab) {
            LibraryTab.PLAYLISTS -> {
                items(playlists) { playlist ->
                    CompactPlaylistListItem(
                        playlist = playlist,
                        onPlaylistClick = {
                            if (playlist.songs.isNotEmpty()) {
                                onSongClick(playlist.songs.first(), playlist.songs)
                            }
                        }
                    )
                }
            }

            LibraryTab.ALBUMS -> {
                item {
                    Column {
                        val pairs = albums.chunked(2)
                        pairs.forEach { pair ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                pair.forEach { album ->
                                    AlbumCard(
                                        album = album,
                                        onAlbumClick = {
                                            onSongClick(allSongs.first(), allSongs)
                                        },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            else -> {
                if (displayedSongs.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 40.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "No songs found in ${selectedTab.title}", color = SoftGrey, fontSize = 14.sp)
                        }
                    }
                } else {
                    items(displayedSongs) { song ->
                        SongListItem(
                            song = song,
                            isPlayingCurrent = song.id == currentPlayingSong?.id,
                            onSongClick = { onSongClick(song, displayedSongs) }
                        )
                    }
                }
            }
        }
    }
}