package com.example.musify.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.musify.ui.theme.AlmostBlack
import com.example.musify.ui.theme.PureWhite
import com.example.musify.ui.theme.SoftGlassShadow
import com.example.musify.ui.theme.SoftGrey

@Composable
fun GlassSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholderText: String = "Search songs, artists, playlists...",
    onSearchSubmitted: ((String) -> Unit)? = null,
    onClearClick: (() -> Unit)? = null,
    readOnly: Boolean = false,
    onSearchBarClick: (() -> Unit)? = null
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val shape = RoundedCornerShape(24.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
            .shadow(6.dp, shape, ambientColor = SoftGlassShadow, spotColor = SoftGlassShadow)
            .clip(shape)
            .background(PureWhite.copy(alpha = 0.50f))
            .border(1.5.dp, PureWhite.copy(alpha = 0.60f), shape)
            .let {
                if (readOnly && onSearchBarClick != null) {
                    it.clickable { onSearchBarClick() }
                } else it
            }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = "Search",
            tint = SoftGrey
        )
        Spacer(modifier = Modifier.width(12.dp))

        if (readOnly) {
            Text(
                text = if (query.isNotBlank()) query else placeholderText,
                color = if (query.isNotBlank()) AlmostBlack else SoftGrey,
                fontSize = 14.sp,
                modifier = Modifier.weight(1f)
            )
        } else {
            BasicTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier.weight(1f),
                textStyle = TextStyle(
                    color = AlmostBlack,
                    fontSize = 14.sp
                ),
                cursorBrush = SolidColor(AlmostBlack),
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = {
                    keyboardController?.hide()
                    onSearchSubmitted?.invoke(query)
                }),
                decorationBox = { innerTextField ->
                    if (query.isEmpty()) {
                        Text(
                            text = placeholderText,
                            color = SoftGrey,
                            fontSize = 14.sp
                        )
                    }
                    innerTextField()
                }
            )
        }

        if (query.isNotEmpty() && !readOnly) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Clear",
                tint = SoftGrey,
                modifier = Modifier
                    .clickable {
                        onQueryChange("")
                        onClearClick?.invoke()
                    }
                    .padding(4.dp)
            )
        }
    }
}