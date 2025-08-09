plugins {
    alias(libs.plugins.qr.craft.android.feature.ui)
}

android {
    namespace = "com.ssk.camera.presentation"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.camera.domain)
    implementation(libs.timber)
    
    // Camera dependencies
    implementation(libs.camerax.core)
    implementation(libs.camerax.camera2)
    implementation(libs.camerax.lifecycle)
    implementation(libs.androidx.camera.compose)
    implementation(libs.accompanist.permissions)
}