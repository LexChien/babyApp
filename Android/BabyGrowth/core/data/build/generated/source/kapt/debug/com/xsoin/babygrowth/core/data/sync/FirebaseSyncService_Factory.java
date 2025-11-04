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
public final class FirebaseSyncService_Factory implements Factory<FirebaseSyncService> {
  @Override
  public FirebaseSyncService get() {
    return newInstance();
  }

  public static FirebaseSyncService_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FirebaseSyncService newInstance() {
    return new FirebaseSyncService();
  }

  private static final class InstanceHolder {
    private static final FirebaseSyncService_Factory INSTANCE = new FirebaseSyncService_Factory();
  }
}
