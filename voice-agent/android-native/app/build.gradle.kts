plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "agency.voice"
    compileSdk = 35

    defaultConfig {
        applicationId = "agency.voice.abbasgulagency"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    // On-device streaming ASR, VAD and TTS; integration is staged and not yet wired to the UI.
    implementation("com.github.k2-fsa.sherpa-onnx:sherpa-onnx:v1.13.5")
}
