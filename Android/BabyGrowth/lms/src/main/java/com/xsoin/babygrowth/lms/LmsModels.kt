package com.xsoin.babygrowth.lms

import kotlinx.serialization.Serializable

@Serializable
data class LmsEntry(
    val ageDays: Int,
    val l: Double,
    val m: Double,
    val s: Double
)

@Serializable
data class LmsTable(val entries: List<LmsEntry>)
