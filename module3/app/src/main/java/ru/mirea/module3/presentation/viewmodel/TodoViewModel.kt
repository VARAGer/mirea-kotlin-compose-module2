package ru.mirea.module3.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import ru.mirea.module3.domain.model.TodoItem
import ru.mirea.module3.domain.usecase.GetTodosUseCase
import ru.mirea.module3.domain.usecase.ToggleTodoUseCase

sealed interface TodoState {
    data object Loading : TodoState

    data object Error : TodoState

    data class Content(val items: List<TodoItem>) : TodoState
}

class TodoViewModel(private val getTodos: GetTodosUseCase, private val toggleTodo: ToggleTodoUseCase) : ViewModel() {
    private val mutableState = MutableStateFlow<TodoState>(TodoState.Loading)
    val state = mutableState.asStateFlow()
    private val mutex = Mutex()

    init {
        reload()
    }

    fun reload() {
        update { mutableState.value = TodoState.Loading }
    }

    fun toggle(id: Int) {
        update { toggleTodo(id) }
    }

    private fun update(action: suspend () -> Unit) {
        viewModelScope.launch {
            mutex.withLock {
                try {
                    action()
                    mutableState.value = TodoState.Content(getTodos())
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (_: Exception) {
                    mutableState.value = TodoState.Error
                }
            }
        }
    }

    companion object {
        fun factory(get: GetTodosUseCase, toggle: ToggleTodoUseCase): ViewModelProvider.Factory =
            viewModelFactory { initializer { TodoViewModel(get, toggle) } }
    }
}
