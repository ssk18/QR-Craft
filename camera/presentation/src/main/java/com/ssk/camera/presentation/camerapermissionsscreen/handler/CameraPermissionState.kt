package com.ssk.camera.presentation.camerapermissionsscreen.handler

data class CameraPermissionState(
    val isGranted: Boolean = false,
    val isPermissionRequested: Boolean = false,
    val shouldShowRationale: Boolean = false,
    val isPermanentlyDenied: Boolean = false,
    val showPermissionDialog: Boolean = false,
    val isLoading: Boolean = false
)
