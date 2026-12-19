package de.dojodev.local_vault.platform.scanner.di

import de.dojodev.local_vault.core.common.scanner.DocumentScanner
import de.dojodev.local_vault.platform.scanner.AndroidScanner
import org.koin.dsl.module

actual val scannerModule = module {
    single<DocumentScanner> { AndroidScanner() }
}