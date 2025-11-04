package com.xsoin.babygrowth.benchmark

import androidx.benchmark.macro.ExperimentalBenchmarkConfigApi
import androidx.benchmark.macro.MacrobenchmarkRule
import androidx.benchmark.macro.StartupMode
import androidx.benchmark.macro.StartupTimingMetric
import androidx.benchmark.macro.measureRepeated
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalBenchmarkConfigApi::class)
class StartupBenchmark {

    @get:Rule
    val benchmarkRule = MacrobenchmarkRule()

    @Test
    fun coldStartup() = benchmarkRule.measureRepeated(
        packageName = "com.xsoin.babygrowth",
        metrics = listOf(StartupTimingMetric()),
        startupMode = StartupMode.COLD,
        iterations = 3
    ) {
        startActivityAndWait()
    }
}
