package com.xsoin.babygrowth.core.data.sync;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class DriveSyncService_Factory implements Factory<DriveSyncService> {
  @Override
  public DriveSyncService get() {
    return newInstance();
  }

  public static DriveSyncService_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static DriveSyncService newInstance() {
    return new DriveSyncService();
  }

  private static final class InstanceHolder {
    private static final DriveSyncService_Factory INSTANCE = new DriveSyncService_Factory();
  }
}
