package com.xsoin.babygrowth.core.data.di;

import com.xsoin.babygrowth.core.data.db.AppDatabase;
import com.xsoin.babygrowth.core.data.db.dao.MeasurementDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class DatabaseModule_ProvideMeasurementDaoFactory implements Factory<MeasurementDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideMeasurementDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public MeasurementDao get() {
    return provideMeasurementDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideMeasurementDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideMeasurementDaoFactory(databaseProvider);
  }

  public static MeasurementDao provideMeasurementDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideMeasurementDao(database));
  }
}
