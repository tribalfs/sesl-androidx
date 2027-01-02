// Compile-only stubs for framework classes that were removed from the public SDK. Not published.
plugins {
    id("com.android.library")
}

dependencies {
    api(libs.jspecify)
}

android {
    namespace = "androidx.biometric.stubs"
    compileSdk = 37
    defaultConfig.minSdk = 23
}
