package com.xsoin.babygrowth.core.data.repo;

import com.xsoin.babygrowth.core.data.db.dao.ChildDao;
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
public final class ChildrenRepositoryImpl_Factory implements Factory<ChildrenRepositoryImpl> {
  private final Provider<ChildDao> childDaoProvider;

  public ChildrenRepositoryImpl_Factory(Provider<ChildDao> childDaoProvider) {
    this.childDaoProvider = childDaoProvider;
  }

  @Override
  public ChildrenRepositoryImpl get() {
    return newInstance(childDaoProvider.get());
  }

  public static ChildrenRepositoryImpl_Factory create(Provider<ChildDao> childDaoProvider) {
    return new ChildrenRepositoryImpl_Factory(childDaoProvider);
  }

  public static ChildrenRepositoryImpl newInstance(ChildDao childDao) {
    return new ChildrenRepositoryImpl(childDao);
  }
}
