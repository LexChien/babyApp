package com.xsoin.babygrowth.core.data.repo

import com.xsoin.babygrowth.core.model.Measurement
import kotlinx.coroutines.flow.Flow

interface MeasurementsRepository {
    fun observeMeasurements(childId: String): Flow<List<Measurement>>
    suspend fun upsert(measurement: Measurement)
    suspend fun delete(measurementId: String)
}
