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
public final class SettingsDataStore_Factory implements Factory<SettingsDataStore> {
  @Override
  public SettingsDataStore get() {
    return newInstance();
  }

  public static SettingsDataStore_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static SettingsDataStore newInstance() {
    return new SettingsDataStore();
  }

  private static final class InstanceHolder {
    private static final SettingsDataStore_Factory INSTANCE = new SettingsDataStore_Factory();
  }
}
