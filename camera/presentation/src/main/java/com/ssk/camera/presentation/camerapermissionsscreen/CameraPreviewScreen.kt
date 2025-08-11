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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.PermissionState
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.ssk.camera.presentation.R
import com.ssk.camera.presentation.camerapermissionsscreen.components.QRScannerFrame
import com.ssk.camera.presentation.camerapermissionsscreen.handler.CameraPermissionState
import com.ssk.camera.presentation.camerapermissionsscreen.handler.CameraPreviewActions
import com.ssk.camera.presentation.camerapermissionsscreen.handler.CameraPreviewEvent
import com.ssk.core.designsystem.components.PermissionDialog
import com.ssk.core.designsystem.components.QRCraftScaffold
import com.ssk.core.designsystem.components.QRCraftSnackBar
import com.ssk.core.designsystem.theme.OnOverlay
import com.ssk.core.designsystem.theme.Overlay
import com.ssk.core.presentation.ui.ObserveAsEvents
import org.koin.androidx.compose.koinViewModel

@Composable
fun CameraPreviewScreenRoot(
    modifier: Modifier = Modifier,
    viewModel: CameraViewModel = koinViewModel(),
    lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackBarHostState = remember { SnackbarHostState() }

    val cameraPermissionState = rememberPermissionState(
        Manifest.permission.CAMERA
    ) { isGranted ->
        if (!isGranted) {
            viewModel.onAction(CameraPreviewActions.OnShowRationale)
        }
    }

    LaunchedEffect(cameraPermissionState.status) {
        if (!cameraPermissionState.status.isGranted) {
            viewModel.onAction(CameraPreviewActions.OnShowRationale)
        }
    }

    ObserveAsEvents(viewModel.eventChannel) { event ->
        when (event) {
            CameraPreviewEvent.CloseApp -> (context as Activity).finish()
            is CameraPreviewEvent.ShowSnackBar -> {
                snackBarHostState.showSnackbar(
                    message = event.message,
                )
            }

            CameraPreviewEvent.OpenAppSettings -> TODO()
        }
    }

    LaunchedEffect(cameraPermissionState.status.isGranted) {
        if (cameraPermissionState.status.isGranted) {
            viewModel.bindToCamera(context.applicationContext, lifecycleOwner)
        }
    }

    CameraPreviewScreen(
        modifier = modifier,
        state = state,
        cameraPermissionGranted = cameraPermissionState.status.isGranted,
        cameraPermissionState = cameraPermissionState,
        snackBarHostState = snackBarHostState,
        onAction = viewModel::onAction
    )
}

@Composable
fun CameraPreviewScreen(
    modifier: Modifier = Modifier,
    state: CameraPermissionState,
    cameraPermissionGranted: Boolean,
    cameraPermissionState: PermissionState,
    snackBarHostState: SnackbarHostState? = null,
    onAction: (CameraPreviewActions) -> Unit = {}
) {
    QRCraftScaffold(
        modifier = modifier,
        bottomBar = {
            snackBarHostState?.let { hostState ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    QRCraftSnackBar(
                        hostState = hostState,
                        modifier = Modifier.clip(RoundedCornerShape(4.dp))
                    )
                }
            }
        }
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Overlay),
            contentAlignment = Alignment.Center
        ) {
            if (cameraPermissionGranted) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.point_your_camera_at_a_qr_code),
                        style = MaterialTheme.typography.titleSmall
                            .copy(color = OnOverlay),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    state.surfaceRequest?.let { request ->
                        Box(
                            modifier = Modifier
                                .size(300.dp)
                        ) {
                            CameraXViewfinder(
                                surfaceRequest = request,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(18.dp))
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

            if (state.showPermissionDialog) {
                PermissionDialog(
                    onGrantAccess = {
                        cameraPermissionState.launchPermissionRequest()
                        onAction(CameraPreviewActions.OnDismissDialog)
                    },
                    onDismissRequest = {
                        onAction(CameraPreviewActions.OnDismissDialog)
                    },
                    onCloseApp = {
                        onAction(CameraPreviewActions.OnCloseApp)
                    }
                )
            }
        }
    }
}