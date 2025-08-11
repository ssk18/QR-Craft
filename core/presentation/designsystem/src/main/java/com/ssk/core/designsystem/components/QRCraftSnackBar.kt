package com.ssk.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ssk.core.designsystem.theme.QRCraftTheme
import com.ssk.core.designsystem.theme.Success
import com.ssk.core.presentation.designsystem.R

@Composable
fun QRCraftSnackBar(
    modifier: Modifier = Modifier,
    hostState: SnackbarHostState
) {
    SnackbarHost(
        hostState = hostState,
        modifier = modifier
    ) {
        QRCraftEventBanner(
            text = it.visuals.message,
        )
    }
}

@Composable
fun QRCraftEventBanner(
    modifier: Modifier = Modifier,
    text: String,
) {
    Row(
        modifier = modifier
            .wrapContentSize()
            .background(Success)
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_check),
            contentDescription = "check mark",
            tint = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(showBackground = true)
@Composable
fun QRCraftSnackBarPreview() {
    QRCraftTheme {
        QRCraftSnackBar(hostState = SnackbarHostState())
    }
}