package ru.mirea.module3.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.mirea.module3.presentation.ui.component.todoStatus
import ru.mirea.module3.presentation.viewmodel.TodoState

@Composable
fun TodoDetailScreen(state: TodoState, id: Int, onBack: () -> Unit) {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        when (state) {
            TodoState.Loading -> CircularProgressIndicator()
            TodoState.Error -> Text("Не удалось загрузить задачу")
            is TodoState.Content -> {
                val item = state.items.firstOrNull { it.id == id }
                if (item == null) {
                    Text("Задача не найдена")
                } else {
                    Text(item.title, style = MaterialTheme.typography.headlineSmall)
                    Text(item.description)
                    Text(todoStatus(item.isCompleted), style = MaterialTheme.typography.labelLarge)
                }
            }
        }
        Button(onClick = onBack) { Text("Назад") }
    }
}
