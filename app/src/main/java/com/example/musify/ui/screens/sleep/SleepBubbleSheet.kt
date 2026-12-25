package com.example.musify.ui.screens.sleep

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.data.mock.MockData
import com.example.musify.player.SleepTimerManager
import com.example.musify.ui.components.CompactPlaylistListItem
import com.example.musify.ui.components.GlassPrimaryButton
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.BgGradientStart
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowWarm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SleepBubbleSheet(
    activeTimerMinutes: Int,
    onStartTimer: (Int) -> Unit,
    onCancelTimer: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val remainingSeconds by SleepTimerManager.remainingSeconds.collectAsState()
    val totalSeconds by SleepTimerManager.totalSeconds.collectAsState()
    val isPaused by SleepTimerManager.isPaused.collectAsState()

    val timerPresets = listOf(15, 30, 45, 60, 90)
    var selectedPreset by remember { mutableStateOf(if (activeTimerMinutes > 0) activeTimerMinutes else 30) }

    val mockSoundscapes = listOf(
        "[Mock Audio] Gentle Rain 🌧️",
        "[Mock Audio] Ocean Waves 🌊",
        "[Mock Audio] Night Forest 🌲",
        "[Mock Audio] Deep White Noise 📻"
    )
    var selectedSoundscape by remember { mutableStateOf(mockSoundscapes.first()) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = BgGradientStart,
        scrimColor = AlmostBlack.copy(alpha = 0.4f),
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 12.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(YellowWarm)
                            .border(1.dp, PureWhite, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.Default.Bedtime, contentDescription = null, tint = AlmostBlack)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "SleepBubble Experience", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AlmostBlack)
                        Text(text = "Real fading sleep timer & relaxation audio", fontSize = 12.sp, color = SoftGrey)
                    }
                }

                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = AlmostBlack)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Large Circular Countdown Timer Ring
            if (remainingSeconds > 0) {
                val progressFraction = if (totalSeconds > 0) remainingSeconds.toFloat() / totalSeconds else 0f
                val animatedProgress by animateFloatAsState(targetValue = progressFraction, animationSpec = tween(500), label = "circleRing")

                val mins = remainingSeconds / 60
                val secs = remainingSeconds % 60

                val circleShape = RoundedCornerShape(24.dp)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(8.dp, circleShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                        .clip(circleShape)
                        .background(YellowLightLemon.copy(alpha = 0.90f))
                        .border(1.5.dp, PureWhite, circleShape)
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(140.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                drawArc(
                                    color = Color(0x33000000),
                                    startAngle = -90f,
                                    sweepAngle = 360f,
                                    useCenter = false,
                                    style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
                                )
                                drawArc(
                                    color = Color(0xFFF5C928),
                                    startAngle = -90f,
                                    sweepAngle = 360f * animatedProgress,
                                    useCenter = false,
                                    style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
                                )
                            }

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "%02d:%02d".format(mins, secs),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 28.sp,
                                    color = AlmostBlack
                                )
                                Text(
                                    text = if (isPaused) "PAUSED" else "SLEEP TIMER",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SoftGrey
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Pause, Resume, Stop Controls
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            GlassPrimaryButton(
                                text = if (isPaused) "Resume" else "Pause",
                                icon = if (isPaused) Icons.Default.PlayArrow else Icons.Default.Pause,
                                onClick = {
                                    if (isPaused) SleepTimerManager.resumeTimer()
                                    else SleepTimerManager.pauseTimer()
                                }
                            )

                            GlassPrimaryButton(
                                text = "Cancel Timer",
                                icon = Icons.Default.Stop,
                                backgroundColor = PureWhite,
                                onClick = {
                                    SleepTimerManager.cancelTimer()
                                    onCancelTimer()
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // Presets
            Text(text = "Sleep Duration Presets", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = SoftGrey)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(timerPresets) { mins ->
                    val isSelected = selectedPreset == mins
                    val chipBg by animateColorAsState(
                        targetValue = if (isSelected) YellowWarm else PureWhite.copy(alpha = 0.8f),
                        label = "sleepTimerBg"
                    )

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(18.dp))
                            .background(chipBg)
                            .border(1.dp, if (isSelected) PureWhite else TranslucentGlassBorder, RoundedCornerShape(18.dp))
                            .clickable { selectedPreset = mins }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(text = "$mins mins", fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium, fontSize = 14.sp, color = AlmostBlack)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Labeled Mock Audio Options
            Text(text = "Ambient Sleep Soundscapes", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = SoftGrey)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(mockSoundscapes) { scape ->
                    val isSelected = selectedSoundscape == scape
                    val chipBg by animateColorAsState(
                        targetValue = if (isSelected) YellowWarm else PureWhite.copy(alpha = 0.8f),
                        label = "scapeBg"
                    )

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(18.dp))
                            .background(chipBg)
                            .border(1.dp, if (isSelected) PureWhite else TranslucentGlassBorder, RoundedCornerShape(18.dp))
                            .clickable { selectedSoundscape = scape }
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    ) {
                        Text(text = scape, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium, fontSize = 13.sp, color = AlmostBlack)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Sleep Playlists
            Text(text = "Recommended Sleep Playlists", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = SoftGrey)
            Spacer(modifier = Modifier.height(8.dp))
            CompactPlaylistListItem(
                playlist = MockData.samplePlaylists.first(),
                onPlaylistClick = {}
            )

            Spacer(modifier = Modifier.height(20.dp))

            GlassPrimaryButton(
                text = "Start $selectedPreset Min Sleep Timer",
                icon = Icons.Default.NightsStay,
                onClick = {
                    SleepTimerManager.startTimer(selectedPreset) {
                        // Sleep timer callback
                    }
                    onStartTimer(selectedPreset)
                    onDismiss()
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}