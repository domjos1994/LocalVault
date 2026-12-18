package de.dojodev.local_vault.core.common.ocr

interface OcrEngine {
    suspend fun recognize(image: ByteArray): OcrResult
}