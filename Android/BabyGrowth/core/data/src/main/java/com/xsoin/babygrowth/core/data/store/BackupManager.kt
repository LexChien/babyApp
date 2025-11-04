package com.xsoin.babygrowth.core.data.store

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BackupManager @Inject constructor() {
    suspend fun scheduleBackup() {
        // TODO Implement backup scheduling once sync backend is selected.
    }

    suspend fun performManualBackup(): Boolean {
        // TODO Trigger immediate backup.
        return true
    }
}
