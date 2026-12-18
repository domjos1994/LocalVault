package de.dojodev.local_vault.core.common.ocr

data class OcrResult(
    val text: String,
    val blocks: List<OcrBlock> = emptyList()
)
