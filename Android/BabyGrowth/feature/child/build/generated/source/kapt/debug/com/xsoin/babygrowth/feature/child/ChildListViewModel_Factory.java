package com.xsoin.babygrowth.feature.child;

import com.xsoin.babygrowth.core.data.repo.ChildrenRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class ChildListViewModel_Factory implements Factory<ChildListViewModel> {
  private final Provider<ChildrenRepository> repositoryProvider;

  public ChildListViewModel_Factory(Provider<ChildrenRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ChildListViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ChildListViewModel_Factory create(Provider<ChildrenRepository> repositoryProvider) {
    return new ChildListViewModel_Factory(repositoryProvider);
  }

  public static ChildListViewModel newInstance(ChildrenRepository repository) {
    return new ChildListViewModel(repository);
  }
}
