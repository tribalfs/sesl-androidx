plugins {
    alias(libs.plugins.androidLibrary)
}

dependencies {
    api(libs.androidx.annotation)
    api(libs.androidx.annotation.experimental)
    api(libs.androidx.lifecycle.runtime)
    api(libs.androidx.versionedparcelable)
    implementation(libs.androidx.core.viewtree)
    implementation(libs.androidx.collection)
    implementation(libs.androidx.concurrent.futures)
    // exclude upstream androidx.core: it would shadow this module's own classes
    implementation(libs.androidx.dynamicanimation) {
        exclude(group = "androidx.core")
    }
    implementation(libs.androidx.interpolator)
    api(libs.kotlinStdlib)
    implementation(libs.androidx.tracing)
    api(libs.jspecify)

    // Stub APIs for access to legacy Android APIs; compile-only, so nothing is published for it.
    compileOnly(project(":biometric-stubs"))
}

android {
    buildFeatures {
        aidl = true
    }

    androidResources {
        noCompress += "ttf"
    }

    defaultConfig.vectorDrawables.useSupportLibrary = true

    namespace = "androidx.core"

}

extra.set(
    "pomInfo", mapOf(
        "name" to "SESL Core",
        "description" to "SESL variant of androidx.core:core module. " +
            "Provides backward-compatible implementations of Android platform APIs and " +
            "features."
    )
)