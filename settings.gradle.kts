@file:Suppress("UnstableApiUsage")

rootProject.name = "LocalVault"

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

// app
include(":app:androidApp")
include(":app:desktopApp")
include(":app:shared")

// core
include(":core:common")
include(":core:data")
include(":core:crypto")
include(":core:ui")

// platform
include(":platform:ocr")
include(":platform:scanner")

// features
include(":feature:settings")
include(":feature:backup")
include(":feature:search")
include(":feature:dashboard")
include(":feature:budget")
include(":feature:contracts")
include(":feature:extraction")
include(":feature:scan")
include(":feature:archive")
include(":feature:onboarding")