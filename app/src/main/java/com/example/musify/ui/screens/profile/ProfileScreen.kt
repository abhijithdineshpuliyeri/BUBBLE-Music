package com.example.musify.ui.screens.profile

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Equalizer
import androidx.compose.material.icons.filled.HighQuality
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.data.model.AudioQuality
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentCardBg
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowWarm
import com.example.musify.ui.theme.bubbleAppBackground

@Composable
fun ProfileScreen(
    currentQuality: AudioQuality,
    onQualitySelected: (AudioQuality) -> Unit,
    onEqualizerClick: () -> Unit = {},
    onNavigateToDna: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var isGaplessEnabled by remember { mutableStateOf(true) }
    var isCrossfadeEnabled by remember { mutableStateOf(false) }
    var isNotificationsEnabled by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .bubbleAppBackground(),
        contentPadding = PaddingValues(top = 20.dp, bottom = 180.dp, start = 20.dp, end = 20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. User Profile Header Card
        item {
            val cardShape = RoundedCornerShape(28.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(10.dp, cardShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                    .clip(cardShape)
                    .background(YellowLightLemon)
                    .border(1.5.dp, PureWhite, cardShape)
                    .padding(20.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(68.dp)
                            .clip(CircleShape)
                            .background(YellowWarm)
                            .border(2.dp, PureWhite, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = AlmostBlack, modifier = Modifier.size(36.dp))
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "Alex Rivera", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AlmostBlack)
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(imageVector = Icons.Default.Star, contentDescription = "VIP", tint = YellowGolden, modifier = Modifier.size(18.dp))
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "alex.rivera@bubblemusic.io", fontSize = 13.sp, color = SoftGrey)
                        Spacer(modifier = Modifier.height(6.dp))

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(YellowWarm)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(text = "BubbleMusic Gold Member", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = AlmostBlack)
                        }
                    }
                }
            }
        }

        // 1.5 Music DNA Launcher Card
        item {
            val dnaCardShape = RoundedCornerShape(22.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, dnaCardShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                    .clip(dnaCardShape)
                    .background(YellowWarm.copy(alpha = 0.85f))
                    .border(1.5.dp, PureWhite, dnaCardShape)
                    .clickable { onNavigateToDna() }
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(text = "View Your Music DNA 🧬", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AlmostBlack)
                        Text(text = "Personalized taste analytics & listening trends", fontSize = 12.sp, color = SoftGrey)
                    }
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(PureWhite),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "➔", fontWeight = FontWeight.Bold, color = AlmostBlack)
                    }
                }
            }
        }

        // 2. Audio Quality Settings
        item {
            SettingsSection(title = "Audio Streaming Quality", icon = Icons.Default.HighQuality) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    AudioQuality.entries.forEach { quality ->
                        val isSelected = currentQuality == quality
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(if (isSelected) YellowLightLemon.copy(alpha = 0.8f) else PureWhite.copy(alpha = 0.5f))
                                .border(1.dp, if (isSelected) YellowWarm else TranslucentGlassBorder, RoundedCornerShape(16.dp))
                                .clickable { onQualitySelected(quality) }
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(text = quality.label, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = AlmostBlack)
                                Text(text = quality.detail, fontSize = 12.sp, color = SoftGrey)
                            }
                            RadioButton(
                                selected = isSelected,
                                onClick = { onQualitySelected(quality) },
                                colors = RadioButtonDefaults.colors(selectedColor = YellowWarm, unselectedColor = SoftGrey)
                            )
                        }
                    }
                }
            }
        }

        // 3. Playback Settings
        item {
            SettingsSection(title = "Playback Preferences", icon = Icons.Default.Equalizer) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SettingInfoClickableRow(
                        title = "Equalizer & Sound Effects",
                        subtitle = "5-band custom DSP & Bass Boost",
                        onClick = onEqualizerClick
                    )
                    SettingSwitchRow(
                        title = "Gapless Playback",
                        subtitle = "Smooth seamless transitions between songs",
                        isChecked = isGaplessEnabled,
                        onCheckedChange = { isGaplessEnabled = it }
                    )
                    SettingSwitchRow(
                        title = "Crossfade Tracks",
                        subtitle = "Fade out ending song while fading in next",
                        isChecked = isCrossfadeEnabled,
                        onCheckedChange = { isCrossfadeEnabled = it }
                    )
                }
            }
        }

        // 4. Notifications & Theme
        item {
            SettingsSection(title = "App Preferences", icon = Icons.Default.Palette) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SettingSwitchRow(
                        title = "Push Notifications",
                        subtitle = "New song releases & playlist updates",
                        isChecked = isNotificationsEnabled,
                        onCheckedChange = { isNotificationsEnabled = it }
                    )
                    SettingInfoRow(title = "Theme Identity", value = "Liquid Yellow Glassmorphism")
                }
            }
        }

        // 5. About Section
        item {
            SettingsSection(title = "About BubbleMusic", icon = Icons.Default.Info) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SettingInfoRow(title = "App Version", value = "v1.0.0 (Phase 1 Frontend)")
                    SettingInfoRow(title = "Design System", value = "Compose Glassmorphism 3.0")
                    SettingInfoRow(title = "Architecture", value = "MVVM + StateFlow Flowables")
                }
            }
        }
    }
}

@Composable
private fun SettingsSection(
    title: String,
    icon: ImageVector,
    content: @Composable () -> Unit
) {
    val sectionShape = RoundedCornerShape(24.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, sectionShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
            .clip(sectionShape)
            .background(TranslucentCardBg)
            .border(1.dp, TranslucentGlassBorder, sectionShape)
            .padding(18.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = icon, contentDescription = null, tint = YellowWarm)
                Spacer(modifier = Modifier.width(10.dp))
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = AlmostBlack)
            }
            Spacer(modifier = Modifier.height(14.dp))
            content()
        }
    }
}

@Composable
private fun SettingSwitchRow(
    title: String,
    subtitle: String,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(PureWhite.copy(alpha = 0.5f))
            .border(1.dp, TranslucentGlassBorder, RoundedCornerShape(16.dp))
            .padding(horizontal = 14.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = AlmostBlack)
            Text(text = subtitle, fontSize = 11.sp, color = SoftGrey)
        }
        Switch(
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = AlmostBlack,
                checkedTrackColor = YellowWarm,
                uncheckedThumbColor = SoftGrey,
                uncheckedTrackColor = PureWhite
            )
        )
    }
}

@Composable
private fun SettingInfoClickableRow(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(YellowLightLemon.copy(alpha = 0.8f))
            .border(1.dp, YellowWarm, RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = AlmostBlack)
            Text(text = subtitle, fontSize = 11.sp, color = SoftGrey)
        }
        Icon(
            imageVector = Icons.Default.Equalizer,
            contentDescription = null,
            tint = AlmostBlack
        )
    }
}

@Composable
private fun SettingInfoRow(
    title: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(PureWhite.copy(alpha = 0.5f))
            .border(1.dp, TranslucentGlassBorder, RoundedCornerShape(16.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = AlmostBlack)
        Text(text = value, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = SoftGrey)
    }
}