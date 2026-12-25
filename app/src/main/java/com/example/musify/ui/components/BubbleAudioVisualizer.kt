package com.example.musify.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowWarm
import kotlinx.coroutines.delay

@Composable
fun BubbleAudioVisualizer(
    isPlaying: Boolean,
    modifier: Modifier = Modifier,
    barCount: Int = 7
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(36.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val delays = remember { listOf(0, 150, 300, 100, 250, 50, 200) }

        repeat(barCount) { index ->
            val heightFraction = remember { Animatable(0.2f) }

            LaunchedEffect(isPlaying) {
                if (isPlaying) {
                    delay(delays[index % delays.size].toLong())
                    while (true) {
                        val randomTarget = kotlin.random.Random.nextFloat() * 0.7f + 0.3f
                        heightFraction.animateTo(
                            targetValue = randomTarget,
                            animationSpec = tween(durationMillis = (300..600).random(), easing = FastOutSlowInEasing)
                        )
                    }
                } else {
                    heightFraction.animateTo(0.2f, animationSpec = tween(400))
                }
            }

            Box(
                modifier = Modifier
                    .width(6.dp)
                    .fillMaxHeight(heightFraction.value)
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (index % 2 == 0) YellowWarm else YellowGolden)
            )
        }
    }
}