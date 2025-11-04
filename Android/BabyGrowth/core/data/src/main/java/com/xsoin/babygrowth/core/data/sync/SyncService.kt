package com.xsoin.babygrowth.core.data.sync

interface SyncService {
    suspend fun push(): Result<Unit>
    suspend fun pull(): Result<Unit>
}
