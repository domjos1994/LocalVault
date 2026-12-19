package de.dojodev.local_vault.platform.ocr

import de.dojodev.local_vault.core.common.ocr.OcrEngine
import de.dojodev.local_vault.core.common.ocr.OcrResult

class AndroidOCREngine : OcrEngine {
    override suspend fun recognize(image: ByteArray): OcrResult {
        TODO("Not yet implemented")
    }
}