package ru.mirea.module3.presentation.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import ru.mirea.module3.domain.model.TodoItem

@Composable
fun TodoRow(item: TodoItem, onToggle: () -> Unit, onOpen: () -> Unit) {
    Card(onClick = onOpen, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(vertical = 8.dp, horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = item.isCompleted,
                onCheckedChange = { onToggle() },
                modifier = Modifier.testTag("todo-checkbox-${item.id}").semantics {
                    contentDescription = "Статус задачи «${item.title}»"
                }
            )
            Column(Modifier.padding(start = 8.dp)) {
                Text(item.title, style = MaterialTheme.typography.titleMedium)
                Text(todoStatus(item.isCompleted), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

internal fun todoStatus(isCompleted: Boolean): String = if (isCompleted) "Выполнена" else "В работе"
