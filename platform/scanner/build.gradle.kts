import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.multiplatform.library)
    alias(libs.plugins.android.lint)
}

kotlin {

    iosArm64()
    iosSimulatorArm64()

    jvm()

    android {
        namespace = "de.dojodev.local_vault.platform.scanner"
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

                // koin
                implementation(libs.koin.core)
            }
        }

        androidMain {
            dependencies {

            }
        }

        iosMain {
            dependencies {

            }
        }

        jvmMain {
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