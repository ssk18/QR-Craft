package com.ssk.camera.presentation.camerapermissionsscreen.handler

sealed interface CameraPreviewEvent {
    data class ShowSnackBar(val message: String): CameraPreviewEvent
    data object CloseApp: CameraPreviewEvent
    data object NavigateToCamera: CameraPreviewEvent
    data object OpenAppSettings: CameraPreviewEvent
}