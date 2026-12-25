package com.example.musify.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.musify.data.model.Song
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGrey
import com.example.musify.ui.theme.TranslucentGlassBorder
import com.example.musify.ui.theme.YellowGolden
import com.example.musify.ui.theme.YellowLightLemon
import com.example.musify.ui.theme.YellowWarm

@Composable
fun SongListItem(
    song: Song,
    onSongClick: () -> Unit,
    modifier: Modifier = Modifier,
    isPlayingCurrent: Boolean = false,
    onFavoriteClick: (() -> Unit)? = null,
    onMoreOptionsClick: (() -> Unit)? = null
) {
    val shape = RoundedCornerShape(16.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(if (isPlayingCurrent) YellowLightLemon.copy(alpha = 0.50f) else PureWhite.copy(alpha = 0.50f))
            .border(
                width = 1.dp,
                color = if (isPlayingCurrent) YellowWarm else PureWhite.copy(alpha = 0.60f),
                shape = shape
            )
            .clickable { onSongClick() }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = song.coverUrl,
            contentDescription = song.title,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(12.dp))
                .border(1.dp, PureWhite, RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = song.title,
                fontWeight = if (isPlayingCurrent) FontWeight.Bold else FontWeight.SemiBold,
                fontSize = 15.sp,
                color = if (isPlayingCurrent) AlmostBlack else AlmostBlack,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "${song.artist} • ${song.album}",
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                color = SoftGrey,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Text(
            text = song.formattedDuration,
            fontSize = 12.sp,
            color = SoftGrey,
            modifier = Modifier.padding(horizontal = 6.dp)
        )

        if (onFavoriteClick != null) {
            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (song.isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (song.isLiked) YellowGolden else SoftGrey,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        if (onMoreOptionsClick != null) {
            IconButton(onClick = onMoreOptionsClick) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "More Options",
                    tint = SoftGrey,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}