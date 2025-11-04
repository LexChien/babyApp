package com.xsoin.babygrowth.feature.measurement.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0002\u001aB\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\rH\u0003\u001a \u0010\u000e\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007\u001a8\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\r2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\rH\u0003\u001a8\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00162\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\r2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\rH\u0003\u001a,\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00182\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\r2\u0006\u0010\u001e\u001a\u00020\u0018H\u0003\u001a\u0013\u0010\u001f\u001a\u0004\u0018\u00010 *\u00020\u0018H\u0002\u00a2\u0006\u0002\u0010!\"\u0016\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2 = {"displayFormatter", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "MeasurementEditorDialog", "", "state", "Lcom/xsoin/babygrowth/feature/measurement/ui/MeasurementEditorState;", "minDate", "Lkotlinx/datetime/LocalDate;", "maxDate", "onDismiss", "Lkotlin/Function0;", "onConfirm", "Lkotlin/Function1;", "MeasurementHistoryScreen", "onBack", "viewModel", "Lcom/xsoin/babygrowth/feature/measurement/MeasurementHistoryViewModel;", "MeasurementList", "uiState", "Lcom/xsoin/babygrowth/feature/measurement/MeasurementHistoryUiState;", "onEdit", "Lcom/xsoin/babygrowth/feature/measurement/MeasurementItem;", "onDelete", "", "MeasurementRow", "item", "MeasurementValueField", "value", "onValueChanged", "label", "toDoubleOrNullSafe", "", "(Ljava/lang/String;)Ljava/lang/Double;", "measurement_debug"})
public final class MeasurementHistoryScreenKt {
    private static final java.time.format.DateTimeFormatter displayFormatter = null;
    
    @androidx.compose.runtime.Composable()
    public static final void MeasurementHistoryScreen(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    com.xsoin.babygrowth.feature.measurement.MeasurementHistoryViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void MeasurementList(com.xsoin.babygrowth.feature.measurement.MeasurementHistoryUiState uiState, kotlin.jvm.functions.Function1<? super com.xsoin.babygrowth.feature.measurement.MeasurementItem, kotlin.Unit> onEdit, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDelete) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void MeasurementRow(com.xsoin.babygrowth.feature.measurement.MeasurementItem item, kotlin.jvm.functions.Function1<? super com.xsoin.babygrowth.feature.measurement.MeasurementItem, kotlin.Unit> onEdit, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDelete) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void MeasurementEditorDialog(com.xsoin.babygrowth.feature.measurement.ui.MeasurementEditorState state, kotlinx.datetime.LocalDate minDate, kotlinx.datetime.LocalDate maxDate, kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss, kotlin.jvm.functions.Function1<? super com.xsoin.babygrowth.feature.measurement.ui.MeasurementEditorState, kotlin.Unit> onConfirm) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void MeasurementValueField(java.lang.String value, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onValueChanged, java.lang.String label) {
    }
    
    private static final java.lang.Double toDoubleOrNullSafe(java.lang.String $this$toDoubleOrNullSafe) {
        return null;
    }
}