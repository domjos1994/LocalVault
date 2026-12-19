package de.dojodev.local_vault

import de.dojodev.local_vault.feature.extraction.di.extractionModule
import de.dojodev.local_vault.platform.ocr.di.ocrModule
import de.dojodev.local_vault.platform.scanner.di.scannerModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            ocrModule,
            scannerModule,
            extractionModule,
        )
    }
}