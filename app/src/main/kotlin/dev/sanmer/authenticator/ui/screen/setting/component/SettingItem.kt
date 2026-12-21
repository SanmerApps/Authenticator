package dev.sanmer.authenticator.ui.screen.setting.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingItem(
    onClick: () -> Unit,
    title: String,
    value: String,
    shapes: ListItemShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: @Composable () -> Unit = {},
    trailingIcon: @Composable () -> Unit = {}
) = SegmentedListItem(
    shapes = shapes,
    modifier = modifier,
    colors = ListItemDefaults.colors(
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
    ),
    onClick = onClick,
    enabled = enabled,
    leadingContent = {
        Box(
            modifier = Modifier.padding(5.dp),
            contentAlignment = Alignment.Center
        ) {
            leadingIcon()
        }
    },
    content = {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium
        )
    },
    supportingContent = {
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    },
    trailingContent = trailingIcon
)