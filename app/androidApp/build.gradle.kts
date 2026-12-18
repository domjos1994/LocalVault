import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.compiler)
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.valueOf("JVM_" + libs.versions.app.java.get())
    }
}
dependencies {
    implementation(project(":app:shared"))

    // koin
    implementation(libs.koin.android)

    implementation(libs.androidx.activity.compose)

    implementation(libs.compose.ui.tooling.preview)
    debugImplementation(libs.compose.ui.tooling)
}

android {
    namespace = "de.dojodev.local_vault"
    compileSdk {
        version = release(libs.versions.app.android.sdk.compile.get().toInt()) {
            minorApiLevel = libs.versions.app.android.sdk.minor.get().toInt()
        }
    }

    defaultConfig {
        applicationId = "de.dojodev.local_vault"
        minSdk = libs.versions.app.android.sdk.min.get().toInt()
        targetSdk = libs.versions.app.android.sdk.target.get().toInt()
        versionCode = libs.versions.app.version.number.get().toInt()
        versionName = libs.versions.app.version.name.get()
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.valueOf("VERSION_" + libs.versions.app.java.get())
        targetCompatibility = JavaVersion.valueOf("VERSION_" + libs.versions.app.java.get())
    }
    buildFeatures {
        compose = true
    }
}
