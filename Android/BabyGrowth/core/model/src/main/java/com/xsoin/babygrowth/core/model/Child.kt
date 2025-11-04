package com.xsoin.babygrowth.core.model

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class Child(
    val id: String,
    val name: String,
    @Serializable(with = LocalDateIso8601Serializer::class)
    val birthDate: LocalDate,
    val sex: Sex,
    val isPreterm: Boolean = false,
    val notes: String? = null
)

@Serializable
enum class Sex {
    MALE,
    FEMALE,
    OTHER
}
