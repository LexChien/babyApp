package com.xsoin.babygrowth.feature.measurement.ui

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.xsoin.babygrowth.feature.measurement.MeasurementHistoryUiState
import com.xsoin.babygrowth.feature.measurement.MeasurementHistoryViewModel
import com.xsoin.babygrowth.feature.measurement.MeasurementItem
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlinx.datetime.LocalDate
import kotlinx.datetime.toJavaLocalDate

private val displayFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

@Composable
fun MeasurementHistoryScreen(
    onBack: () -> Unit,
    viewModel: MeasurementHistoryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var editorState by remember { mutableStateOf<MeasurementEditorState?>(null) }

    Scaffold(
        floatingActionButton = {
            if (uiState.errorMessage == null) {
                FloatingActionButton(onClick = {
                    editorState = MeasurementEditorState(
                        measurementId = null,
                        date = uiState.maxDate ?: LocalDate(2024, 1, 1)
                    )
                }) {
                    Icon(Icons.Default.Add, contentDescription = "新增紀錄")
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(text = "成長紀錄", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            if (uiState.childName.isNotEmpty()) {
                Text(text = "孩子：${uiState.childName}")
            }
            Spacer(modifier = Modifier.height(16.dp))

            MeasurementList(
                uiState = uiState,
                onEdit = { item ->
                    editorState = MeasurementEditorState(
                        measurementId = item.id,
                        date = item.date,
                        heightText = item.heightCm?.toString().orEmpty(),
                        weightText = item.weightKg?.toString().orEmpty(),
                        headText = item.headCircumferenceCm?.toString().orEmpty()
                    )
                },
                onDelete = { id -> viewModel.deleteMeasurement(id) }
            )

            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onBack) {
                Text("返回")
            }
        }
    }

    editorState?.let { state ->
        MeasurementEditorDialog(
            state = state,
            minDate = uiState.minDate ?: LocalDate(1900, 1, 1),
            maxDate = uiState.maxDate ?: LocalDate(2100, 1, 1),
            onDismiss = { editorState = null },
            onConfirm = { updated ->
                viewModel.saveMeasurement(
                    measurementId = updated.measurementId,
                    date = updated.date,
                    height = updated.heightText.toDoubleOrNullSafe(),
                    weight = updated.weightText.toDoubleOrNullSafe(),
                    headCircumference = updated.headText.toDoubleOrNullSafe()
                )
                editorState = null
            }
        )
    }
}

@Composable
private fun MeasurementList(
    uiState: MeasurementHistoryUiState,
    onEdit: (MeasurementItem) -> Unit,
    onDelete: (String) -> Unit
) {
    when {
        uiState.isLoading -> Text("載入中…")
        uiState.errorMessage != null -> Text(uiState.errorMessage)
        uiState.measurements.isEmpty() -> Text("尚未有成長紀錄")
        else -> LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(uiState.measurements, key = { it.id }) { item ->
                MeasurementRow(item = item, onEdit = onEdit, onDelete = onDelete)
            }
        }
    }
}

@Composable
private fun MeasurementRow(
    item: MeasurementItem,
    onEdit: (MeasurementItem) -> Unit,
    onDelete: (String) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = item.date.toJavaLocalDate().format(displayFormatter), style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text("身高：${item.heightCm?.let { "${it} cm" } ?: "--"}")
            Text("體重：${item.weightKg?.let { "${it} kg" } ?: "--"}")
            Text("頭圍：${item.headCircumferenceCm?.let { "${it} cm" } ?: "--"}")
            Spacer(modifier = Modifier.height(12.dp))
            Row {
                TextButton(onClick = { onEdit(item) }) {
                    Text("編輯")
                }
                TextButton(onClick = { onDelete(item.id) }) {
                    Text("刪除")
                }
            }
        }
    }
}

data class MeasurementEditorState(
    val measurementId: String?,
    val date: LocalDate,
    val heightText: String = "",
    val weightText: String = "",
    val headText: String = ""
)

@Composable
private fun MeasurementEditorDialog(
    state: MeasurementEditorState,
    minDate: LocalDate,
    maxDate: LocalDate,
    onDismiss: () -> Unit,
    onConfirm: (MeasurementEditorState) -> Unit
) {
    val context = LocalContext.current
    var heightText by remember(state.measurementId) { mutableStateOf(state.heightText) }
    var weightText by remember(state.measurementId) { mutableStateOf(state.weightText) }
    var headText by remember(state.measurementId) { mutableStateOf(state.headText) }
    var selectedDate by remember(state.measurementId) { mutableStateOf(state.date) }
    var validationError by remember { mutableStateOf<String?>(null) }

    val showDatePicker = {
        val current = selectedDate.toJavaLocalDate()
        val zoneId = ZoneId.systemDefault()
        val dialog = DatePickerDialog(
            context,
            { _, year, month, day ->
                selectedDate = LocalDate(year, month + 1, day)
            },
            current.year,
            current.monthValue - 1,
            current.dayOfMonth
        )
        dialog.datePicker.minDate = minDate.toJavaLocalDate().atStartOfDay(zoneId).toInstant().toEpochMilli()
        dialog.datePicker.maxDate = maxDate.toJavaLocalDate().atStartOfDay(zoneId).toInstant().toEpochMilli()
        dialog.show()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (state.measurementId == null) "新增紀錄" else "編輯紀錄") },
        text = {
            Column {
                TextButton(onClick = showDatePicker) {
                    Text(text = selectedDate.toJavaLocalDate().format(displayFormatter))
                }
                Spacer(modifier = Modifier.height(8.dp))
                MeasurementValueField(
                    value = heightText,
                    onValueChanged = { heightText = it },
                    label = "身高 (cm)"
                )
                Spacer(modifier = Modifier.height(8.dp))
                MeasurementValueField(
                    value = weightText,
                    onValueChanged = { weightText = it },
                    label = "體重 (kg)"
                )
                Spacer(modifier = Modifier.height(8.dp))
                MeasurementValueField(
                    value = headText,
                    onValueChanged = { headText = it },
                    label = "頭圍 (cm)"
                )
                validationError?.let {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (heightText.isNotBlank() && heightText.toDoubleOrNull() == null ||
                    weightText.isNotBlank() && weightText.toDoubleOrNull() == null ||
                    headText.isNotBlank() && headText.toDoubleOrNull() == null
                ) {
                    validationError = "請輸入正確的數字格式"
                } else {
                    onConfirm(
                        state.copy(
                            date = selectedDate,
                            heightText = heightText.trim(),
                            weightText = weightText.trim(),
                            headText = headText.trim()
                        )
                    )
                }
            }) {
                Text("儲存")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("取消")
            }
        }
    )
}

@Composable
private fun MeasurementValueField(
    value: String,
    onValueChanged: (String) -> Unit,
    label: String
) {
    TextField(
        value = value,
        onValueChange = onValueChanged,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Decimal)
    )
}

private fun String.toDoubleOrNullSafe(): Double? = trim().takeIf { it.isNotEmpty() }?.toDoubleOrNull()
