package de.dojodev.local_vault.core.data.driver

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory
import de.dojodev.local_vault_db

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
actual class DriverFactory(private val context: Context) {
    actual fun create(passphrase: ByteArray): SqlDriver {
        System.loadLibrary("sqlcipher")
        val factory = SupportOpenHelperFactory(passphrase)

        return AndroidSqliteDriver(
            schema = local_vault_db.Schema,
            context = context,
            name = "localvault.db",
            factory = factory
        )
    }
}