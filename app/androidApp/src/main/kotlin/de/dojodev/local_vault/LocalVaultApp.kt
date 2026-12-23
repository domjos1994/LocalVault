package de.dojodev.local_vault

import android.app.Application
import de.dojodev.local_vault.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class LocalVaultApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@LocalVaultApp)
            androidLogger()
        }
    }
}