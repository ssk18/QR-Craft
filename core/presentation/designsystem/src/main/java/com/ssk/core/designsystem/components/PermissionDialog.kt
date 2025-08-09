package com.ssk.core.designsystem.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.ssk.core.designsystem.theme.QRCraftTheme
import com.ssk.core.designsystem.theme.SurfaceHigher

@Composable
fun PermissionDialog(
    modifier: Modifier = Modifier,
    onGrantAccess: () -> Unit,
    onCloseApp: () -> Unit,
    onDismissRequest: () -> Unit
) {
    AlertDialog(
        modifier = modifier,
        onDismissRequest = onDismissRequest,
        confirmButton = {
            ConfirmButton(
                onGrantAccess = onGrantAccess
            )
        },
        dismissButton = {
            CloseButton(
                onCloseApp = onCloseApp
            )
        },
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Camera Required",
                    style = MaterialTheme.typography.titleSmall.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                )
            }
        },
        text = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "This app can not function without\ncamera access. To scan QR codes,\nplease grant permission.",
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                    textAlign = TextAlign.Center
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
    )
}

@Composable
fun ConfirmButton(
    modifier: Modifier = Modifier,
    onGrantAccess: () -> Unit
) {
    Button(
        modifier = modifier,
        onClick = onGrantAccess,
        colors = ButtonDefaults.buttonColors(
            containerColor = SurfaceHigher,
            contentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {
        Text(
            text = "Grant access",
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun CloseButton(
    modifier: Modifier = Modifier,
    onCloseApp: () -> Unit
) {
    Button(
        modifier = modifier,
        onClick = onCloseApp,
        colors = ButtonDefaults.buttonColors(
            containerColor = SurfaceHigher,
            contentColor = MaterialTheme.colorScheme.error
        )
    ) {
        Text(
            text = "Close App",
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PermissionDialogPreview() {
    QRCraftTheme {
        PermissionDialog(
            onGrantAccess = {},
            onCloseApp = {},
            onDismissRequest = {}
        )
    }
}