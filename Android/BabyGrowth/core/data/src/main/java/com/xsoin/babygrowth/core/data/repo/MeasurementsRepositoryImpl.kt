package com.xsoin.babygrowth.core.data.repo

import com.xsoin.babygrowth.core.data.db.dao.MeasurementDao
import com.xsoin.babygrowth.core.data.db.entity.toEntity
import com.xsoin.babygrowth.core.data.db.entity.toModel
import com.xsoin.babygrowth.core.model.Measurement
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Singleton
class MeasurementsRepositoryImpl @Inject constructor(
    private val measurementDao: MeasurementDao
) : MeasurementsRepository {

    override fun observeMeasurements(childId: String): Flow<List<Measurement>> =
        measurementDao.observeByChild(childId).map { entries -> entries.map { it.toModel() } }

    override suspend fun upsert(measurement: Measurement) {
        measurementDao.upsert(measurement.toEntity())
    }

    override suspend fun delete(measurementId: String) {
        measurementDao.deleteById(measurementId)
    }
}
