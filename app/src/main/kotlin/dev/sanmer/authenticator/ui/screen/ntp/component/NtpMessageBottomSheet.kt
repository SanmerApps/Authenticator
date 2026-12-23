package dev.sanmer.authenticator.ui.screen.ntp.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import dev.sanmer.auth.ntp.NtpMessage
import dev.sanmer.authenticator.Const.DATETIME_DISPLAY
import dev.sanmer.authenticator.datastore.model.Ntp
import dev.sanmer.authenticator.ui.ktx.bottom
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.format
import kotlinx.datetime.toLocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NtpMessageBottomSheet(
    onClose: () -> Unit,
    ntp: Ntp,
    message: NtpMessage
) = ModalBottomSheet(
    onDismissRequest = onClose,
    sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded)
    ),
    shape = MaterialTheme.shapes.extraLarge.bottom(0.dp),
    containerColor = MaterialTheme.colorScheme.surfaceContainer,
    dragHandle = null
) {
    Row(
        modifier = Modifier
            .align(Alignment.CenterHorizontally)
            .padding(top = 30.dp, bottom = 15.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(ntp.brand()),
            contentDescription = null,
            modifier = Modifier.size(30.dp),
            colorFilter = if (ntp != Ntp.Custom) null else
                ColorFilter.tint(MaterialTheme.colorScheme.primary)
        )

        Text(
            text = ntp.name(),
            style = MaterialTheme.typography.headlineSmall
        )
    }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)
    ) {
        ValueItem(
            shapes = ListItemDefaults.segmentedShapes(0, 3),
            name = "Version",
            value = message.version
        )

        ValueItem(
            shapes = ListItemDefaults.segmentedShapes(1, 3),
            name = "Stratum",
            value = message.stratum
        )

        ValueItem(
            shapes = ListItemDefaults.segmentedShapes(1, 3),
            name = "Precision",
            value = message.precision
        )

        ValueItem(
            shapes = ListItemDefaults.segmentedShapes(1, 3),
            name = "Root Delay",
            value = message.rootDelay
        )

        ValueItem(
            shapes = ListItemDefaults.segmentedShapes(1, 3),
            name = "Root Dispersion",
            value = message.rootDispersion
        )

        if (message.stratum == NtpMessage.Stratum.Primary) {
            ValueItem(
                shapes = ListItemDefaults.segmentedShapes(1, 3),
                name = "Reference ID",
                value = message.referenceIdentifier.kissCode()
            )
        }

        ValueItem(
            shapes = ListItemDefaults.segmentedShapes(2, 3),
            name = "Reference Timestamp",
            value = message.referenceTimestamp
                .toLocalDateTime(TimeZoneContext.System.currentTimeZone())
                .format(DATETIME_DISPLAY)
        )
    }
}

@Composable
private fun ValueItem(
    shapes: ListItemShapes,
    name: String,
    value: Any
) = SegmentedListItem(
    shapes = shapes,
    contentPadding = PaddingValues(horizontal = 15.dp, vertical = 10.dp),
    content = {
        Text(
            text = name,
            style = MaterialTheme.typography.titleMedium
        )
    },
    supportingContent = {
        Text(
            text = value.toString(),
            style = MaterialTheme.typography.bodyLarge
        )
    }
)