package com.ssk.core.presentation.ui

import androidx.window.core.layout.WindowHeightSizeClass
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.WindowWidthSizeClass

enum class DeviceConfiguration {
    MOBILE_PORTRAIT,
    MOBILE_LANDSCAPE,
    DESKTOP;

    companion object {
        fun fromWindowSizeClass(windowSizeClass: WindowSizeClass): DeviceConfiguration {
            val widthClass = windowSizeClass.windowWidthSizeClass
            val heightClass = windowSizeClass.windowHeightSizeClass

            return when {
                widthClass == WindowWidthSizeClass.COMPACT && heightClass == WindowWidthSizeClass.COMPACT -> MOBILE_PORTRAIT
                widthClass == WindowWidthSizeClass.EXPANDED && heightClass == WindowHeightSizeClass.COMPACT -> MOBILE_LANDSCAPE
                else -> DESKTOP
            }
        }
    }
}