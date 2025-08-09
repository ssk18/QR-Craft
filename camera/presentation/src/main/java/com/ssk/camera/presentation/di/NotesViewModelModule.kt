package com.ssk.camera.presentation.di

import com.ssk.camera.presentation.camerapermissionsscreen.CameraViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val cameraViewModelModule = module {
    viewModelOf(::CameraViewModel)
}