package dev.sanmer.authenticator.ui.screen.ntp.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.sanmer.auth.ntp.NtpMessage
import dev.sanmer.authenticator.Const.DATETIME_DISPLAY
import dev.sanmer.authenticator.datastore.model.Ntp
import dev.sanmer.authenticator.ui.ktx.bottom
import kotlinx.datetime.TimeZone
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
    dragHandle = null
) {
    Text(
        text = ntp.name(),
        style = MaterialTheme.typography.headlineSmall,
        modifier = Modifier
            .align(Alignment.CenterHorizontally)
            .padding(top = 30.dp, bottom = 10.dp)
    )

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        ValueItem(
            name = "Version",
            value = message.version
        )

        ValueItem(
            name = "Stratum",
            value = message.stratum
        )

        ValueItem(
            name = "Precision",
            value = message.precision
        )

        ValueItem(
            name = "Root Delay",
            value = message.rootDelay
        )

        ValueItem(
            name = "Root Dispersion",
            value = message.rootDispersion
        )

        if (message.stratum == NtpMessage.Stratum.Primary) {
            ValueItem(
                name = "Reference ID",
                value = message.referenceIdentifier.kissCode()
            )
        }

        ValueItem(
            name = "Reference Timestamp",
            value = message.referenceTimestamp
                .toLocalDateTime(TimeZone.currentSystemDefault())
                .format(DATETIME_DISPLAY)
        )
    }
}