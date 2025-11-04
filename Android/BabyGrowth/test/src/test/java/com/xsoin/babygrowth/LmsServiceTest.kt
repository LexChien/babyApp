package com.xsoin.babygrowth

import com.xsoin.babygrowth.feature.measurement.domain.CalculateBmi
import kotlin.test.Test
import kotlin.test.assertEquals

class LmsServiceTest {
    @Test
    fun calculateBmi_useMetricValues() {
        val bmi = CalculateBmi.fromMetric(heightCm = 100.0, weightKg = 16.0)
        assertEquals(16.0, bmi, 0.001)
    }
}
