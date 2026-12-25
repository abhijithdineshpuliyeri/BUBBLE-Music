package com.example.musify.ui.screens.dna

import android.content.Intent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.musify.data.mock.MockData
import com.example.musify.ui.components.GlassPrimaryButton
import com.example.musify.ui.components.SongListItem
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
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun MusicDnaScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val dna = MockData.sampleMusicDna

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
                        Icon(imageVector = Icons.Default.Fingerprint, contentDescription = null, tint = AlmostBlack, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Music DNA Profile", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = AlmostBlack)
                }
            }
        }

        // DNA Personality Card + Share Button
        item {
            val cardShape = RoundedCornerShape(28.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(12.dp, cardShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                    .clip(cardShape)
                    .background(YellowLightLemon.copy(alpha = 0.9f))
                    .border(1.5.dp, PureWhite, cardShape)
                    .padding(20.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    if (dna.isSampleData) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(PureWhite.copy(alpha = 0.7f))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(text = "SAMPLE ANALYTICS DATA", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = SoftGrey)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    Text(text = dna.listeningPersonality, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = AlmostBlack)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = dna.personalityDescription, fontSize = 13.sp, color = SoftGrey, fontWeight = FontWeight.Medium)

                    Spacer(modifier = Modifier.height(16.dp))

                    GlassPrimaryButton(
                        text = "Share Music DNA",
                        icon = Icons.Default.Share,
                        onClick = {
                            val shareIntent = Intent().apply {
                                action = Intent.ACTION_SEND
                                putExtra(
                                    Intent.EXTRA_TEXT,
                                    "🌟 My BubbleMusic DNA: ${dna.listeningPersonality}\n" +
                                    "Primary Genre: ${dna.dominantGenre}\n" +
                                    "Total Listening Time: ${dna.formattedTotalTime}\n" +
                                    "Peak Hours: ${dna.activeHoursStart}:00 - ${dna.activeHoursEnd}:00"
                                )
                                type = "text/plain"
                            }
                            context.startActivity(Intent.createChooser(shareIntent, "Share Music DNA"))
                        }
                    )
                }
            }
        }

        // Key Stats Cards Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val statShape = RoundedCornerShape(20.dp)

                // Total Time Card
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .shadow(4.dp, statShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                        .clip(statShape)
                        .background(TranslucentCardBg)
                        .border(1.dp, TranslucentGlassBorder, statShape)
                        .padding(14.dp)
                ) {
                    Column {
                        Icon(imageVector = Icons.Default.AccessTime, contentDescription = null, tint = YellowWarm)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(text = "Total Listening", fontSize = 12.sp, color = SoftGrey)
                        Text(text = dna.formattedTotalTime, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
                    }
                }

                // Active Hours Card
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .shadow(4.dp, statShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                        .clip(statShape)
                        .background(TranslucentCardBg)
                        .border(1.dp, TranslucentGlassBorder, statShape)
                        .padding(14.dp)
                ) {
                    Column {
                        Icon(imageVector = Icons.Default.Fingerprint, contentDescription = null, tint = YellowWarm)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(text = "Peak Hours", fontSize = 12.sp, color = SoftGrey)
                        Text(text = "${dna.activeHoursStart}:00 - ${dna.activeHoursEnd}:00", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AlmostBlack)
                    }
                }
            }
        }

        // Audio Feature Radar Chart
        item {
            Text(text = "Audio Feature Fingerprint", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
            Spacer(modifier = Modifier.height(8.dp))

            val chartShape = RoundedCornerShape(24.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.2f)
                    .shadow(6.dp, chartShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                    .clip(chartShape)
                    .background(TranslucentCardBg)
                    .border(1.dp, TranslucentGlassBorder, chartShape)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                val values = listOf(dna.acousticness, dna.danceability, dna.energy, dna.valence, dna.instrumentalness)

                Canvas(modifier = Modifier.fillMaxSize()) {
                    val center = Offset(size.width / 2, size.height / 2)
                    val radius = size.minDimension / 2.6f
                    val angleStep = (2 * Math.PI / values.size).toFloat()

                    for (step in 1..3) {
                        val r = radius * (step / 3f)
                        drawCircle(color = Color(0x33000000), radius = r, center = center, style = Stroke(width = 1.dp.toPx()))
                    }

                    val path = Path()
                    values.forEachIndexed { i, valFraction ->
                        val angle = i * angleStep - Math.PI.toFloat() / 2
                        val r = radius * valFraction
                        val x = center.x + r * cos(angle)
                        val y = center.y + r * sin(angle)
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()

                    drawPath(path = path, color = Color(0x80FFD84D))
                    drawPath(path = path, color = Color(0xFFF5C928), style = Stroke(width = 2.dp.toPx()))
                }
            }
        }

        // Weekly Listening Trends Bar Chart
        item {
            Text(text = "Weekly Listening Trends (Minutes)", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
            Spacer(modifier = Modifier.height(8.dp))

            val barShape = RoundedCornerShape(20.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .shadow(4.dp, barShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                    .clip(barShape)
                    .background(TranslucentCardBg)
                    .border(1.dp, TranslucentGlassBorder, barShape)
                    .padding(16.dp)
            ) {
                val maxMinutes = dna.weeklyTrendsMinutes.maxOf { it.second }.coerceAtLeast(1)

                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    dna.weeklyTrendsMinutes.forEach { (day, mins) ->
                        val heightFraction = mins.toFloat() / maxMinutes

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Bottom,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.5f)
                                    .fillMaxHeight(heightFraction.coerceAtLeast(0.1f))
                                    .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                    .background(YellowWarm)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = day, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = AlmostBlack)
                        }
                    }
                }
            }
        }

        // Top Genres Breakdown
        item {
            Text(text = "Top Genre Fingerprint", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
            Spacer(modifier = Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                dna.topGenres.forEach { (genre, percentage) ->
                    val rowShape = RoundedCornerShape(16.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(rowShape)
                            .background(TranslucentCardBg)
                            .border(1.dp, TranslucentGlassBorder, rowShape)
                            .padding(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = genre, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = AlmostBlack)
                            Text(text = "$percentage%", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = YellowGolden)
                        }
                    }
                }
            }
        }

        // Top Songs of the Month
        item {
            Text(text = "Top Songs of the Month", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = AlmostBlack)
        }

        items(dna.topSongsOfMonth) { song ->
            SongListItem(
                song = song,
                onSongClick = {}
            )
        }
    }
}