package com.xsoin.babygrowth.feature.child;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\rJ\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\rJ\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\rJ\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\rJ\u0014\u0010\u001e\u001a\u00020\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006 "}, d2 = {"Lcom/xsoin/babygrowth/feature/child/ChildEditViewModel;", "Landroidx/lifecycle/ViewModel;", "childrenRepository", "Lcom/xsoin/babygrowth/core/data/repo/ChildrenRepository;", "measurementsRepository", "Lcom/xsoin/babygrowth/core/data/repo/MeasurementsRepository;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lcom/xsoin/babygrowth/core/data/repo/ChildrenRepository;Lcom/xsoin/babygrowth/core/data/repo/MeasurementsRepository;Landroidx/lifecycle/SavedStateHandle;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/xsoin/babygrowth/feature/child/ChildEditUiState;", "childIdFromArgs", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "delete", "", "onDeleted", "Lkotlin/Function0;", "onBirthDateChanged", "date", "Lkotlinx/datetime/LocalDate;", "onHeadCircumferenceChanged", "value", "onHeightChanged", "onNameChanged", "onWeightChanged", "save", "onSaved", "child_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ChildEditViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.xsoin.babygrowth.core.data.repo.ChildrenRepository childrenRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.xsoin.babygrowth.core.data.repo.MeasurementsRepository measurementsRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.xsoin.babygrowth.feature.child.ChildEditUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.xsoin.babygrowth.feature.child.ChildEditUiState> uiState = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String childIdFromArgs = null;
    
    @javax.inject.Inject()
    public ChildEditViewModel(@org.jetbrains.annotations.NotNull()
    com.xsoin.babygrowth.core.data.repo.ChildrenRepository childrenRepository, @org.jetbrains.annotations.NotNull()
    com.xsoin.babygrowth.core.data.repo.MeasurementsRepository measurementsRepository, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.xsoin.babygrowth.feature.child.ChildEditUiState> getUiState() {
        return null;
    }
    
    public final void onNameChanged(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onBirthDateChanged(@org.jetbrains.annotations.NotNull()
    kotlinx.datetime.LocalDate date) {
    }
    
    public final void onHeightChanged(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onWeightChanged(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void onHeadCircumferenceChanged(@org.jetbrains.annotations.NotNull()
    java.lang.String value) {
    }
    
    public final void save(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onSaved) {
    }
    
    public final void delete(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDeleted) {
    }
}