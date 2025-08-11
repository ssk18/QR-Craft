package com.ssk.qr_craft

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.ssk.camera.presentation.camerapermissionsscreen.CameraPreviewScreenRoot
import com.ssk.core.designsystem.theme.QRCraftTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    
    private var keepSplashOnScreen = true
    
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        
        splashScreen.setKeepOnScreenCondition {
            keepSplashOnScreen
        }
        
        lifecycleScope.launch {
            delay(1500)
            keepSplashOnScreen = false
        }
        
        enableEdgeToEdge()
        setContent {
            QRCraftTheme {
                CameraPreviewScreenRoot(
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
    }
}
