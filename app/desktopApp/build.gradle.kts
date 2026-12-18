import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
}

dependencies {
    implementation(project(":app:shared"))

    implementation(libs.compose.ui)
    implementation(libs.kotlinx.coroutines.swing)

    implementation(libs.compose.ui.tooling.preview)
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.valueOf("JVM_" + libs.versions.app.java.get())
    }
}

java {
    sourceCompatibility = JavaVersion.valueOf("VERSION_" + libs.versions.app.java.get())
    targetCompatibility = JavaVersion.valueOf("VERSION_" + libs.versions.app.java.get())
}

compose.desktop {
    application {
        mainClass = "de.dojodev.local_vault.MainKt"

        nativeDistributions {
            targetFormats(
                TargetFormat.Dmg,
                TargetFormat.Msi,
                TargetFormat.Deb,
                TargetFormat.Exe
            )
            packageName = "de.dojodev.local_vault"
            packageVersion = libs.versions.app.version.name.get()
        }
    }
}
