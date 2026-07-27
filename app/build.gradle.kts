import java.io.FileInputStream
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    val localProperties = Properties()
    val localPropertiesFile = project.rootProject.file("local.properties")
    if (localPropertiesFile.exists()) {
        localProperties.load(FileInputStream(localPropertiesFile))
    }

    // Support CI environment variables for keystore
    val debugKeystoreFile = System.getenv("DEBUG_KEYSTORE_FILE") ?: ""
    val debugKeystorePwd = System.getenv("DEBUG_KEYSTORE_PWD") ?: ""
    val debugKeystoreAlias = System.getenv("DEBUG_KEYSTORE_ALIAS") ?: ""
    val releaseKeystoreFile = System.getenv("RELEASE_KEYSTORE_FILE") ?: ""
    val releaseKeystorePwd = System.getenv("RELEASE_KEYSTORE_PWD") ?: ""
    val releaseKeystoreAlias = System.getenv("RELEASE_KEYSTORE_ALIAS") ?: ""

    signingConfigs {
        getByName("debug") {
            storeFile = file(debugKeystoreFile.ifEmpty { localProperties.getProperty("storeFile", "debug.keystore") })
            storePassword = debugKeystorePwd.ifEmpty { localProperties.getProperty("storePassword", "") }
            keyAlias = debugKeystoreAlias.ifEmpty { localProperties.getProperty("keyAlias", "androiddebugkey") }
            keyPassword = debugKeystorePwd.ifEmpty { localProperties.getProperty("keyPassword", "") }
        }
        create("release") {
            storeFile = file(releaseKeystoreFile.ifEmpty { localProperties.getProperty("storeFile", "release.keystore") })
            storePassword = releaseKeystorePwd.ifEmpty { localProperties.getProperty("storePassword", "") }
            keyAlias = releaseKeystoreAlias.ifEmpty { localProperties.getProperty("keyAlias", "") }
            keyPassword = releaseKeystorePwd.ifEmpty { localProperties.getProperty("keyPassword", "") }
        }
    }

    namespace = "com.hdrd13.luminancewall"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.hdrd13.luminancewall"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.1"
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("debug")
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.kyant.liquid.glass)
    implementation(libs.kyant.shapes)
}

base {
    archivesName.set("LuminanceWall-v1.1")
}