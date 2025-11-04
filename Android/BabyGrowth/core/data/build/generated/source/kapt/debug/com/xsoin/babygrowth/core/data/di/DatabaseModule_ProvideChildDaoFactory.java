package com.xsoin.babygrowth.core.data.di;

import com.xsoin.babygrowth.core.data.db.AppDatabase;
import com.xsoin.babygrowth.core.data.db.dao.ChildDao;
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
public final class DatabaseModule_ProvideChildDaoFactory implements Factory<ChildDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideChildDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public ChildDao get() {
    return provideChildDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideChildDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideChildDaoFactory(databaseProvider);
  }

  public static ChildDao provideChildDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideChildDao(database));
  }
}
