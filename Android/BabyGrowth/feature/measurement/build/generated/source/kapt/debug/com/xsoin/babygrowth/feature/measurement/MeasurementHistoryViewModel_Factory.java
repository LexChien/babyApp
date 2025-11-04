package com.xsoin.babygrowth.feature.measurement;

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
public final class MeasurementHistoryViewModel_Factory implements Factory<MeasurementHistoryViewModel> {
  private final Provider<MeasurementsRepository> measurementsRepositoryProvider;

  private final Provider<ChildrenRepository> childrenRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public MeasurementHistoryViewModel_Factory(
      Provider<MeasurementsRepository> measurementsRepositoryProvider,
      Provider<ChildrenRepository> childrenRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.measurementsRepositoryProvider = measurementsRepositoryProvider;
    this.childrenRepositoryProvider = childrenRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public MeasurementHistoryViewModel get() {
    return newInstance(measurementsRepositoryProvider.get(), childrenRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static MeasurementHistoryViewModel_Factory create(
      Provider<MeasurementsRepository> measurementsRepositoryProvider,
      Provider<ChildrenRepository> childrenRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new MeasurementHistoryViewModel_Factory(measurementsRepositoryProvider, childrenRepositoryProvider, savedStateHandleProvider);
  }

  public static MeasurementHistoryViewModel newInstance(
      MeasurementsRepository measurementsRepository, ChildrenRepository childrenRepository,
      SavedStateHandle savedStateHandle) {
    return new MeasurementHistoryViewModel(measurementsRepository, childrenRepository, savedStateHandle);
  }
}
