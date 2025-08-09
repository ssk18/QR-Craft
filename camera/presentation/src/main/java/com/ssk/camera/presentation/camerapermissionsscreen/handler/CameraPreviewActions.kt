package com.ssk.camera.presentation.camerapermissionsscreen.handler

sealed interface CameraPreviewActions {
    data object OnRequestPermission: CameraPreviewActions
    data object OnPermissionGranted: CameraPreviewActions
    data object OnPermissionDenied: CameraPreviewActions
    data object OnPermissionPermanentlyDenied: CameraPreviewActions
    data object OnShowRationale: CameraPreviewActions
    data object OnDismissDialog: CameraPreviewActions
    data object OnCloseApp: CameraPreviewActions
    data object OnOpenSettings: CameraPreviewActions
}