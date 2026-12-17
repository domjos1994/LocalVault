package de.dojodev.local_vault.ui

import de.dojodev.local_vault.getPlatform

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(platform.name)
    }
}
