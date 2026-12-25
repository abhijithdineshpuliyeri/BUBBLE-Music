package com.example.musify.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.musify.ui.theme.TranslucentCardBg
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.glassmorphic
import com.example.musify.ui.theme.yellowGlassmorphic

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    backgroundColor: Color = TranslucentCardBg,
    borderColor: Color = TranslucentGlassBorder,
    borderWidth: Dp = 1.dp,
    shape: Shape = RoundedCornerShape(24.dp),
    elevation: Dp = 8.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val glassModifier = modifier
        .glassmorphic(
            backgroundColor = backgroundColor,
            borderColor = borderColor,
            borderWidth = borderWidth,
            shape = shape,
            elevation = elevation
        )
        .let { if (onClick != null) it.clickable { onClick() } else it }

    Box(
        modifier = glassModifier,
        content = content
    )
}

@Composable
fun YellowGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(24.dp),
    elevation: Dp = 10.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val yellowModifier = modifier
        .yellowGlassmorphic(shape = shape, elevation = elevation)
        .let { if (onClick != null) it.clickable { onClick() } else it }

    Box(
        modifier = yellowModifier,
        content = content
    )
}