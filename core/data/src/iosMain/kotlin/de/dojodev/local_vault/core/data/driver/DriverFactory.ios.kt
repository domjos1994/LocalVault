package de.dojodev.local_vault.core.data.driver

import app.cash.sqldelight.db.SqlDriver

actual class DriverFactory {
    actual fun create(passphrase: ByteArray): SqlDriver {
        TODO("Not yet implemented")
    }
}