package com.example.musify.ui.screens.ai

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.data.model.Song
import com.example.musify.data.repository.AiChatMessage
import com.example.musify.data.repository.LocalBubbleAIRepository
import com.example.musify.ui.components.GlassPrimaryButton
import com.example.musify.ui.components.SongListItem
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.BgGradientStart
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentCardBg
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowSoftPastel
import com.example.musify.ui.theme.YellowWarm
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BubbleAiModal(
    currentSong: Song?,
    onPlaySongs: (List<Song>) -> Unit,
    onAddToQueue: (List<Song>) -> Unit,
    onSavePlaylist: (String, List<Song>) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val repository = remember { LocalBubbleAIRepository() }
    val listState = rememberLazyListState()

    var promptInput by remember { mutableStateOf("") }
    var isThinking by remember { mutableStateOf(false) }

    val messages = remember {
        mutableStateListOf(
            AiChatMessage(
                id = "ai_welcome",
                text = "Hello! I'm Bubble AI 🌟 How can I tune your music experience today?",
                isUser = false
            )
        )
    }

    val suggestedPrompts = listOf(
        "Play relaxing music 🍵",
        "Find songs similar to current song ✨",
        "Recommend underrated music 🌟",
        "Create a rainy evening playlist 🌧️",
        "Find songs based on listening history 🧬",
        "Recommend songs for a road trip 🚗",
        "More music from favorite artist 🎤"
    )

    fun submitPrompt(promptText: String) {
        if (promptText.isBlank() || isThinking) return

        messages.add(
            AiChatMessage(
                id = "user_${System.currentTimeMillis()}",
                text = promptText,
                isUser = true
            )
        )
        promptInput = ""
        isThinking = true

        scope.launch {
            listState.animateScrollToItem(messages.size - 1)
            repository.processPrompt(promptText, currentSong).collectLatest { aiResponse ->
                messages.add(aiResponse)
                isThinking = false
                listState.animateScrollToItem(messages.size - 1)
            }
        }
    }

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
                .fillMaxHeight(0.85f)
                .padding(horizontal = 20.dp, vertical = 8.dp)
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
                        Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = AlmostBlack)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Bubble AI Assistant", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AlmostBlack)
                        Text(text = "Conversational music intelligence", fontSize = 12.sp, color = SoftGrey)
                    }
                }

                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = AlmostBlack)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Suggested Prompts Horizontal Row
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(suggestedPrompts) { prompt ->
                    val chipShape = RoundedCornerShape(16.dp)
                    Box(
                        modifier = Modifier
                            .clip(chipShape)
                            .background(YellowLightLemon.copy(alpha = 0.85f))
                            .border(1.dp, YellowWarm, chipShape)
                            .clickable { submitPrompt(prompt) }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(text = prompt, fontWeight = FontWeight.Medium, fontSize = 12.sp, color = AlmostBlack)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Conversational Chat Messages
            LazyColumn(
                state = listState,
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                items(messages) { msg ->
                    if (msg.isUser) {
                        // User Glass Bubble (Right aligned)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            val bubbleShape = RoundedCornerShape(topStart = 18.dp, topEnd = 4.dp, bottomStart = 18.dp, bottomEnd = 18.dp)
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.8f)
                                    .clip(bubbleShape)
                                    .background(PureWhite.copy(alpha = 0.85f))
                                    .border(1.dp, TranslucentGlassBorder, bubbleShape)
                                    .padding(12.dp)
                            ) {
                                Text(text = msg.text, fontSize = 14.sp, color = AlmostBlack)
                            }
                        }
                    } else {
                        // Assistant Soft Yellow Glass Bubble (Left aligned)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Start
                        ) {
                            val bubbleShape = RoundedCornerShape(topStart = 4.dp, topEnd = 18.dp, bottomStart = 18.dp, bottomEnd = 18.dp)
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth(0.9f)
                                    .clip(bubbleShape)
                                    .background(YellowLightLemon.copy(alpha = 0.90f))
                                    .border(1.dp, PureWhite, bubbleShape)
                                    .padding(14.dp)
                            ) {
                                Text(text = msg.text, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = AlmostBlack)

                                // Inline Music Recommendation Cards
                                if (msg.recommendedSongs.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        msg.recommendedSongs.forEach { song ->
                                            SongListItem(
                                                song = song,
                                                onSongClick = { onPlaySongs(listOf(song)) }
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(10.dp))

                                    // Actions Toolbar (Play All, Add Queue, Save Playlist)
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        GlassPrimaryButton(
                                            text = "Play All",
                                            icon = Icons.Default.PlayArrow,
                                            onClick = { onPlaySongs(msg.recommendedSongs) }
                                        )

                                        GlassPrimaryButton(
                                            text = "Add Queue",
                                            icon = Icons.AutoMirrored.Filled.QueueMusic,
                                            backgroundColor = PureWhite,
                                            onClick = { onAddToQueue(msg.recommendedSongs) }
                                        )

                                        if (msg.createdPlaylistName != null) {
                                            GlassPrimaryButton(
                                                text = "Save",
                                                icon = Icons.Default.BookmarkAdd,
                                                backgroundColor = PureWhite,
                                                onClick = { onSavePlaylist(msg.createdPlaylistName, msg.recommendedSongs) }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (isThinking) {
                    item {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(YellowLightLemon)
                                    .padding(10.dp)
                            ) {
                                Text(text = "Bubble AI is tuning recommendations... 🎵", fontSize = 12.sp, color = SoftGrey)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Text Prompt Input Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(PureWhite.copy(alpha = 0.85f))
                    .border(1.dp, TranslucentGlassBorder, RoundedCornerShape(20.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicTextField(
                    value = promptInput,
                    onValueChange = { promptInput = it },
                    modifier = Modifier.weight(1f),
                    textStyle = TextStyle(color = AlmostBlack, fontSize = 14.sp),
                    cursorBrush = SolidColor(AlmostBlack),
                    decorationBox = { inner ->
                        if (promptInput.isEmpty()) {
                            Text(text = "Ask Bubble AI music assistant...", color = SoftGrey, fontSize = 13.sp)
                        }
                        inner()
                    }
                )

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(YellowWarm)
                        .clickable { submitPrompt(promptInput) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = AlmostBlack, modifier = Modifier.size(18.dp))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}