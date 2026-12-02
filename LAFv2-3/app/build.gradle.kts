plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.maxsave.lyricsautofinder"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.maxsave.lyricsautofinder"
        minSdk = 27
        targetSdk = 28
        versionCode = 3
        versionName = "2.1-legacy"
    }
    // Compatibility mode for older/vendor Android package installers.
    signingConfigs {
        getByName("debug") {
            enableV1Signing = true
            enableV2Signing = true
        }
    }
    buildTypes {
        getByName("debug") {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
// Deliberately no AndroidX dependencies.
// The app uses only Android framework APIs; removing AndroidX avoids injecting
// CoreComponentFactory, Startup Provider, ProfileInstaller and dynamic receiver
// manifest entries into the APK for legacy/vendor Android 8.1 package parsers.
dependencies { }
