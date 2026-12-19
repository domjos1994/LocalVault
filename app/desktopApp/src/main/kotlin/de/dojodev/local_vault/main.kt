package de.dojodev.local_vault

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import de.dojodev.local_vault.ui.App

fun main() {
    initKoin()
    application {

        Window(
            onCloseRequest = ::exitApplication,
            title = "LocalVault",
        ) {
            App()
        }
    }
}
