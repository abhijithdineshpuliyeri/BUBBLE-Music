package com.example.musify.ui.screens.search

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
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.musify.data.model.Artist
import com.example.musify.data.model.Song
import com.example.musify.ui.components.AlbumCard
import com.example.musify.ui.components.CompactPlaylistListItem
import com.example.musify.ui.components.GlassSearchBar
import com.example.musify.ui.components.SongListItem
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentCardBg
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowWarm
import com.example.musify.ui.theme.bubbleAppBackground
import com.example.musify.viewmodel.SearchViewModel

@Composable
fun SearchScreen(
    onSongClick: (Song, List<Song>) -> Unit,
    searchViewModel: SearchViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    currentPlayingSong: Song? = null,
    modifier: Modifier = Modifier
) {
    val uiState by searchViewModel.uiState.collectAsState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .bubbleAppBackground()
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 16.dp, bottom = 180.dp, start = 20.dp, end = 20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Search Input Header
            item {
                GlassSearchBar(
                    query = uiState.query,
                    onQueryChange = { searchViewModel.onQueryChange(it) },
                    onSearchSubmitted = { searchViewModel.submitSearch(it) },
                    onClearClick = { searchViewModel.onQueryChange("") }
                )
            }

            if (!uiState.isSearching) {
                // Recent Search History
                if (uiState.searchHistory.isNotEmpty()) {
                    item {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = Icons.Default.History, contentDescription = null, tint = SoftGrey)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = "Recent Searches", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AlmostBlack)
                                }

                                Text(
                                    text = "Clear All",
                                    fontSize = 12.sp,
                                    color = SoftGrey,
                                    modifier = Modifier.clickable { searchViewModel.clearAllHistory() }
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))

                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(uiState.searchHistory) { historyTerm ->
                                    val chipShape = RoundedCornerShape(16.dp)
                                    Row(
                                        modifier = Modifier
                                            .clip(chipShape)
                                            .background(PureWhite.copy(alpha = 0.8f))
                                            .border(1.dp, TranslucentGlassBorder, chipShape)
                                            .clickable { searchViewModel.submitSearch(historyTerm) }
                                            .padding(horizontal = 12.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(text = historyTerm, fontSize = 13.sp, color = AlmostBlack)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Remove",
                                            tint = SoftGrey,
                                            modifier = Modifier
                                                .size(16.dp)
                                                .clickable { searchViewModel.clearHistoryItem(historyTerm) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Trending Searches
                item {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.TrendingUp, contentDescription = null, tint = YellowWarm)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = "Trending Searches", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AlmostBlack)
                        }
                        Spacer(modifier = Modifier.height(10.dp))

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(uiState.trendingSearches) { term ->
                                val chipShape = RoundedCornerShape(18.dp)
                                Box(
                                    modifier = Modifier
                                        .clip(chipShape)
                                        .background(YellowLightLemon)
                                        .border(1.dp, YellowWarm, chipShape)
                                        .clickable { searchViewModel.submitSearch(term) }
                                        .padding(horizontal = 14.dp, vertical = 8.dp)
                                ) {
                                    Text(text = term, fontWeight = FontWeight.Medium, fontSize = 13.sp, color = AlmostBlack)
                                }
                            }
                        }
                    }
                }

                // Popular Artists Horizontal
                item {
                    Column {
                        Text(text = "Popular Artists", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AlmostBlack)
                        Spacer(modifier = Modifier.height(12.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            items(uiState.popularArtists) { artist ->
                                ArtistCard(
                                    artist = artist,
                                    onArtistClick = { searchViewModel.submitSearch(artist.name) }
                                )
                            }
                        }
                    }
                }
            } else {
                // Live Search Results
                item {
                    Text(
                        text = "Results for \"${uiState.query}\"",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = AlmostBlack
                    )
                }

                if (uiState.searchResults.isEmpty() && uiState.matchingAlbums.isEmpty() && uiState.matchingPlaylists.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 40.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "No results found for \"${uiState.query}\"", color = SoftGrey, fontSize = 15.sp)
                        }
                    }
                } else {
                    // Song Results
                    if (uiState.searchResults.isNotEmpty()) {
                        item {
                            Text(text = "Songs", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AlmostBlack)
                        }
                        items(uiState.searchResults) { song ->
                            SongListItem(
                                song = song,
                                isPlayingCurrent = song.id == currentPlayingSong?.id,
                                onSongClick = { onSongClick(song, uiState.searchResults) }
                            )
                        }
                    }

                    // Matching Albums
                    if (uiState.matchingAlbums.isNotEmpty()) {
                        item {
                            Text(text = "Albums", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AlmostBlack)
                            Spacer(modifier = Modifier.height(8.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                items(uiState.matchingAlbums) { album ->
                                    AlbumCard(
                                        album = album,
                                        onAlbumClick = {
                                            if (uiState.searchResults.isNotEmpty()) {
                                                onSongClick(uiState.searchResults.first(), uiState.searchResults)
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // Matching Playlists
                    if (uiState.matchingPlaylists.isNotEmpty()) {
                        item {
                            Text(text = "Playlists", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AlmostBlack)
                        }
                        items(uiState.matchingPlaylists) { playlist ->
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
                }
            }
        }
    }
}

@Composable
private fun ArtistCard(
    artist: Artist,
    onArtistClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(90.dp)
            .clickable { onArtistClick() }
    ) {
        AsyncImage(
            model = artist.avatarUrl,
            contentDescription = artist.name,
            modifier = Modifier
                .size(76.dp)
                .clip(CircleShape)
                .border(2.dp, PureWhite, CircleShape)
                .shadow(4.dp, CircleShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = artist.name,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp,
            color = AlmostBlack,
            maxLines = 1
        )
        Text(
            text = artist.genre,
            fontWeight = FontWeight.Normal,
            fontSize = 10.sp,
            color = SoftGrey,
            maxLines = 1
        )
    }
}