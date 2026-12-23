package de.dojodev.local_vault.feature.extraction.di

import de.dojodev.local_vault.feature.extraction.screens.ExtractionScreenViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val extractionModule = module {
    viewModelOf(::ExtractionScreenViewModel)
}

expect val extractionPlatformModule: Module