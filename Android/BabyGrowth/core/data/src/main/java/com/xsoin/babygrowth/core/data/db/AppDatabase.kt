package com.xsoin.babygrowth.core.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.xsoin.babygrowth.core.data.db.dao.ChildDao
import com.xsoin.babygrowth.core.data.db.dao.MeasurementDao
import com.xsoin.babygrowth.core.data.db.entity.ChildEntity
import com.xsoin.babygrowth.core.data.db.entity.MeasurementEntity
import com.xsoin.babygrowth.core.data.db.util.SexConverter

@Database(
    entities = [ChildEntity::class, MeasurementEntity::class],
    version = 1,
    exportSchema = true
)
@TypeConverters(SexConverter::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun childDao(): ChildDao
    abstract fun measurementDao(): MeasurementDao
}
