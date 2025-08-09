@file:OptIn(ExperimentalPermissionsApi::class)

package com.ssk.camera.presentation.camerapermissionsscreen

import android.Manifest
import android.app.Activity
import androidx.camera.compose.CameraXViewfinder
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.ssk.camera.presentation.camerapermissionsscreen.handler.CameraPreviewActions
import com.ssk.camera.presentation.camerapermissionsscreen.handler.CameraPreviewEvent
import com.ssk.core.designsystem.components.PermissionDialog
import com.ssk.core.designsystem.theme.OnOverlay
import com.ssk.core.designsystem.theme.Overlay
import com.ssk.core.presentation.ui.ObserveAsEvents
import org.koin.androidx.compose.koinViewModel

@Composable
fun CameraPreviewScreen(
    modifier: Modifier = Modifier,
    viewModel: CameraViewModel = koinViewModel(),
    lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val surfaceRequest by viewModel.surfaceRequest.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val cameraPermissionState = rememberPermissionState(
        Manifest.permission.CAMERA
    ) { isGranted ->
        if (isGranted) {
            viewModel.onAction(CameraPreviewActions.OnPermissionGranted)
        } else {
            viewModel.onAction(CameraPreviewActions.OnPermissionDenied)
        }
    }

    LaunchedEffect(cameraPermissionState.status) {
        if (cameraPermissionState.status.isGranted) {
            viewModel.onAction(CameraPreviewActions.OnPermissionGranted)
        } else {
            viewModel.onAction(CameraPreviewActions.OnShowRationale)
        }
    }

    ObserveAsEvents(viewModel.eventChannel) { event ->
        when (event) {
            CameraPreviewEvent.CloseApp -> (context as Activity).finish()
            CameraPreviewEvent.NavigateToCamera -> {}
            CameraPreviewEvent.OpenAppSettings -> {}
            is CameraPreviewEvent.ShowSnackBar -> {}
        }
    }

    LaunchedEffect(cameraPermissionState.status.isGranted, lifecycleOwner) {
        if (cameraPermissionState.status.isGranted) {
            viewModel.bindToCamera(context.applicationContext, lifecycleOwner)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Overlay),
        contentAlignment = Alignment.Center
    ) {
        if (cameraPermissionState.status.isGranted) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Point your camera at a QR code",
                    style = MaterialTheme.typography.titleSmall
                        .copy(color = OnOverlay),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 32.dp)
                )

                Spacer(modifier = Modifier.height(32.dp))

                surfaceRequest?.let { request ->
                    Box(
                        modifier = Modifier
                            .size(300.dp)
                    ) {
                        CameraXViewfinder(
                            surfaceRequest = request,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(18.dp))
                                .background(Color.Black)
                        )

                        QRScannerFrame(
                            modifier = Modifier.fillMaxSize(),
                            cornerLength = 40.dp,
                            cornerRadius = 18.dp,
                            strokeWidth = 4.dp
                        )
                    }
                } ?: run {
                    Box(
                        modifier = Modifier
                            .size(300.dp)
                    )  {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Color.Black,
                                    RoundedCornerShape(18.dp)
                                )
                        )

                        QRScannerFrame(
                            modifier = Modifier.fillMaxSize(),
                            cornerColor = Color.Yellow,
                            cornerLength = 40.dp,
                            cornerRadius = 18.dp,
                            strokeWidth = 4.dp
                        )
                    }
                }
            }
        }

        if (!cameraPermissionState.status.isGranted || state.showPermissionDialog) {
            PermissionDialog(
                onGrantAccess = {
                    cameraPermissionState.launchPermissionRequest()
                },
                onDismissRequest = {
                    viewModel.onAction(CameraPreviewActions.OnDismissDialog)
                },
                onCloseApp = {
                    viewModel.onAction(CameraPreviewActions.OnCloseApp)
                }
            )
        }
    }
}