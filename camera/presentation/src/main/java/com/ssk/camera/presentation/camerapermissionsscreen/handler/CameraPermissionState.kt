package com.ssk.camera.presentation.camerapermissionsscreen.handler

import androidx.camera.core.SurfaceRequest

data class CameraPermissionState(
    val surfaceRequest: SurfaceRequest? = null,
    val showPermissionDialog: Boolean = false
)
