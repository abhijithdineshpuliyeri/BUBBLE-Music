package com.example.musify.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.BgGradientStart
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowWarm

data class AppNotification(
    val id: String,
    val title: String,
    val message: String,
    val timestamp: String,
    val icon: ImageVector = Icons.Default.MusicNote
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsSheet(
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val notifications = listOf(
        AppNotification("n1", "New Release Drop! 🎵", "Aura & The Bubbles released their new single 'Liquid Sunset'. Listen now!", "10m ago", Icons.Default.MusicNote),
        AppNotification("n2", "Weekly Discover Mix Ready ✨", "We curated 25 translucent chill tracks based on your recent listening.", "2h ago", Icons.Default.Star),
        AppNotification("n3", "BubbleMusic Gold Unlocked 🌟", "Enjoy high quality 320kbps streaming & custom equalizer DSP.", "1d ago", Icons.Default.Notifications)
    )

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
                .padding(20.dp)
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
                        Icon(imageVector = Icons.Default.Notifications, contentDescription = null, tint = AlmostBlack)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Notifications", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AlmostBlack)
                        Text(text = "Music alerts & release updates", fontSize = 12.sp, color = SoftGrey)
                    }
                }

                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = AlmostBlack)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(notifications) { notif ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(YellowLightLemon.copy(alpha = 0.85f))
                            .border(1.dp, PureWhite, RoundedCornerShape(18.dp))
                            .padding(14.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(YellowWarm)
                                .border(1.dp, PureWhite, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(imageVector = notif.icon, contentDescription = null, tint = AlmostBlack, modifier = Modifier.size(20.dp))
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = notif.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = AlmostBlack)
                                Text(text = notif.timestamp, fontSize = 11.sp, color = SoftGrey)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = notif.message, fontSize = 12.sp, color = SoftGrey)
                        }
                    }
                }
            }
        }
    }
}