package dev.sanmer.authenticator.ui.screen.edit.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import dev.sanmer.authenticator.R
import dev.sanmer.authenticator.ui.component.Finished
import dev.sanmer.authenticator.ui.ktx.bottom
import dev.sanmer.authenticator.ui.ktx.setSensitiveText
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QrcodeBottomSheet(
    onClose: () -> Unit,
    qrcode: Result<Pair<String, ImageBitmap>>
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
        text = stringResource(R.string.token_preview),
        style = MaterialTheme.typography.headlineSmall,
        modifier = Modifier
            .align(Alignment.CenterHorizontally)
            .padding(top = 30.dp, bottom = 15.dp)
    )

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        qrcode.onSuccess { [content, bitmap] ->
            Image(
                bitmap = bitmap,
                contentDescription = null,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        border = CardDefaults.outlinedCardBorder(false),
                        shape = MaterialTheme.shapes.medium
                    )
                    .padding(15.dp)
            )

            val clipboard = LocalClipboard.current
            val scope = rememberCoroutineScope()
            Button(
                onClick = { scope.launch { clipboard.setSensitiveText(content) } },
                modifier = Modifier.fillMaxWidth(),
                shapes = ButtonDefaults.shapes()
            ) {
                Text(text = stringResource(R.string.token_copy))
            }
        }.onFailure {
            Finished(
                label = it.message ?: it.javaClass.name,
                modifier = Modifier
                    .height(120.dp)
                    .fillMaxWidth()
            )

            Button(
                onClick = onClose,
                modifier = Modifier.fillMaxWidth(),
                shapes = ButtonDefaults.shapes()
            ) {
                Text(text = stringResource(R.string.token_close))
            }
        }
    }
}