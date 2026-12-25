package com.example.musify.ui.screens.verse

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.ui.components.GlassPrimaryButton
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.BgGradientStart
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowSoftPastel
import com.example.musify.ui.theme.YellowWarm
import com.example.musify.ui.theme.bubbleAppBackground
import kotlin.math.roundToInt

data class UniverseBubbleItem(
    val id: String,
    val title: String,
    val emoji: String,
    val initialX: Float,
    val initialY: Float,
    val sizeDp: Int = 100
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BubbleVerseScreen(
    onBackClick: () -> Unit,
    onNavigateToMood: () -> Unit = {},
    onNavigateToArtists: () -> Unit = {},
    onNavigateToPlaylists: () -> Unit = {},
    onNavigateToDiscover: () -> Unit = {},
    onNavigateToDna: () -> Unit = {},
    onNavigateToTrending: () -> Unit = {},
    onOpenSleepBubble: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var showMemoriesPreviewSheet by remember { mutableStateOf(false) }

    val initialBubbles = remember {
        listOf(
            UniverseBubbleItem("1", "My Mood", "😊", 50f, 40f, 110),
            UniverseBubbleItem("2", "My Artists", "🎤", 230f, 90f, 95),
            UniverseBubbleItem("3", "My Playlists", "🎵", 60f, 210f, 100),
            UniverseBubbleItem("4", "Discover Music", "✨", 220f, 260f, 115),
            UniverseBubbleItem("5", "Music Memories", "📻", 80f, 380f, 100),
            UniverseBubbleItem("6", "My Music DNA", "🧬", 230f, 420f, 105),
            UniverseBubbleItem("7", "Trending Music", "🔥", 60f, 540f, 110),
            UniverseBubbleItem("8", "Sleep & Relax", "🌙", 220f, 580f, 105)
        )
    }

    // Dynamic drag offsets for each sphere
    val offsets = remember {
        mutableStateListOf<Offset>().apply {
            initialBubbles.forEach { add(Offset(it.initialX, it.initialY)) }
        }
    }

    // Gentle Floating Animation
    val infiniteTransition = rememberInfiniteTransition(label = "verseFloat")
    val floatOffset1 by infiniteTransition.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(3500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float1"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .bubbleAppBackground()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // Header Bar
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
                        Icon(imageVector = Icons.Default.Public, contentDescription = null, tint = AlmostBlack, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(text = "BubbleVerse Universe", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AlmostBlack)
                        Text(text = "Interactive music discovery sphere matrix", fontSize = 11.sp, color = SoftGrey)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Subtitle Instruction
            Text(
                text = "✨ Drag spheres to align your music universe. Tap any sphere to open.",
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = SoftGrey,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Universe Interactive Canvas Container
            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                // Subtle Connecting Lines between related spheres
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val lineConnections = listOf(
                        0 to 3, // Mood <-> Discover
                        5 to 1, // DNA <-> Artists
                        7 to 0, // Sleep <-> Mood
                        6 to 3, // Trending <-> Discover
                        2 to 4  // Playlists <-> Memories
                    )

                    lineConnections.forEach { (startIdx, endIdx) ->
                        if (startIdx < offsets.size && endIdx < offsets.size) {
                            val startP = Offset(
                                x = (offsets[startIdx].x + initialBubbles[startIdx].sizeDp / 2).dp.toPx(),
                                y = (offsets[startIdx].y + initialBubbles[startIdx].sizeDp / 2).dp.toPx()
                            )
                            val endP = Offset(
                                x = (offsets[endIdx].x + initialBubbles[endIdx].sizeDp / 2).dp.toPx(),
                                y = (offsets[endIdx].y + initialBubbles[endIdx].sizeDp / 2).dp.toPx()
                            )
                            drawLine(
                                color = YellowGolden.copy(alpha = 0.35f),
                                start = startP,
                                end = endP,
                                strokeWidth = 2.dp.toPx()
                            )
                        }
                    }
                }

                // 8 Interactive Draggable Translucent Glass Spheres
                initialBubbles.forEachIndexed { index, bubble ->
                    val currentPos = offsets[index]
                    val animatedY = currentPos.y + if (index % 2 == 0) floatOffset1 else -floatOffset1
                    val sphereShape = CircleShape

                    Box(
                        modifier = Modifier
                            .offset { IntOffset(currentPos.x.dp.roundToPx(), animatedY.dp.roundToPx()) }
                            .size(bubble.sizeDp.dp)
                            .shadow(12.dp, sphereShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                            .clip(sphereShape)
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        YellowLightLemon.copy(alpha = 0.50f),
                                        YellowSoftPastel.copy(alpha = 0.50f)
                                    )
                                )
                            )
                            .border(1.5.dp, PureWhite.copy(alpha = 0.60f), sphereShape)
                            .pointerInput(index) {
                                detectDragGestures { change, dragAmount ->
                                    change.consume()
                                    offsets[index] = Offset(
                                        x = (offsets[index].x + dragAmount.x / density).coerceIn(-20f, 260f),
                                        y = (offsets[index].y + dragAmount.y / density).coerceIn(-10f, 620f)
                                    )
                                }
                            }
                            .clickable {
                                when (bubble.id) {
                                    "1" -> onNavigateToMood()
                                    "2" -> onNavigateToArtists()
                                    "3" -> onNavigateToPlaylists()
                                    "4" -> onNavigateToDiscover()
                                    "5" -> showMemoriesPreviewSheet = true
                                    "6" -> onNavigateToDna()
                                    "7" -> onNavigateToTrending()
                                    "8" -> onOpenSleepBubble()
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Text(text = bubble.emoji, fontSize = (bubble.sizeDp / 4).sp)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = bubble.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = (bubble.sizeDp / 8).sp,
                                color = AlmostBlack,
                                textAlign = TextAlign.Center,
                                lineHeight = 12.sp
                            )
                        }
                    }
                }
            }
        }

        // Music Memories Preview Sheet
        if (showMemoriesPreviewSheet) {
            ModalBottomSheet(
                onDismissRequest = { showMemoriesPreviewSheet = false },
                sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
                containerColor = BgGradientStart,
                scrimColor = AlmostBlack.copy(alpha = 0.4f),
                shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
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
                                Icon(imageVector = Icons.Default.History, contentDescription = null, tint = AlmostBlack)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(text = "Music Memories", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AlmostBlack)
                        }

                        IconButton(onClick = { showMemoriesPreviewSheet = false }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = AlmostBlack)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(text = "📻 Time Capsule Memories", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Revisit tracks you listened to on this day last year, golden sunset moments, and seasonal listening capsules.",
                        fontSize = 13.sp,
                        color = SoftGrey,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    GlassPrimaryButton(
                        text = "Generate Memory Capsule",
                        onClick = {
                            onNavigateToDiscover()
                            showMemoriesPreviewSheet = false
                        }
                    )
                }
            }
        }
    }
}