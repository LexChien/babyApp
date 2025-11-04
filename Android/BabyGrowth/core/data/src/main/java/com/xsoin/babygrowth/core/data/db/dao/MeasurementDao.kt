package com.xsoin.babygrowth.core.data.db.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.xsoin.babygrowth.core.data.db.entity.MeasurementEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MeasurementDao {
    @Query("SELECT * FROM measurements WHERE childId = :childId ORDER BY dateEpochDay DESC")
    fun observeByChild(childId: String): Flow<List<MeasurementEntity>>

    @Query("SELECT * FROM measurements WHERE childId = :childId ORDER BY dateEpochDay DESC")
    fun pagingByChild(childId: String): PagingSource<Int, MeasurementEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: MeasurementEntity)

    @Query("DELETE FROM measurements WHERE id = :id")
    suspend fun deleteById(id: String)
}
