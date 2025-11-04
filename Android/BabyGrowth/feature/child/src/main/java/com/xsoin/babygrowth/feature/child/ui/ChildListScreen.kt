package com.xsoin.babygrowth.feature.child.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.xsoin.babygrowth.feature.child.ChildListUiState
import com.xsoin.babygrowth.feature.child.ChildListViewModel
import kotlinx.datetime.toJavaLocalDate
import java.time.format.DateTimeFormatter

private val dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

@Composable
fun ChildListScreen(
    onAddChild: () -> Unit,
    onChildSelected: (String) -> Unit,
    onEditChild: (String) -> Unit,
    viewModel: ChildListViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState.collectAsState().value

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onAddChild) {
            Text(text = "新增孩子")
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (uiState.children.isEmpty()) {
                item {
                    Text(
                        text = "尚未建立孩子資料",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {
                items(uiState.children, key = { it.id }) { child ->
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = child.name,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "生日：${child.birthDate.toJavaLocalDate().format(dateFormatter)}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Row(Modifier.padding(top = 12.dp)) {
                                TextButton(onClick = { onChildSelected(child.id) }) {
                                    Text("查看紀錄")
                                }
                                TextButton(onClick = { onEditChild(child.id) }) {
                                    Text("編輯")
                                }
                                TextButton(onClick = { viewModel.deleteChild(child.id) }) {
                                    Text("刪除")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
