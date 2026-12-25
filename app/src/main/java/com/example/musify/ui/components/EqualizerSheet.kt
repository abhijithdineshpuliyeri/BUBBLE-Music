package com.example.musify.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Equalizer
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.BgGradientStart
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowWarm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EqualizerSheet(
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val presets = listOf("Flat", "Bass Boost", "Electronic", "Acoustic", "Vocal")
    var selectedPreset by remember { mutableStateOf("Bass Boost") }

    var band60Hz by remember { mutableFloatStateOf(0.7f) }
    var band230Hz by remember { mutableFloatStateOf(0.5f) }
    var band910Hz by remember { mutableFloatStateOf(0.3f) }
    var band3k6Hz by remember { mutableFloatStateOf(0.6f) }
    var band14kHz by remember { mutableFloatStateOf(0.8f) }
    var bassBoostLevel by remember { mutableFloatStateOf(0.8f) }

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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(YellowWarm)
                            .border(1.dp, PureWhite, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.Default.Equalizer, contentDescription = null, tint = AlmostBlack)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Equalizer & Sound", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = AlmostBlack)
                        Text(text = "BubbleAudio Custom DSP Engine", fontSize = 12.sp, color = SoftGrey)
                    }
                }

                IconButton(onClick = onDismiss) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = AlmostBlack)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Presets row
            Text(text = "Presets", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = SoftGrey)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(presets) { preset ->
                    val isSelected = selectedPreset == preset
                    val chipBg by animateColorAsState(
                        targetValue = if (isSelected) YellowWarm else PureWhite.copy(alpha = 0.8f),
                        label = "presetBg"
                    )

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(18.dp))
                            .background(chipBg)
                            .border(1.dp, if (isSelected) PureWhite else TranslucentGlassBorder, RoundedCornerShape(18.dp))
                            .clickable { selectedPreset = preset }
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Text(text = preset, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium, fontSize = 13.sp, color = AlmostBlack)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Frequency Bands
            Text(text = "Frequency Tuning", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = SoftGrey)
            Spacer(modifier = Modifier.height(10.dp))

            val bands = listOf("60Hz" to band60Hz, "230Hz" to band230Hz, "910Hz" to band910Hz, "3.6kHz" to band3k6Hz, "14kHz" to band14kHz)
            bands.forEach { (label, valState) ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = label, modifier = Modifier.width(60.dp), fontWeight = FontWeight.Bold, fontSize = 12.sp, color = AlmostBlack)
                    Slider(
                        value = valState,
                        onValueChange = { newVal ->
                            when (label) {
                                "60Hz" -> band60Hz = newVal
                                "230Hz" -> band230Hz = newVal
                                "910Hz" -> band910Hz = newVal
                                "3.6kHz" -> band3k6Hz = newVal
                                "14kHz" -> band14kHz = newVal
                            }
                        },
                        modifier = Modifier.weight(1f),
                        colors = SliderDefaults.colors(thumbColor = YellowGolden, activeTrackColor = YellowWarm)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Bass Boost Slider
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Bass Boost", modifier = Modifier.width(90.dp), fontWeight = FontWeight.Bold, fontSize = 13.sp, color = AlmostBlack)
                Slider(
                    value = bassBoostLevel,
                    onValueChange = { bassBoostLevel = it },
                    modifier = Modifier.weight(1f),
                    colors = SliderDefaults.colors(thumbColor = YellowGolden, activeTrackColor = YellowWarm)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}