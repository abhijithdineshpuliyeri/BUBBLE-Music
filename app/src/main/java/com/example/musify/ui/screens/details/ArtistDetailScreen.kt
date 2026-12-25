package com.example.musify.ui.screens.details

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PlayArrow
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.musify.data.model.Artist
import com.example.musify.data.model.Song
import com.example.musify.ui.components.GlassPrimaryButton
import com.example.musify.ui.components.SongListItem
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowWarm
import com.example.musify.ui.theme.bubbleAppBackground

@Composable
fun ArtistDetailScreen(
    artist: Artist,
    songs: List<Song>,
    onBackClick: () -> Unit,
    onSongClick: (Song, List<Song>) -> Unit,
    currentPlayingSong: Song? = null,
    modifier: Modifier = Modifier
) {
    var isFollowing by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .bubbleAppBackground(),
        contentPadding = PaddingValues(top = 16.dp, bottom = 180.dp, start = 20.dp, end = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Back Top Bar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = AlmostBlack)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Artist", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AlmostBlack)
            }
        }

        // Artist Hero Card
        item {
            val cardShape = RoundedCornerShape(28.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(12.dp, cardShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                    .clip(cardShape)
                    .background(YellowLightLemon.copy(alpha = 0.95f))
                    .border(1.5.dp, PureWhite, cardShape)
                    .padding(20.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    AsyncImage(
                        model = artist.avatarUrl,
                        contentDescription = artist.name,
                        modifier = Modifier
                            .size(130.dp)
                            .clip(CircleShape)
                            .border(2.dp, PureWhite, CircleShape),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(text = artist.name, fontWeight = FontWeight.Bold, fontSize = 24.sp, color = AlmostBlack)
                    Text(text = "${artist.genre} • ${artist.followerCount}", fontSize = 13.sp, color = SoftGrey)

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        GlassPrimaryButton(
                            text = if (isFollowing) "Following" else "Follow",
                            icon = Icons.Default.PersonAdd,
                            backgroundColor = if (isFollowing) PureWhite else YellowWarm,
                            onClick = { isFollowing = !isFollowing }
                        )

                        GlassPrimaryButton(
                            text = "Play Radio",
                            icon = Icons.Default.PlayArrow,
                            backgroundColor = PureWhite.copy(alpha = 0.85f),
                            onClick = { if (songs.isNotEmpty()) onSongClick(songs.first(), songs) }
                        )
                    }
                }
            }
        }

        item {
            Text(text = "Popular Songs", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
        }

        items(songs) { song ->
            SongListItem(
                song = song,
                isPlayingCurrent = song.id == currentPlayingSong?.id,
                onSongClick = { onSongClick(song, songs) }
            )
        }
    }
}