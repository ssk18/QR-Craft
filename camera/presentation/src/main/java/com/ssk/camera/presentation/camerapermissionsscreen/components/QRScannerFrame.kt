package com.ssk.camera.presentation.camerapermissionsscreen.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.ssk.core.designsystem.theme.QRCraftTheme

@Composable
fun QRScannerFrame(
    modifier: Modifier = Modifier,
    cornerColor: Color = MaterialTheme.colorScheme.primary,
    cornerLength: Dp = 30.dp,
    cornerRadius: Dp = 8.dp,
    strokeWidth: Dp = 4.dp
) {
    Canvas(modifier = modifier) {
        val cornerLengthPx = cornerLength.toPx()
        val cornerRadiusPx = cornerRadius.toPx()
        val strokeWidthPx = strokeWidth.toPx()

        val path = Path().apply {
            // Top-left corner
            moveTo(0f, cornerLengthPx)
            lineTo(0f, cornerRadiusPx)
            quadraticTo(0f, 0f, cornerRadiusPx, 0f)
            lineTo(cornerLengthPx, 0f)

            // Top-right corner
            moveTo(size.width - cornerLengthPx, 0f)
            lineTo(size.width - cornerRadiusPx, 0f)
            quadraticTo(size.width, 0f, size.width, cornerRadiusPx)
            lineTo(size.width, cornerLengthPx)

            // Bottom-right corner
            moveTo(size.width, size.height - cornerLengthPx)
            lineTo(size.width, size.height - cornerRadiusPx)
            quadraticTo(size.width, size.height, size.width - cornerRadiusPx, size.height)
            lineTo(size.width - cornerLengthPx, size.height)

            // Bottom-left corner
            moveTo(cornerLengthPx, size.height)
            lineTo(cornerRadiusPx, size.height)
            quadraticTo(0f, size.height, 0f, size.height - cornerRadiusPx)
            lineTo(0f, size.height - cornerLengthPx)
        }

        drawPath(
            path = path,
            color = cornerColor,
            style = Stroke(width = strokeWidthPx, cap = StrokeCap.Round)
        )
    }
}

@Preview
@Composable
fun QRScannerFramePreview() {
    QRCraftTheme {
        QRScannerFrame(
            modifier = Modifier.size(300.dp),
        )
    }
}