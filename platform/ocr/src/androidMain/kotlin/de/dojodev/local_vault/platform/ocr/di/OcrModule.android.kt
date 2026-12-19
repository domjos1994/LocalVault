package de.dojodev.local_vault.platform.ocr.di

import de.dojodev.local_vault.core.common.ocr.OcrEngine
import de.dojodev.local_vault.platform.ocr.AndroidOCREngine
import org.koin.dsl.module

actual val ocrModule = module {
    single<OcrEngine> { AndroidOCREngine() }
}