package com.xsoin.babygrowth.feature.measurement.domain

import kotlin.math.pow

object CalculateBmi {
    fun fromMetric(heightCm: Double, weightKg: Double): Double {
        val heightMeters = heightCm / 100.0
        if (heightMeters <= 0.0) return 0.0
        return weightKg / heightMeters.pow(2.0)
    }
}
