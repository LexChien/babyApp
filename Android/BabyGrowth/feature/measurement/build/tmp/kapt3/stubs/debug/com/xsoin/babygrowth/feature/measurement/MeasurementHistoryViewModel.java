package com.xsoin.babygrowth.feature.measurement;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rJ;\u0010\u0015\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0002\u0010\u001cR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001d"}, d2 = {"Lcom/xsoin/babygrowth/feature/measurement/MeasurementHistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "measurementsRepository", "Lcom/xsoin/babygrowth/core/data/repo/MeasurementsRepository;", "childrenRepository", "Lcom/xsoin/babygrowth/core/data/repo/ChildrenRepository;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lcom/xsoin/babygrowth/core/data/repo/MeasurementsRepository;Lcom/xsoin/babygrowth/core/data/repo/ChildrenRepository;Landroidx/lifecycle/SavedStateHandle;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/xsoin/babygrowth/feature/measurement/MeasurementHistoryUiState;", "childId", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "deleteMeasurement", "", "measurementId", "saveMeasurement", "date", "Lkotlinx/datetime/LocalDate;", "height", "", "weight", "headCircumference", "(Ljava/lang/String;Lkotlinx/datetime/LocalDate;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "measurement_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class MeasurementHistoryViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.xsoin.babygrowth.core.data.repo.MeasurementsRepository measurementsRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.xsoin.babygrowth.core.data.repo.ChildrenRepository childrenRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String childId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.xsoin.babygrowth.feature.measurement.MeasurementHistoryUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.xsoin.babygrowth.feature.measurement.MeasurementHistoryUiState> uiState = null;
    
    @javax.inject.Inject()
    public MeasurementHistoryViewModel(@org.jetbrains.annotations.NotNull()
    com.xsoin.babygrowth.core.data.repo.MeasurementsRepository measurementsRepository, @org.jetbrains.annotations.NotNull()
    com.xsoin.babygrowth.core.data.repo.ChildrenRepository childrenRepository, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.xsoin.babygrowth.feature.measurement.MeasurementHistoryUiState> getUiState() {
        return null;
    }
    
    public final void saveMeasurement(@org.jetbrains.annotations.Nullable()
    java.lang.String measurementId, @org.jetbrains.annotations.NotNull()
    kotlinx.datetime.LocalDate date, @org.jetbrains.annotations.Nullable()
    java.lang.Double height, @org.jetbrains.annotations.Nullable()
    java.lang.Double weight, @org.jetbrains.annotations.Nullable()
    java.lang.Double headCircumference) {
    }
    
    public final void deleteMeasurement(@org.jetbrains.annotations.NotNull()
    java.lang.String measurementId) {
    }
}