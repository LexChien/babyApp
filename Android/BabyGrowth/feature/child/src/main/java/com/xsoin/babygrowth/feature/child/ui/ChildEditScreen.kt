package com.xsoin.babygrowth.feature.child.ui

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.xsoin.babygrowth.feature.child.ChildEditUiState
import com.xsoin.babygrowth.feature.child.ChildEditViewModel
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlinx.datetime.LocalDate
import kotlinx.datetime.toJavaLocalDate

private val displayFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

@Composable
fun ChildEditScreen(
    onNavigateUp: () -> Unit,
    viewModel: ChildEditViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    val onPickDate = {
        val current = uiState.birthDate.toJavaLocalDate()
        val zoneId = ZoneId.systemDefault()
        val dialog = DatePickerDialog(
            context,
            { _, year, month, day ->
                viewModel.onBirthDateChanged(LocalDate(year, month + 1, day))
            },
            current.year,
            current.monthValue - 1,
            current.dayOfMonth
        )
        dialog.datePicker.minDate = uiState.minBirthDate.toJavaLocalDate()
            .atStartOfDay(zoneId)
            .toInstant()
            .toEpochMilli()
        dialog.datePicker.maxDate = uiState.maxBirthDate.toJavaLocalDate()
            .atStartOfDay(zoneId)
            .toInstant()
            .toEpochMilli()
        dialog.show()
    }

    ChildEditContent(
        uiState = uiState,
        onNameChanged = viewModel::onNameChanged,
        onHeightChanged = viewModel::onHeightChanged,
        onWeightChanged = viewModel::onWeightChanged,
        onHeadCircumferenceChanged = viewModel::onHeadCircumferenceChanged,
        onSaveClicked = { viewModel.save(onNavigateUp) },
        onDeleteClicked = { viewModel.delete(onNavigateUp) },
        onPickDate = onPickDate
    )
}

@Composable
private fun ChildEditContent(
    uiState: ChildEditUiState,
    onNameChanged: (String) -> Unit,
    onHeightChanged: (String) -> Unit,
    onWeightChanged: (String) -> Unit,
    onHeadCircumferenceChanged: (String) -> Unit,
    onSaveClicked: () -> Unit,
    onDeleteClicked: () -> Unit,
    onPickDate: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        TextField(
            value = uiState.name,
            onValueChange = onNameChanged,
            label = { Text("孩子姓名") },
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isSaving,
            singleLine = true
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = "生日", style = MaterialTheme.typography.labelMedium)
                Text(
                    text = uiState.birthDate.toJavaLocalDate().format(displayFormatter),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Button(onClick = onPickDate, enabled = !uiState.isSaving) {
                Text("選擇日期")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = uiState.heightInput,
            onValueChange = onHeightChanged,
            label = { Text("身高 (cm)") },
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isSaving,
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = uiState.weightInput,
            onValueChange = onWeightChanged,
            label = { Text("體重 (kg)") },
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isSaving,
            singleLine = true
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = uiState.headCircumferenceInput,
            onValueChange = onHeadCircumferenceChanged,
            label = { Text("頭圍 (cm)") },
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isSaving,
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))
        if (uiState.errorMessage != null) {
            Text(
                text = uiState.errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
        Button(
            onClick = onSaveClicked,
            enabled = uiState.isSaveEnabled,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = if (uiState.isSaving) "儲存中..." else "儲存")
        }
        if (uiState.isExisting) {
            Spacer(modifier = Modifier.height(12.dp))
            TextButton(
                onClick = onDeleteClicked,
                enabled = !uiState.isSaving,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("刪除孩子")
            }
        }
    }
}
