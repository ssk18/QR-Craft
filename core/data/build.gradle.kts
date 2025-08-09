plugins {
    alias(libs.plugins.qr.craft.android.library)
    alias(libs.plugins.qr.craft.jvm.ktor)
    alias(libs.plugins.qr.craft.android.room)
}

android {
    namespace = "com.ssk.core.data"
}

dependencies {
    implementation(projects.core.domain)
    implementation(libs.timber)
    implementation(projects.core.domain)
    implementation(libs.androidx.datastore.core)
    implementation(libs.androidx.datastore.preference)
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.android)
}