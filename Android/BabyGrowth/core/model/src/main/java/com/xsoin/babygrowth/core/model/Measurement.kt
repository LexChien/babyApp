package com.xsoin.babygrowth.core.model

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class Measurement(
    val id: String,
    val childId: String,
    @Serializable(with = LocalDateIso8601Serializer::class)
    val date: LocalDate,
    val heightCm: Double? = null,
    val weightKg: Double? = null,
    val headCircumferenceCm: Double? = null,
    val note: String? = null
)

@Serializable
data class MeasurementSeries(
    val childId: String,
    val points: List<Measurement>
)
