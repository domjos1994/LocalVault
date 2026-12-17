package de.dojodev.local_vault

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
