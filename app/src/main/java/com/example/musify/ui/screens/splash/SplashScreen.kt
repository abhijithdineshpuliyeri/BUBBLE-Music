package com.example.musify.ui.screens.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BubbleChart
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.BgGradientEnd
import com.example.musify.ui.theme.BgGradientMiddle
import com.example.musify.ui.theme.BgGradientStart
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowSoftPastel
import com.example.musify.ui.theme.YellowWarm
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    val logoScale = remember { Animatable(0.4f) }
    val logoAlpha = remember { Animatable(0f) }

    val infiniteTransition = rememberInfiniteTransition(label = "bubbleFloat")
    val bubbleOffsetY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -30f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bubbleOffset"
    )

    LaunchedEffect(Unit) {
        logoAlpha.animateTo(1f, animationSpec = tween(800))
        logoScale.animateTo(1.0f, animationSpec = tween(900, easing = FastOutSlowInEasing))
        delay(1600L)
        onSplashFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        BgGradientStart,
                        BgGradientMiddle,
                        BgGradientEnd
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Floating Translucent Glass Background Bubbles
        Box(
            modifier = Modifier
                .offset { IntOffset(x = -120, y = -250 + bubbleOffsetY.toInt()) }
                .size(180.dp)
                .clip(CircleShape)
                .background(YellowSoftPastel.copy(alpha = 0.45f))
                .border(1.5.dp, PureWhite.copy(alpha = 0.6f), CircleShape)
        )

        Box(
            modifier = Modifier
                .offset { IntOffset(x = 140, y = 220 - bubbleOffsetY.toInt()) }
                .size(150.dp)
                .clip(CircleShape)
                .background(YellowWarm.copy(alpha = 0.35f))
                .border(1.5.dp, PureWhite.copy(alpha = 0.7f), CircleShape)
        )

        // Center Glassmorphic Logo Container
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .scale(logoScale.value)
                .alpha(logoAlpha.value)
        ) {
            val cardShape = RoundedCornerShape(36.dp)
            Box(
                modifier = Modifier
                    .size(130.dp)
                    .shadow(16.dp, cardShape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
                    .clip(cardShape)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                YellowLightLemon.copy(alpha = 0.95f),
                                YellowWarm.copy(alpha = 0.85f)
                            )
                        )
                    )
                    .border(2.dp, PureWhite, cardShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.MusicNote,
                    contentDescription = "BubbleMusic Logo",
                    tint = AlmostBlack,
                    modifier = Modifier.size(64.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "BubbleMusic",
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                color = AlmostBlack,
                letterSpacing = (-0.5).sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Liquid Glass Sound Experience",
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                color = SoftGrey
            )
        }
    }
}