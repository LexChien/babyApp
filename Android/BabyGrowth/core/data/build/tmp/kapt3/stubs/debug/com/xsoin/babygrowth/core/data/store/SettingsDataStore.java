package com.xsoin.babygrowth.core.data.store;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\"\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\rH\u0086@\u00a2\u0006\u0002\u0010\u000eR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/xsoin/babygrowth/core/data/store/SettingsDataStore;", "", "()V", "reminderPreferences", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/xsoin/babygrowth/core/model/ReminderPreferences;", "getReminderPreferences", "()Lkotlinx/coroutines/flow/StateFlow;", "reminderState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "updateReminderPreferences", "", "transform", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "data_debug"})
public final class SettingsDataStore {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.xsoin.babygrowth.core.model.ReminderPreferences> reminderState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.xsoin.babygrowth.core.model.ReminderPreferences> reminderPreferences = null;
    
    @javax.inject.Inject()
    public SettingsDataStore() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.xsoin.babygrowth.core.model.ReminderPreferences> getReminderPreferences() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateReminderPreferences(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.xsoin.babygrowth.core.model.ReminderPreferences, com.xsoin.babygrowth.core.model.ReminderPreferences> transform, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}