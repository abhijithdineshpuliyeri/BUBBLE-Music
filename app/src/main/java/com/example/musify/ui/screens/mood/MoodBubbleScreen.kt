package com.example.musify.ui.screens.mood

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.BubbleChart
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Shuffle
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.data.model.Mood
import com.example.musify.data.model.Song
import com.example.musify.data.repository.MockMoodRecommendationEngine
import com.example.musify.ui.components.GlassPrimaryButton
import com.example.musify.ui.components.SongListItem
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowWarm
import com.example.musify.ui.theme.bubbleAppBackground

@Composable
fun MoodBubbleScreen(
    onBackClick: () -> Unit,
    onSongClick: (Song, List<Song>) -> Unit,
    onSaveMoodPlaylist: (Mood, List<Song>) -> Unit,
    currentPlayingSong: Song? = null,
    modifier: Modifier = Modifier
) {
    val engine = remember { MockMoodRecommendationEngine() }
    val moods = remember { engine.getAvailableMoods() }
    var selectedMood by remember { mutableStateOf(moods.first()) }
    val moodQueue = remember(selectedMood) { engine.getRecommendedSongsForMood(selectedMood.id) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .bubbleAppBackground(),
        contentPadding = PaddingValues(top = 16.dp, bottom = 180.dp, start = 20.dp, end = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Back Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = AlmostBlack)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(YellowWarm)
                            .border(1.dp, PureWhite, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.Default.BubbleChart, contentDescription = null, tint = AlmostBlack, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "MoodBubble Discovery", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = AlmostBlack)
                }
            }
        }

        // Active Mood Card with Distinct Visual Identity
        item {
            val moodShape = RoundedCornerShape(28.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(12.dp, moodShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                    .clip(moodShape)
                    .background(YellowLightLemon.copy(alpha = 0.90f))
                    .border(1.5.dp, PureWhite, moodShape)
                    .padding(20.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text(text = selectedMood.emoji, fontSize = 54.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = selectedMood.name, fontWeight = FontWeight.Bold, fontSize = 24.sp, color = AlmostBlack)
                    Text(text = selectedMood.description, fontSize = 13.sp, color = SoftGrey)

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        GlassPrimaryButton(
                            text = "Play All",
                            icon = Icons.Default.PlayArrow,
                            onClick = { if (moodQueue.isNotEmpty()) onSongClick(moodQueue.first(), moodQueue) }
                        )

                        GlassPrimaryButton(
                            text = "Shuffle",
                            icon = Icons.Default.Shuffle,
                            backgroundColor = PureWhite.copy(alpha = 0.85f),
                            onClick = { if (moodQueue.isNotEmpty()) onSongClick(moodQueue.random(), moodQueue.shuffled()) }
                        )

                        GlassPrimaryButton(
                            text = "Save",
                            icon = Icons.Default.BookmarkAdd,
                            backgroundColor = PureWhite.copy(alpha = 0.85f),
                            onClick = { onSaveMoodPlaylist(selectedMood, moodQueue) }
                        )
                    }
                }
            }
        }

        // 10 Moods Animated Selection Grid
        item {
            Text(text = "Choose Your Vibe (10 Moods)", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val pairs = moods.chunked(2)
                pairs.forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEach { mood ->
                            val isSelected = mood.id == selectedMood.id
                            val animatedScale by animateFloatAsState(
                                targetValue = if (isSelected) 1.03f else 1.0f,
                                animationSpec = spring(),
                                label = "moodScale"
                            )
                            val animatedBg by animateColorAsState(
                                targetValue = if (isSelected) YellowWarm else PureWhite.copy(alpha = 0.50f),
                                label = "moodBg"
                            )

                            val moodCardShape = RoundedCornerShape(20.dp)
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .scale(animatedScale)
                                    .clip(moodCardShape)
                                    .background(animatedBg)
                                    .border(1.dp, if (isSelected) PureWhite else TranslucentGlassBorder, moodCardShape)
                                    .clickable { selectedMood = mood }
                                    .padding(12.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(text = mood.emoji, fontSize = 22.sp)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            text = mood.name,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                            fontSize = 14.sp,
                                            color = AlmostBlack,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Recommended ${selectedMood.name} Tracks (${moodQueue.size})",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = AlmostBlack
            )
        }

        items(moodQueue) { song ->
            SongListItem(
                song = song,
                isPlayingCurrent = song.id == currentPlayingSong?.id,
                onSongClick = { onSongClick(song, moodQueue) }
            )
        }
    }
}