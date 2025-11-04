package com.xsoin.babygrowth.core.data.di

import android.content.Context
import androidx.room.Room
import com.xsoin.babygrowth.core.data.db.AppDatabase
import com.xsoin.babygrowth.core.data.db.dao.ChildDao
import com.xsoin.babygrowth.core.data.db.dao.MeasurementDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "growth.db"
        ).fallbackToDestructiveMigration().build()

    @Provides
    fun provideChildDao(database: AppDatabase): ChildDao = database.childDao()

    @Provides
    fun provideMeasurementDao(database: AppDatabase): MeasurementDao = database.measurementDao()
}
