import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

dependencies {
    implementation(project(":app:shared"))

    implementation(libs.compose.ui)
    implementation(libs.kotlinx.coroutinesSwing)

    implementation(libs.compose.uiToolingPreview)
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.valueOf("JVM_" + libs.versions.app.java.get())
    }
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
