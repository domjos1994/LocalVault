package de.dojodev.local_vault.core.data.driver

import app.cash.sqldelight.db.SqlDriver

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
expect class DriverFactory {
    fun create(passphrase: ByteArray): SqlDriver
}