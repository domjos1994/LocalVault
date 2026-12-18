package de.dojodev.local_vault.core.common.ocr

data class OcrBlock(
    val text: String,
    val confidence: Float? = null
)
