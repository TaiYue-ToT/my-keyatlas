plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.keyatlas.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.keyatlas.app"
        minSdk = 24
        targetSdk = 34
        versionCode = (System.getenv("KEYATLAS_BUILD")?.toIntOrNull()) ?: 1
        versionName = System.getenv("KEYATLAS_VERSION") ?: "1.0"
    }

    buildTypes {
        debug {
            isMinifyEnabled = false
        }
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debug")
        }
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
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-ktx:1.9.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
}
