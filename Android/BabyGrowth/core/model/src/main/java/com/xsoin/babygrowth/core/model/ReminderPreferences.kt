package com.xsoin.babygrowth.core.model

import kotlinx.serialization.Serializable

@Serializable
data class ReminderPreferences(
    val isEnabled: Boolean,
    val cadenceDays: Int,
    val hourOfDay: Int
)
