package ru.mirea.module3.data.model

import ru.mirea.module3.domain.model.TodoItem

internal data class TodoItemDto(val id: Int, val title: String, val description: String, val isCompleted: Boolean) {
    fun toDomain() = TodoItem(id, title, description, isCompleted)
}
