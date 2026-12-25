package com.example.musify.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Custom Modifier for BubbleMusic signature Glassmorphic aesthetic
 * configured to exact 50% transparency level.
 */
fun Modifier.glassmorphic(
    backgroundColor: Color = TranslucentCardBg,
    borderColor: Color = TranslucentGlassBorder,
    borderWidth: Dp = 1.dp,
    shape: Shape = RoundedCornerShape(24.dp),
    elevation: Dp = 8.dp
): Modifier = this
    .shadow(
        elevation = elevation,
        shape = shape,
        clip = false,
        ambientColor = SoftGlassShadow,
        spotColor = SoftGlassShadow
    )
    .clip(shape)
    .background(backgroundColor)
    .border(
        width = borderWidth,
        color = borderColor,
        shape = shape
    )

/**
 * Custom Modifier for 50% transparency Yellow Glass surfaces.
 */
fun Modifier.yellowGlassmorphic(
    shape: Shape = RoundedCornerShape(24.dp),
    elevation: Dp = 10.dp
): Modifier = this
    .shadow(
        elevation = elevation,
        shape = shape,
        clip = false,
        ambientColor = SoftGlassShadow,
        spotColor = SoftGlassShadow
    )
    .clip(shape)
    .background(
        brush = Brush.verticalGradient(
            colors = listOf(
                YellowLightLemon.copy(alpha = 0.50f),
                YellowSoftPastel.copy(alpha = 0.50f)
            )
        )
    )
    .border(
        width = 1.5.dp,
        color = PureWhite.copy(alpha = 0.60f),
        shape = shape
    )

/**
 * Standard app background brush for screens.
 */
fun Modifier.bubbleAppBackground(): Modifier = this.background(
    brush = Brush.verticalGradient(
        colors = listOf(
            BgGradientStart,
            BgGradientMiddle,
            BgGradientEnd
        )
    )
)