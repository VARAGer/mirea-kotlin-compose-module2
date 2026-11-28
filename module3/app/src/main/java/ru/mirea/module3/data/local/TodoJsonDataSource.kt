package ru.mirea.module3.data.local

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ru.mirea.module3.data.model.TodoItemDto
import ru.mirea.module3.domain.model.TodoItem

internal class TodoJsonDataSource(private val context: Context) {
    private val gson = Gson()

    suspend fun read(): List<TodoItem> = withContext(Dispatchers.IO) {
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        context.assets.open("todos.json").bufferedReader().use { reader ->
            gson.fromJson<List<TodoItemDto>>(reader, type).map(TodoItemDto::toDomain)
        }
    }
}
