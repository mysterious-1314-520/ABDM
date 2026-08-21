package com.abdownloadmanager.shared.ui.widget

import com.abdownloadmanager.shared.util.ui.widget.MyIcon
import com.abdownloadmanager.shared.util.ui.icon.MyIcons
import com.abdownloadmanager.shared.util.ui.myColors
import com.abdownloadmanager.shared.util.ui.theme.myTextSizes
import com.abdownloadmanager.shared.util.ui.WithContentAlpha
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.abdownloadmanager.shared.util.div
import com.abdownloadmanager.resources.Res
import com.abdownloadmanager.shared.util.ui.theme.myShapes
import com.abdownloadmanager.shared.util.ui.theme.mySpacings
import ir.amirab.util.compose.resources.myStringResource

@Composable
fun AddUrlButton(
    modifier: Modifier=Modifier,
    onClick:()->Unit
) {
    val shape = myShapes.defaultRounded
    val addUrlIcon = MyIcons.link
    val downloadIcon = MyIcons.download
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    Row(
        modifier
            .clip(shape)
            .shadow(
                elevation = if (isHovered) 8.dp else 4.dp,
                shape = shape,
                ambientColor = myColors.primary.copy(alpha = 0.35f),
                spotColor = myColors.primary.copy(alpha = 0.35f),
            )
            .background(
                Brush.linearGradient(
                    listOf(
                        myColors.primaryVariant,
                        myColors.primary,
                    )
                )
            )
            .clickable(
                interactionSource = interactionSource,
                onClick = onClick
            )
            .hoverable(interactionSource)
            .alpha(if (isPressed) 0.85f else 1f)
            .height(32.dp)
            .padding(horizontal = mySpacings.mediumSpace),
        verticalAlignment = Alignment.CenterVertically,

        ) {
        WithContentAlpha(1f) {
            MyIcon(addUrlIcon, null, Modifier.size(16.dp), tint = myColors.onPrimary)
            Spacer(Modifier.width(mySpacings.mediumSpace))
            Text(
                myStringResource(Res.string.new_download),
                Modifier,
                maxLines = 1,
                fontSize = myTextSizes.sm,
                color = myColors.onPrimary,
            )
        }
        Spacer(Modifier.width(mySpacings.mediumSpace))
        Box(
            Modifier
                .clip(myShapes.defaultRounded)
                .background(
                    myColors.onPrimary / 28
                ).padding(4.dp)
        ) {
            MyIcon(
                downloadIcon,
                null,
                Modifier.size(12.dp),
                tint = myColors.onPrimary,
            )
        }
    }

}
