package de.dojodev.local_vault.core.common.scanner

interface DocumentScanner {
    suspend fun scan(): ScanResult
}