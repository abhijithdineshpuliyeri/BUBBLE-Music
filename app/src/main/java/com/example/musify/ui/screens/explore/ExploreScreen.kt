package com.example.musify.ui.screens.explore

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.data.mock.MockData
import com.example.musify.data.model.Song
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

@Composable
fun ExploreScreen(
    onSongClick: (Song, List<Song>) -> Unit,
    currentPlayingSong: Song? = null,
    modifier: Modifier = Modifier
) {
    val genres = MockData.exploreGenres
    val songs = MockData.sampleSongs

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .bubbleAppBackground(),
        contentPadding = PaddingValues(top = 20.dp, bottom = 180.dp, start = 20.dp, end = 20.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        // Title Header
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(YellowWarm)
                        .border(1.5.dp, PureWhite, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Explore,
                        contentDescription = null,
                        tint = AlmostBlack
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = "Explore & Discover",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = AlmostBlack
                    )
                    Text(
                        text = "Find new genres, moods, and top charts",
                        fontSize = 13.sp,
                        color = SoftGrey
                    )
                }
            }
        }

        // Hero Mood Banner Card
        item {
            val bannerShape = RoundedCornerShape(28.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .shadow(10.dp, bannerShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                    .clip(bannerShape)
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                YellowWarm,
                                YellowLightLemon
                            )
                        )
                    )
                    .border(1.5.dp, PureWhite, bannerShape)
                    .clickable { onSongClick(songs.first(), songs) }
                    .padding(20.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Column(modifier = Modifier.fillMaxWidth(0.7f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.GraphicEq, contentDescription = null, tint = AlmostBlack)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("BUBBLE RADIO", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = AlmostBlack)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Liquid Mood Station", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AlmostBlack)
                    Text("Live algorithmic mix based on your taste", fontSize = 12.sp, color = SoftGrey)
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(PureWhite)
                        .border(1.dp, TranslucentGlassBorder, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Play Radio", tint = AlmostBlack, modifier = Modifier.size(28.dp))
                }
            }
        }

        // Genres Grid Title
        item {
            Text(
                text = "Browse Genres & Categories",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = AlmostBlack
            )
        }

        // Genres Cards
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val pairs = genres.chunked(2)
                pairs.forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEach { genre ->
                            val genreShape = RoundedCornerShape(20.dp)
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(75.dp)
                                    .shadow(4.dp, genreShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                                    .clip(genreShape)
                                    .background(TranslucentCardBg)
                                    .border(1.dp, TranslucentGlassBorder, genreShape)
                                    .clickable { onSongClick(songs.random(), songs) }
                                    .padding(14.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Text(
                                    text = genre,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = AlmostBlack
                                )
                            }
                        }
                    }
                }
            }
        }

        // Top Charts Title
        item {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Global Top Charts",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = AlmostBlack
            )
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