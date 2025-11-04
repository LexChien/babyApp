package com.xsoin.babygrowth.core.data.sync

import javax.inject.Inject
import javax.inject.Singleton
import timber.log.Timber

@Singleton
class DriveSyncService @Inject constructor() : SyncService {
    override suspend fun push(): Result<Unit> {
        Timber.d("Drive push placeholder")
        return Result.success(Unit)
    }

    override suspend fun pull(): Result<Unit> {
        Timber.d("Drive pull placeholder")
        return Result.success(Unit)
    }
}
