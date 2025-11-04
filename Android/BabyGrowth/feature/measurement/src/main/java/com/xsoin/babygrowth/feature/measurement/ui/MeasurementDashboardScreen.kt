package com.xsoin.babygrowth.feature.measurement.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MeasurementDashboardScreen(
    childId: String?,
    onShowHistory: (String) -> Unit,
    onExport: (String) -> Unit
) {
    val safeChildId = childId ?: ""

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "成長儀表板")
        Text(text = if (safeChildId.isEmpty()) "請先選擇孩子" else "孩子 ID: $safeChildId")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { if (safeChildId.isNotEmpty()) onShowHistory(safeChildId) }) {
            Text(text = "查看歷史紀錄")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { if (safeChildId.isNotEmpty()) onExport(safeChildId) }) {
            Text(text = "匯出資料")
        }
    }
}
