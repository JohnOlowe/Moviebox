plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.community.oneroon"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.community.oneroon"
        minSdk = 23
        targetSdk = 35
        versionCode = 50020121
        versionName = "4.0.20.0813.05"
    }

    signingConfigs {
        getByName("debug") {
            val storeFileProp = project.findProperty("GHOSTHAND_STORE_FILE")?.toString()
                ?: "../keystore/damjay_debug.keystore"
            storeFile = rootProject.file(storeFileProp)
            storePassword = project.findProperty("GHOSTHAND_STORE_PASSWORD")?.toString()
            keyAlias = project.findProperty("GHOSTHAND_KEY_ALIAS")?.toString()
            keyPassword = project.findProperty("GHOSTHAND_KEY_PASSWORD")?.toString()
        }
    }

    buildTypes {
        getByName("debug") {
            isDebuggable = true
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}
