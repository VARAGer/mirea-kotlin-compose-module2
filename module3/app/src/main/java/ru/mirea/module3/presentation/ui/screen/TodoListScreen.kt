package ru.mirea.module3.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.mirea.module3.presentation.ui.component.TodoRow
import ru.mirea.module3.presentation.viewmodel.TodoState

@Composable
fun TodoListScreen(state: TodoState, onRetry: () -> Unit, onToggle: (Int) -> Unit, onOpen: (Int) -> Unit) {
    when (state) {
        TodoState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        TodoState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Не удалось загрузить задачи")
                Button(onClick = onRetry) { Text("Повторить") }
            }
        }
        is TodoState.Content -> LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(state.items, key = { it.id }) { item ->
                TodoRow(item, { onToggle(item.id) }, { onOpen(item.id) })
            }
        }
    }
}
