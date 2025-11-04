package com.xsoin.babygrowth.core.data.repo;

import com.xsoin.babygrowth.core.data.db.dao.MeasurementDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class MeasurementsRepositoryImpl_Factory implements Factory<MeasurementsRepositoryImpl> {
  private final Provider<MeasurementDao> measurementDaoProvider;

  public MeasurementsRepositoryImpl_Factory(Provider<MeasurementDao> measurementDaoProvider) {
    this.measurementDaoProvider = measurementDaoProvider;
  }

  @Override
  public MeasurementsRepositoryImpl get() {
    return newInstance(measurementDaoProvider.get());
  }

  public static MeasurementsRepositoryImpl_Factory create(
      Provider<MeasurementDao> measurementDaoProvider) {
    return new MeasurementsRepositoryImpl_Factory(measurementDaoProvider);
  }

  public static MeasurementsRepositoryImpl newInstance(MeasurementDao measurementDao) {
    return new MeasurementsRepositoryImpl(measurementDao);
  }
}
