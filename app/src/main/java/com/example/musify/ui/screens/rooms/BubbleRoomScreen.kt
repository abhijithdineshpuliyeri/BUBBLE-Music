package com.example.musify.ui.screens.rooms

import android.content.Intent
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.musify.data.mock.MockData
import com.example.musify.data.model.BubbleRoom
import com.example.musify.data.model.RoomParticipant
import com.example.musify.data.model.Song
import com.example.musify.ui.components.GlassPrimaryButton
import com.example.musify.ui.components.SongListItem
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.BgGradientStart
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentCardBg
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowWarm
import com.example.musify.ui.theme.bubbleAppBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BubbleRoomScreen(
    room: BubbleRoom,
    onBackClick: () -> Unit,
    onSongClick: (Song, List<Song>) -> Unit,
    currentPlayingSong: Song? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var chatReaction by remember { mutableStateOf("🔥 Beats are flowing!") }
    var showSuggestSongSheet by remember { mutableStateOf(false) }

    val sharedSongs = remember { mutableStateOf(MockData.sampleSongs.take(4)) }
    val votesMap = remember { mutableStateMapOf<String, Int>() }

    val participants = remember {
        listOf(
            RoomParticipant("p1", room.hostName, room.hostAvatarUrl, isHost = true),
            RoomParticipant("p2", "Sophia Chen", "https://images.unsplash.com/photo-1517841905240-472988babdf9?w=500&auto=format&fit=crop&q=80"),
            RoomParticipant("p3", "Marcus Vance", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=500&auto=format&fit=crop&q=80")
        )
    }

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
                        Icon(imageVector = Icons.Default.Groups, contentDescription = null, tint = AlmostBlack, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Bubble Room", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = AlmostBlack)
                }
            }
        }

        // Room Hero Card with Simulation Badge & Room Code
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
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(PureWhite.copy(alpha = 0.7f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(text = "DEMO SIMULATED ROOM • CODE: ${room.roomCode}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = SoftGrey)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(text = room.roomName, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = AlmostBlack)
                    Text(text = "Host: ${room.hostName} • ${participants.size} Connected Participants", fontSize = 13.sp, color = SoftGrey)

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        GlassPrimaryButton(
                            text = "Invite Friends",
                            icon = Icons.Default.Share,
                            onClick = {
                                val shareIntent = Intent().apply {
                                    action = Intent.ACTION_SEND
                                    putExtra(Intent.EXTRA_TEXT, "Join my Bubble Room '${room.roomName}' on BubbleMusic using Code: ${room.roomCode}")
                                    type = "text/plain"
                                }
                                context.startActivity(Intent.createChooser(shareIntent, "Invite to Room"))
                            }
                        )

                        GlassPrimaryButton(
                            text = "Leave Room",
                            icon = Icons.AutoMirrored.Filled.ExitToApp,
                            backgroundColor = PureWhite,
                            onClick = onBackClick
                        )
                    }
                }
            }
        }

        // Floating Glass Participant Cards
        item {
            Text(text = "Room Participants", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(participants) { part ->
                    val partShape = RoundedCornerShape(20.dp)
                    Box(
                        modifier = Modifier
                            .width(110.dp)
                            .shadow(4.dp, partShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                            .clip(partShape)
                            .background(TranslucentCardBg)
                            .border(1.dp, TranslucentGlassBorder, partShape)
                            .padding(10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            AsyncImage(
                                model = part.avatarUrl,
                                contentDescription = part.name,
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(CircleShape)
                                    .border(1.5.dp, YellowWarm, CircleShape),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = part.name, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = AlmostBlack, maxLines = 1)
                            if (part.isHost) {
                                Text(text = "HOST 👑", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = YellowGolden)
                            }
                        }
                    }
                }
            }
        }

        // Live Reaction Emoji Bar
        item {
            Text(text = "Live Reactions & Chat", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf("🔥", "❤️", "🎵", "👏", "🥳").forEach { emoji ->
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(TranslucentCardBg)
                            .border(1.dp, TranslucentGlassBorder, CircleShape)
                            .clickable { chatReaction = "$emoji Reacted by Alex!" },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = emoji, fontSize = 20.sp)
                    }
                }
            }
        }

        // Shared Queue Header & Suggest Button
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Shared Room Queue", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
                GlassPrimaryButton(
                    text = "Suggest Song",
                    icon = Icons.Default.Add,
                    onClick = { showSuggestSongSheet = true }
                )
            }
        }

        // Shared Queue Items with Upvoting
        items(sharedSongs.value) { song ->
            val voteCount = votesMap[song.id] ?: 0
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    SongListItem(
                        song = song,
                        isPlayingCurrent = song.id == currentPlayingSong?.id,
                        onSongClick = { onSongClick(song, sharedSongs.value) }
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Upvote Button
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(YellowLightLemon)
                        .border(1.dp, YellowWarm, RoundedCornerShape(16.dp))
                        .clickable { votesMap[song.id] = voteCount + 1 }
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.ThumbUp, contentDescription = "Vote", tint = AlmostBlack, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "+$voteCount", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = AlmostBlack)
                    }
                }
            }
        }
    }

    // Suggest Song Picker Sheet
    if (showSuggestSongSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSuggestSongSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = BgGradientStart,
            scrimColor = AlmostBlack.copy(alpha = 0.4f),
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(text = "Suggest a Song to Room", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AlmostBlack)
                Spacer(modifier = Modifier.height(14.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(MockData.sampleSongs) { song ->
                        SongListItem(
                            song = song,
                            onSongClick = {
                                sharedSongs.value = sharedSongs.value + song
                                showSuggestSongSheet = false
                            }
                        )
                    }
                }
            }
        }
    }
}