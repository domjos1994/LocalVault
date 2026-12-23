package de.dojodev.local_vault.di

import de.dojodev.local_vaul.core.crypto.di.cryptoModule
import de.dojodev.local_vaul.core.crypto.di.cryptoPlatformModule
import de.dojodev.local_vault.core.data.di.dataModule
import de.dojodev.local_vault.core.data.di.dataPlatformModule
import de.dojodev.local_vault.feature.archive.di.archiveModule
import de.dojodev.local_vault.feature.archive.di.archivePlatformModule
import de.dojodev.local_vault.feature.backup.di.backupModule
import de.dojodev.local_vault.feature.backup.di.backupPlatformModule
import de.dojodev.local_vault.feature.budget.di.budgetModule
import de.dojodev.local_vault.feature.budget.di.budgetPlatformModule
import de.dojodev.local_vault.feature.contracts.di.contractsModule
import de.dojodev.local_vault.feature.contracts.di.contractsPlatformModule
import de.dojodev.local_vault.feature.dashboard.di.dashboardModule
import de.dojodev.local_vault.feature.dashboard.di.dashboardPlatformModule
import de.dojodev.local_vault.feature.extraction.di.extractionModule
import de.dojodev.local_vault.feature.extraction.di.extractionPlatformModule
import de.dojodev.local_vault.feature.onboarding.di.onBoardingModule
import de.dojodev.local_vault.feature.onboarding.di.onBoardingPlatformModule
import de.dojodev.local_vault.feature.scan.di.scanModule
import de.dojodev.local_vault.feature.scan.di.scanPlatformModule
import de.dojodev.local_vault.feature.search.di.searchModule
import de.dojodev.local_vault.feature.search.di.searchPlatformModule
import de.dojodev.local_vault.feature.settings.di.settingsModule
import de.dojodev.local_vault.feature.settings.di.settingsPlatformModule
import de.dojodev.local_vault.platform.ocr.di.ocrModule
import de.dojodev.local_vault.platform.scanner.di.scannerModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(

            // platform
            ocrModule,
            scannerModule,

            // core
            cryptoModule,
            cryptoPlatformModule,
            dataModule,
            dataPlatformModule,

            // feature
            archiveModule,
            archivePlatformModule,
            backupModule,
            backupPlatformModule,
            budgetModule,
            budgetPlatformModule,
            contractsModule,
            contractsPlatformModule,
            dashboardModule,
            dashboardPlatformModule,
            extractionModule,
            extractionPlatformModule,
            onBoardingModule,
            onBoardingPlatformModule,
            scanModule,
            scanPlatformModule,
            searchModule,
            searchPlatformModule,
            settingsModule,
            settingsPlatformModule
        )
    }
}