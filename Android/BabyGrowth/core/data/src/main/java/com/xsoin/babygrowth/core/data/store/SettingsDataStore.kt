package com.xsoin.babygrowth.core.data.store

import com.xsoin.babygrowth.core.model.ReminderPreferences
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Singleton
class SettingsDataStore @Inject constructor() {
    private val reminderState = MutableStateFlow(
        ReminderPreferences(isEnabled = false, cadenceDays = 30, hourOfDay = 9)
    )

    val reminderPreferences: StateFlow<ReminderPreferences> = reminderState.asStateFlow()

    suspend fun updateReminderPreferences(transform: (ReminderPreferences) -> ReminderPreferences) {
        reminderState.value = transform(reminderState.value)
    }
}
