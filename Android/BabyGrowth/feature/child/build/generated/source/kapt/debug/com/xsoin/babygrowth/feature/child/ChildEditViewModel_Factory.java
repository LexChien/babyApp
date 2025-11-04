package com.xsoin.babygrowth.feature.child;

import androidx.lifecycle.SavedStateHandle;
import com.xsoin.babygrowth.core.data.repo.ChildrenRepository;
import com.xsoin.babygrowth.core.data.repo.MeasurementsRepository;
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
public final class ChildEditViewModel_Factory implements Factory<ChildEditViewModel> {
  private final Provider<ChildrenRepository> childrenRepositoryProvider;

  private final Provider<MeasurementsRepository> measurementsRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public ChildEditViewModel_Factory(Provider<ChildrenRepository> childrenRepositoryProvider,
      Provider<MeasurementsRepository> measurementsRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.childrenRepositoryProvider = childrenRepositoryProvider;
    this.measurementsRepositoryProvider = measurementsRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public ChildEditViewModel get() {
    return newInstance(childrenRepositoryProvider.get(), measurementsRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static ChildEditViewModel_Factory create(
      Provider<ChildrenRepository> childrenRepositoryProvider,
      Provider<MeasurementsRepository> measurementsRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new ChildEditViewModel_Factory(childrenRepositoryProvider, measurementsRepositoryProvider, savedStateHandleProvider);
  }

  public static ChildEditViewModel newInstance(ChildrenRepository childrenRepository,
      MeasurementsRepository measurementsRepository, SavedStateHandle savedStateHandle) {
    return new ChildEditViewModel(childrenRepository, measurementsRepository, savedStateHandle);
  }
}
