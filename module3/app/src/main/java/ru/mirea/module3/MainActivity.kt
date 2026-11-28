package ru.mirea.module3

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import ru.mirea.module3.catalog.CounterViewModel
import ru.mirea.module3.data.local.TodoJsonDataSource
import ru.mirea.module3.data.repository.JsonTodoRepository
import ru.mirea.module3.domain.usecase.GetTodosUseCase
import ru.mirea.module3.domain.usecase.ToggleTodoUseCase
import ru.mirea.module3.navigation.ModuleNavHost
import ru.mirea.module3.presentation.viewmodel.TodoViewModel
import ru.mirea.module3.theme.ModuleTheme

class MainActivity : ComponentActivity() {
    private val counter by viewModels<CounterViewModel>()
    private val todo by viewModels<TodoViewModel> {
        val repository = JsonTodoRepository(TodoJsonDataSource(applicationContext)::read)
        TodoViewModel.factory(GetTodosUseCase(repository), ToggleTodoUseCase(repository))
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        enableEdgeToEdge()
        setContent {
            val width = calculateWindowSizeClass(this).widthSizeClass
            ModuleTheme { ModuleNavHost(width, counter, todo) }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }

    private companion object {
        const val TAG = "Module3Lifecycle"
    }
}
