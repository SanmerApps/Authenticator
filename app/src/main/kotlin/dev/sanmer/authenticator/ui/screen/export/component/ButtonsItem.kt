package dev.sanmer.authenticator.ui.screen.export.component

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedToggleButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import dev.sanmer.authenticator.R
import dev.sanmer.authenticator.ui.ktx.surface
import dev.sanmer.authenticator.ui.screen.export.ExportViewModel.Input

@Composable
fun ButtonsItem(
    password: TextFieldState,
    hidden: MutableState<Boolean>,
    type: MutableState<Input.Type>,
    onImport: (Context, Uri) -> Unit,
    onExport: (Context, Uri) -> Unit,
    isEmpty: Boolean,
    modifier: Modifier = Modifier
) = Column(
    modifier = modifier
        .surface(
            shape = MaterialTheme.shapes.large,
            backgroundColor = MaterialTheme.colorScheme.surface,
            border = CardDefaults.outlinedCardBorder(false)
        )
        .padding(15.dp),
    verticalArrangement = Arrangement.spacedBy(15.dp)
) {
    OutlinedSecureTextField(
        state = password,
        enabled = type.value == Input.Type.JSON,
        placeholder = { Text(text = stringResource(R.string.setting_password)) },
        trailingIcon = {
            IconButton(
                onClick = { hidden.value = !hidden.value },
                enabled = type.value == Input.Type.JSON
            ) {
                Icon(
                    painter = painterResource(
                        if (hidden.value) R.drawable.eye_closed
                        else R.drawable.eye
                    ),
                    contentDescription = null
                )
            }
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done
        ),
        shape = MaterialTheme.shapes.medium,
        textObfuscationMode = with(TextObfuscationMode) { if (hidden.value) Hidden else Visible },
        modifier = Modifier.fillMaxWidth()
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Input.Type.entries.forEachIndexed { index, value ->
                OutlinedToggleButton(
                    checked = type.value == value,
                    onCheckedChange = { type.value = value },
                    shapes = when (index) {
                        0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                        Input.Type.entries.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                        else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                    },
                    modifier = Modifier.semantics { role = Role.RadioButton }
                ) {
                    Text(text = value.name)
                }
            }
        }

        val context = LocalContext.current
        val importer = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent(),
            onResult = { if (it != null) onImport(context, it) }
        )
        val exporter = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.CreateDocument(type.value.mimeType),
            onResult = { if (it != null) onExport(context, it) }
        )

        FilledTonalIconButton(
            onClick = {
                if (isEmpty) {
                    importer.launch(type.value.mimeType)
                } else {
                    exporter.launch("auth")
                }
            }
        ) {
            AnimatedContent(
                targetState = isEmpty,
                transitionSpec = { fadeIn() + scaleIn() togetherWith fadeOut() + scaleOut() },
                contentAlignment = Alignment.Center
            ) {
                when {
                    it -> Icon(
                        painter = painterResource(R.drawable.download_simple),
                        contentDescription = null
                    )

                    else -> Icon(
                        painter = painterResource(R.drawable.upload_simple),
                        contentDescription = null
                    )
                }
            }
        }
    }
}