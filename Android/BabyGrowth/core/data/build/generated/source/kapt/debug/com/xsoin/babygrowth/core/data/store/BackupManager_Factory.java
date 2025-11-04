package com.xsoin.babygrowth.core.data.store;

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
public final class BackupManager_Factory implements Factory<BackupManager> {
  @Override
  public BackupManager get() {
    return newInstance();
  }

  public static BackupManager_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static BackupManager newInstance() {
    return new BackupManager();
  }

  private static final class InstanceHolder {
    private static final BackupManager_Factory INSTANCE = new BackupManager_Factory();
  }
}
