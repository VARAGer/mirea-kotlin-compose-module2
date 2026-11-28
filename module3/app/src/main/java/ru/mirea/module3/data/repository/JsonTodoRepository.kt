package ru.mirea.module3.data.repository

import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import ru.mirea.module3.domain.model.TodoItem
import ru.mirea.module3.domain.repository.TodoRepository

class JsonTodoRepository(private val read: suspend () -> List<TodoItem>) : TodoRepository {
    private val mutex = Mutex()
    private var cached: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock { currentItems() }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            cached = currentItems().map { item ->
                if (item.id == id) item.copy(isCompleted = !item.isCompleted) else item
            }
        }
    }

    private suspend fun currentItems(): List<TodoItem> = cached ?: read().also { cached = it }
}
