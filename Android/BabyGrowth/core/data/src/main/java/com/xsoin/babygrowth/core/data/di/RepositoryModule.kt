package com.xsoin.babygrowth.core.data.di

import com.xsoin.babygrowth.core.data.repo.ChildrenRepository
import com.xsoin.babygrowth.core.data.repo.ChildrenRepositoryImpl
import com.xsoin.babygrowth.core.data.repo.MeasurementsRepository
import com.xsoin.babygrowth.core.data.repo.MeasurementsRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindChildrenRepository(impl: ChildrenRepositoryImpl): ChildrenRepository

    @Binds
    @Singleton
    abstract fun bindMeasurementsRepository(impl: MeasurementsRepositoryImpl): MeasurementsRepository
}
