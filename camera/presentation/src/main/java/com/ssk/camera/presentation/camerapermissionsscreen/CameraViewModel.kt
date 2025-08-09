package com.ssk.camera.presentation.camerapermissionsscreen

import android.content.Context
import androidx.camera.core.CameraSelector.DEFAULT_BACK_CAMERA
import androidx.camera.core.Preview
import androidx.camera.core.SurfaceRequest
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.lifecycle.awaitInstance
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ssk.camera.presentation.camerapermissionsscreen.handler.CameraPermissionState
import com.ssk.camera.presentation.camerapermissionsscreen.handler.CameraPreviewActions
import com.ssk.camera.presentation.camerapermissionsscreen.handler.CameraPreviewEvent
import com.ssk.camera.presentation.camerapermissionsscreen.handler.CameraPreviewEvent.*
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CameraViewModel : ViewModel() {
    private val _state = MutableStateFlow(CameraPermissionState())
    val state = _state.asStateFlow()

    private val _surfaceRequest = MutableStateFlow<SurfaceRequest?>(null)
    val surfaceRequest = _surfaceRequest.asStateFlow()

    private val _eventChannel = Channel<CameraPreviewEvent>()
    val eventChannel = _eventChannel.receiveAsFlow()

    private val cameraPreviewUseCase = Preview.Builder().build().apply {
        setSurfaceProvider { request ->
            _surfaceRequest.update { request }
        }
    }

    suspend fun bindToCamera(appContext: Context, lifecycleOwner: LifecycleOwner) {
        val processCameraProvider = ProcessCameraProvider.awaitInstance(appContext)
        processCameraProvider.bindToLifecycle(
            lifecycleOwner, DEFAULT_BACK_CAMERA, cameraPreviewUseCase
        )

        try {
            awaitCancellation()
        } finally {
            processCameraProvider.unbindAll()
        }
    }

    fun onAction(action: CameraPreviewActions) {
        when (action) {
            CameraPreviewActions.OnRequestPermission -> {
                updateState {
                    copy(
                        isPermissionRequested = true,
                        isLoading = true
                    )
                }
            }

            CameraPreviewActions.OnPermissionGranted -> {
                updateState {
                    copy(
                        isGranted = true,
                        showPermissionDialog = false,
                        isLoading = false
                    )
                }
                sendEvent(ShowSnackBar("Camera permission granted"))
                sendEvent(CameraPreviewEvent.NavigateToCamera)
            }

            CameraPreviewActions.OnPermissionDenied -> {
                updateState {
                    copy(
                        isGranted = false,
                        shouldShowRationale = true,
                        showPermissionDialog = true,
                        isLoading = false
                    )
                }
            }

            CameraPreviewActions.OnPermissionPermanentlyDenied -> {
                updateState {
                    copy(
                        isPermanentlyDenied = true,
                        showPermissionDialog = true,
                        isLoading = false
                    )
                }
            }

            CameraPreviewActions.OnShowRationale -> {
                updateState {
                    copy(showPermissionDialog = true)
                }
            }

            CameraPreviewActions.OnDismissDialog -> {
                updateState {
                    copy(showPermissionDialog = false)
                }
            }

            CameraPreviewActions.OnCloseApp -> {
                sendEvent(CameraPreviewEvent.CloseApp)
            }

            CameraPreviewActions.OnOpenSettings -> {
                sendEvent(CameraPreviewEvent.OpenAppSettings)
            }
        }
    }

    private fun updateState(transform: CameraPermissionState.() -> CameraPermissionState) {
        _state.update {
            it.transform()
        }
    }

    private fun sendEvent(event: CameraPreviewEvent) {
        viewModelScope.launch {
            _eventChannel.send(event)
        }
    }
}