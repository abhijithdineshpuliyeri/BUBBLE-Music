package com.example.musify.ui.screens.player

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.PlaylistAdd
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RepeatOne
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Subtitles
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.musify.data.mock.MockData
import com.example.musify.data.model.PlaybackUiState
import com.example.musify.data.model.RepeatMode
import com.example.musify.data.model.Song
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.BgGradientEnd
import com.example.musify.ui.theme.BgGradientMiddle
import com.example.musify.ui.theme.BgGradientStart
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentCardBg
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowSoftPastel
import com.example.musify.ui.theme.YellowWarm
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NowPlayingScreen(
    playbackState: PlaybackUiState,
    onCollapseClick: () -> Unit,
    onPlayPauseClick: () -> Unit,
    onNextClick: () -> Unit,
    onPreviousClick: () -> Unit,
    onSeek: (Float) -> Unit,
    onFavoriteClick: () -> Unit,
    onShuffleClick: () -> Unit,
    onRepeatClick: () -> Unit,
    onQueueClick: () -> Unit,
    onAddToPlaylistClick: () -> Unit,
    onLyricsClick: () -> Unit,
    onSleepClick: () -> Unit = {},
    onSongSelected: ((Song) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val song = playbackState.currentSong ?: return
    var showOptionsMenu by remember { mutableStateOf(false) }

    val animatedHeartScale by animateFloatAsState(
        targetValue = if (playbackState.isFavorite) 1.25f else 1.0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "heartScale"
    )

    var dragOffsetY by remember { mutableFloatStateOf(0f) }
    var dragOffsetX by remember { mutableFloatStateOf(0f) }

    val animatedOffsetY by animateFloatAsState(
        targetValue = dragOffsetY,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "dragOffsetY"
    )
    val animatedOffsetX by animateFloatAsState(
        targetValue = dragOffsetX,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "dragOffsetX"
    )
    val density = LocalDensity.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .offset { IntOffset(animatedOffsetX.roundToInt(), animatedOffsetY.roundToInt()) }
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        val thresholdVerticalPx = with(density) { 120.dp.toPx() }
                        val thresholdHorizontalPx = with(density) { 90.dp.toPx() }

                        if (dragOffsetY > thresholdVerticalPx) {
                            onCollapseClick()
                        } else if (dragOffsetX < -thresholdHorizontalPx) {
                            onNextClick()
                        } else if (dragOffsetX > thresholdHorizontalPx) {
                            onPreviousClick()
                        }
                        dragOffsetY = 0f
                        dragOffsetX = 0f
                    },
                    onDragCancel = {
                        dragOffsetY = 0f
                        dragOffsetX = 0f
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        if (dragAmount.y > 0 || dragOffsetY > 0) {
                            dragOffsetY = (dragOffsetY + dragAmount.y).coerceAtLeast(0f)
                        }
                        dragOffsetX += dragAmount.x
                    }
                )
            }
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {}
            )
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        BgGradientStart,
                        BgGradientMiddle,
                        YellowSoftPastel.copy(alpha = 0.6f),
                        BgGradientEnd
                    )
                )
            )
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Drag handle pill
            Box(
                modifier = Modifier
                    .padding(top = 2.dp)
                    .width(42.dp)
                    .height(5.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(AlmostBlack.copy(alpha = 0.25f))
            )

            // 1. Top Bar: Collapse Button, Title & 3-Dot Options Menu
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onCollapseClick) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Collapse Player",
                        tint = AlmostBlack,
                        modifier = Modifier.size(32.dp)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "PLAYING FROM ALBUM",
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        color = SoftGrey,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = song.album,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = AlmostBlack,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                IconButton(onClick = { showOptionsMenu = true }) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "More Options",
                        tint = AlmostBlack
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 2. Large Album Artwork with Liquid Glass Frame
            val artShape = RoundedCornerShape(28.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.78f)
                    .aspectRatio(1f)
                    .shadow(16.dp, artShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                    .clip(artShape)
                    .background(PureWhite.copy(alpha = 0.8f))
                    .border(2.dp, PureWhite, artShape)
                    .padding(8.dp)
            ) {
                AsyncImage(
                    model = song.coverUrl,
                    contentDescription = song.title,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(22.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 3. Song Details & Favorite Heart
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = song.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = AlmostBlack,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = song.artist,
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        color = SoftGrey,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                IconButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier.scale(animatedHeartScale)
                ) {
                    Icon(
                        imageVector = if (playbackState.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (playbackState.isFavorite) YellowGolden else SoftGrey,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            // Liquid Glass Audio Visualizer
            com.example.musify.ui.components.BubbleAudioVisualizer(
                isPlaying = playbackState.isPlaying
            )

            // 4. Interactive Progress Slider & Timers
            Column(modifier = Modifier.fillMaxWidth()) {
                Slider(
                    value = playbackState.progressSeconds,
                    onValueChange = onSeek,
                    valueRange = 0f..(if (playbackState.durationSeconds > 0) playbackState.durationSeconds else 1f),
                    colors = SliderDefaults.colors(
                        thumbColor = YellowGolden,
                        activeTrackColor = YellowWarm,
                        inactiveTrackColor = PureWhite.copy(alpha = 0.7f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    val currentMins = (playbackState.progressSeconds / 60).toInt()
                    val currentSecs = (playbackState.progressSeconds % 60).toInt()
                    val totalMins = (playbackState.durationSeconds / 60).toInt()
                    val totalSecs = (playbackState.durationSeconds % 60).toInt()

                    Text(text = "%d:%02d".format(currentMins, currentSecs), fontSize = 12.sp, color = SoftGrey)
                    Text(text = "%d:%02d".format(totalMins, totalSecs), fontSize = 12.sp, color = SoftGrey)
                }
            }

            // 5. Main Control Row: Shuffle, -5s Rewind, Prev, Play/Pause, Next, +5s Forward, Repeat
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onShuffleClick) {
                    Icon(
                        imageVector = Icons.Default.Shuffle,
                        contentDescription = "Shuffle",
                        tint = if (playbackState.isShuffleEnabled) YellowGolden else SoftGrey,
                        modifier = Modifier.size(22.dp)
                    )
                }

                // 5 sec Backward
                IconButton(onClick = {
                    onSeek((playbackState.progressSeconds - 5f).coerceAtLeast(0f))
                }) {
                    Icon(
                        imageVector = Icons.Default.FastRewind,
                        contentDescription = "Rewind 5s",
                        tint = AlmostBlack,
                        modifier = Modifier.size(26.dp)
                    )
                }

                IconButton(onClick = onPreviousClick) {
                    Icon(
                        imageVector = Icons.Default.SkipPrevious,
                        contentDescription = "Previous",
                        tint = AlmostBlack,
                        modifier = Modifier.size(32.dp)
                    )
                }

                // Play / Pause Glass Circle
                Box(
                    modifier = Modifier
                        .size(62.dp)
                        .clip(CircleShape)
                        .background(YellowWarm)
                        .border(2.dp, PureWhite, CircleShape)
                        .shadow(8.dp, CircleShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                        .clickable { onPlayPauseClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (playbackState.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = if (playbackState.isPlaying) "Pause" else "Play",
                        tint = AlmostBlack,
                        modifier = Modifier.size(34.dp)
                    )
                }

                IconButton(onClick = onNextClick) {
                    Icon(
                        imageVector = Icons.Default.SkipNext,
                        contentDescription = "Next",
                        tint = AlmostBlack,
                        modifier = Modifier.size(32.dp)
                    )
                }

                // 5 sec Forward
                IconButton(onClick = {
                    onSeek((playbackState.progressSeconds + 5f).coerceAtMost(playbackState.durationSeconds))
                }) {
                    Icon(
                        imageVector = Icons.Default.FastForward,
                        contentDescription = "Forward 5s",
                        tint = AlmostBlack,
                        modifier = Modifier.size(26.dp)
                    )
                }

                IconButton(onClick = onRepeatClick) {
                    Icon(
                        imageVector = when (playbackState.repeatMode) {
                            RepeatMode.ONE -> Icons.Default.RepeatOne
                            else -> Icons.Default.Repeat
                        },
                        contentDescription = "Repeat",
                        tint = if (playbackState.repeatMode != RepeatMode.OFF) YellowGolden else SoftGrey,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            // Related Music Field (More like this)
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Related Music 🎧",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = AlmostBlack,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                val relatedSongs = remember(song) {
                    MockData.sampleSongs.filter { it.id != song.id && it.genre.equals(song.genre, true) }.ifEmpty {
                        MockData.sampleSongs.filter { it.id != song.id }.take(3)
                    }
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(relatedSongs) { relSong ->
                        val cardShape = RoundedCornerShape(14.dp)
                        Box(
                            modifier = Modifier
                                .width(120.dp)
                                .clip(cardShape)
                                .background(TranslucentCardBg)
                                .border(1.dp, TranslucentGlassBorder, cardShape)
                                .clickable { onSongSelected?.invoke(relSong) }
                                .padding(8.dp)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                AsyncImage(
                                    model = relSong.coverUrl,
                                    contentDescription = relSong.title,
                                    modifier = Modifier
                                        .size(60.dp)
                                        .clip(RoundedCornerShape(10.dp)),
                                    contentScale = ContentScale.Crop
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = relSong.title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = AlmostBlack,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = relSong.artist,
                                    fontSize = 10.sp,
                                    color = SoftGrey,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            // 6. Bottom Auxiliary Toolbar: Lyrics & Queue only (Add to Playlist and Sleep moved to 3-dot menu)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(PureWhite.copy(alpha = 0.75f))
                    .border(1.dp, TranslucentGlassBorder, RoundedCornerShape(24.dp))
                    .padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.clickable { onLyricsClick() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.Subtitles, contentDescription = null, tint = AlmostBlack)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Lyrics", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = AlmostBlack)
                }

                Row(
                    modifier = Modifier.clickable { onQueueClick() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.QueueMusic, contentDescription = null, tint = AlmostBlack)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Queue", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = AlmostBlack)
                }
            }
        }

        // 3-Dot Options Menu Modal Sheet (Order: Add to playlist, Sleep)
        if (showOptionsMenu) {
            ModalBottomSheet(
                onDismissRequest = { showOptionsMenu = false },
                containerColor = BgGradientStart,
                scrimColor = AlmostBlack.copy(alpha = 0.4f),
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(text = "Player Options", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)

                    // 1. Add to playlist
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(YellowLightLemon.copy(alpha = 0.8f))
                            .clickable {
                                showOptionsMenu = false
                                onAddToPlaylistClick()
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.PlaylistAdd, contentDescription = null, tint = AlmostBlack)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = "Add to playlist", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = AlmostBlack)
                    }

                    // 2. Sleep
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(YellowLightLemon.copy(alpha = 0.8f))
                            .clickable {
                                showOptionsMenu = false
                                onSleepClick()
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.Bedtime, contentDescription = null, tint = AlmostBlack)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = "Sleep", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = AlmostBlack)
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}