package com.abdownloadmanager.shared.ui.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import com.abdownloadmanager.shared.util.div
import com.abdownloadmanager.shared.util.ui.myColors


@Composable
fun PrimaryMainActionButton(
    text: String,
    modifier: Modifier,
    enabled: Boolean = true,
    onLongClick: (() -> Unit)? = null,
    onClick: () -> Unit,
) {
    val backgroundColor = Brush.linearGradient(
        listOf(myColors.primaryVariant, myColors.primary)
    )
    val disabledBackgroundColor = Brush.linearGradient(
        listOf(
            myColors.primaryVariant.copy(alpha = 0.5f),
            myColors.primary.copy(alpha = 0.5f)
        )
    )
    val borderColor = Brush.linearGradient(
        listOf(myColors.primary, myColors.primaryVariant)
    )
    val disabledBorderColor = Brush.linearGradient(
        listOf(myColors.primary.copy(alpha = 0.4f), myColors.primaryVariant.copy(alpha = 0.4f))
    )
    ActionButton(
        text = text,
        modifier = modifier,
        enabled = enabled,
        onClick = onClick,
        onLongClick = onLongClick,
        backgroundColor = backgroundColor,
        disabledBackgroundColor = disabledBackgroundColor,
        borderColor = borderColor,
        disabledBorderColor = disabledBorderColor,
    )
}
