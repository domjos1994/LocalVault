import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.multiplatform.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
}

kotlin {

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    jvm()

    android {
        namespace = "de.dojodev.local_vault.shared"
        compileSdk {
            version = release(libs.versions.app.android.sdk.compile.get().toInt()) {
                minorApiLevel = libs.versions.app.android.sdk.minor.get().toInt()
            }
        }
        minSdk = libs.versions.app.android.sdk.min.get().toInt()

        compilerOptions {
            jvmTarget = JvmTarget.valueOf("JVM_" + libs.versions.app.java.get())
        }

        androidResources {
            enable = true
        }

        withHostTest {
            isIncludeAndroidResources = true
        }
        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                // add projects
                implementation(project(":core:common"))
                implementation(project(":core:crypto"))
                implementation(project(":core:data"))
                implementation(project(":core:ui"))
                implementation(project(":feature:archive"))
                implementation(project(":feature:backup"))
                implementation(project(":feature:budget"))
                implementation(project(":feature:contracts"))
                implementation(project(":feature:dashboard"))
                implementation(project(":feature:extraction"))
                implementation(project(":feature:onboarding"))
                implementation(project(":feature:scan"))
                implementation(project(":feature:search"))
                implementation(project(":feature:settings"))
                implementation(project(":platform:ocr"))
                implementation(project(":platform:scanner"))

                // koin
                implementation(libs.koin.core)
                implementation(libs.koin.compose)

                implementation(libs.compose.runtime)
                implementation(libs.compose.foundation)
                implementation(libs.compose.material3)
                implementation(libs.compose.ui)
                implementation(libs.compose.components.resources)
                implementation(libs.compose.ui.tooling.preview)
                implementation(libs.androidx.lifecycle.viewmodel.compose)
                implementation(libs.androidx.lifecycle.runtime.compose)
            }
        }

        androidMain {
            dependencies {
                implementation(libs.compose.ui.tooling.preview)
                implementation(libs.compose.ui.tooling)
            }
        }

        iosMain {
            dependencies {

            }
        }

        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }

        getByName("androidDeviceTest") {
            dependencies {
                implementation(libs.androidx.core)
                implementation(libs.androidx.junit)
                implementation(libs.androidx.test.runner)
            }
        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.ui.tooling)
}
