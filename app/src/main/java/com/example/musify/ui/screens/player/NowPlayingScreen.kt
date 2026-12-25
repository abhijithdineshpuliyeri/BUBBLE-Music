package com.example.musify.ui.screens.player

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.PlaylistAdd
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.Bedtime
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import kotlin.math.roundToInt
import coil.compose.AsyncImage
import com.example.musify.data.model.PlaybackUiState
import com.example.musify.data.model.RepeatMode
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.BgGradientEnd
import com.example.musify.ui.theme.BgGradientMiddle
import com.example.musify.ui.theme.BgGradientStart
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowSoftPastel
import com.example.musify.ui.theme.YellowWarm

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
    modifier: Modifier = Modifier
) {
    val song = playbackState.currentSong ?: return

    val animatedHeartScale by animateFloatAsState(
        targetValue = if (playbackState.isFavorite) 1.2f else 1.0f,
        animationSpec = tween(300),
        label = "heartAnim"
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
            // 1. Top Bar: Collapse Button, Title & Options
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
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

                IconButton(onClick = onAddToPlaylistClick) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "More Options",
                        tint = AlmostBlack
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 2. Large Album Artwork with Liquid Glass Frame
            val artShape = RoundedCornerShape(32.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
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
                        .clip(RoundedCornerShape(26.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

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
                        fontSize = 22.sp,
                        color = AlmostBlack,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = song.artist,
                        fontWeight = FontWeight.Medium,
                        fontSize = 15.sp,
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

            Spacer(modifier = Modifier.height(8.dp))

            // Liquid Glass Audio Visualizer
            com.example.musify.ui.components.BubbleAudioVisualizer(
                isPlaying = playbackState.isPlaying
            )

            Spacer(modifier = Modifier.height(8.dp))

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

            Spacer(modifier = Modifier.height(10.dp))

            // 5. Main Control Row: Shuffle, Prev, Play/Pause, Next, Repeat
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onShuffleClick) {
                    Icon(
                        imageVector = Icons.Default.Shuffle,
                        contentDescription = "Shuffle",
                        tint = if (playbackState.isShuffleEnabled) YellowGolden else SoftGrey,
                        modifier = Modifier.size(24.dp)
                    )
                }

                IconButton(onClick = onPreviousClick) {
                    Icon(
                        imageVector = Icons.Default.SkipPrevious,
                        contentDescription = "Previous",
                        tint = AlmostBlack,
                        modifier = Modifier.size(36.dp)
                    )
                }

                // Play / Pause Glass Circle
                Box(
                    modifier = Modifier
                        .size(68.dp)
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
                        modifier = Modifier.size(38.dp)
                    )
                }

                IconButton(onClick = onNextClick) {
                    Icon(
                        imageVector = Icons.Default.SkipNext,
                        contentDescription = "Next",
                        tint = AlmostBlack,
                        modifier = Modifier.size(36.dp)
                    )
                }

                IconButton(onClick = onRepeatClick) {
                    val repeatIcon = when (playbackState.repeatMode) {
                        RepeatMode.ONE -> Icons.Default.RepeatOne
                        else -> Icons.Default.Repeat
                    }
                    Icon(
                        imageVector = repeatIcon,
                        contentDescription = "Repeat",
                        tint = if (playbackState.repeatMode != RepeatMode.OFF) YellowGolden else SoftGrey,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 6. Bottom Auxiliary Toolbar: Add to Playlist, Lyrics, Queue
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(PureWhite.copy(alpha = 0.75f))
                    .border(1.dp, TranslucentGlassBorder, RoundedCornerShape(24.dp))
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.clickable { onAddToPlaylistClick() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.PlaylistAdd, contentDescription = null, tint = AlmostBlack)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Add", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AlmostBlack)
                }

                Row(
                    modifier = Modifier.clickable { onLyricsClick() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.Subtitles, contentDescription = null, tint = AlmostBlack)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Lyrics", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AlmostBlack)
                }

                Row(
                    modifier = Modifier.clickable { onQueueClick() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.QueueMusic, contentDescription = null, tint = AlmostBlack)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Queue", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AlmostBlack)
                }

                Row(
                    modifier = Modifier.clickable { onSleepClick() },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.Bedtime, contentDescription = null, tint = AlmostBlack)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Sleep", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AlmostBlack)
                }
            }
        }
    }
}