package ru.mirea.module3

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.mirea.module3.data.repository.JsonTodoRepository
import ru.mirea.module3.domain.model.TodoItem
import ru.mirea.module3.domain.usecase.GetTodosUseCase
import ru.mirea.module3.domain.usecase.ToggleTodoUseCase

class TodoUseCasesTest {
    private val repository = JsonTodoRepository {
        listOf(
            TodoItem(1, "Купить молоко", "2 литра", false),
            TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
            TodoItem(3, "Сделать ДЗ", "Clean Architecture", false)
        )
    }
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test
    fun getTodosReturnsThreeTasks() = runBlocking {
        assertEquals(listOf(1, 2, 3), getTodos().map { it.id })
    }

    @Test
    fun toggleTodoChangesOnlySelectedTask() = runBlocking {
        assertFalse(getTodos().first().isCompleted)
        toggleTodo(1)
        assertTrue(getTodos().first().isCompleted)
        assertEquals(listOf(true, true, false), getTodos().map { it.isCompleted })
        toggleTodo(1)
        assertFalse(getTodos().first().isCompleted)
    }
}
