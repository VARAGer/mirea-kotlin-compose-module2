package ru.mirea.module3.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ru.mirea.module3.catalog.AdaptiveCatalog
import ru.mirea.module3.catalog.CounterViewModel
import ru.mirea.module3.presentation.ui.screen.TodoDetailScreen
import ru.mirea.module3.presentation.ui.screen.TodoListScreen
import ru.mirea.module3.presentation.viewmodel.TodoViewModel

private const val HOME = "home"
private const val DETAILS = "details"
private const val TODO_LIST = "todos"
private const val TODO_DETAIL = "todos/{id}"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModuleNavHost(width: WindowWidthSizeClass, counter: CounterViewModel, todo: TodoViewModel) {
    val nav = rememberNavController()
    val currentEntry by nav.currentBackStackEntryAsState()
    val route = currentEntry?.destination?.route
    val title = when (route) {
        DETAILS -> "О модуле"
        TODO_LIST -> "Список задач"
        TODO_DETAIL -> "Детали задачи"
        else -> "Модуль 3"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (route == DETAILS || route == TODO_LIST) {
                        TextButton(onClick = { nav.popBackStack() }) { Text("Назад") }
                    }
                }
            )
        }
    ) { padding ->
        NavHost(nav, startDestination = HOME, modifier = Modifier.padding(padding)) {
            composable(HOME) {
                val count by counter.count.collectAsStateWithLifecycle()
                AdaptiveCatalog(width) {
                    HomeActions(count, counter::increment, { nav.navigate(DETAILS) }, { nav.navigate(TODO_LIST) })
                }
            }
            composable(DETAILS) {
                Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Jetpack Compose", style = MaterialTheme.typography.headlineSmall)
                    Text("На главном экране собраны задания по интерфейсу, состоянию и навигации.")
                }
            }
            composable(TODO_LIST) {
                val state by todo.state.collectAsStateWithLifecycle()
                TodoListScreen(state, todo::reload, todo::toggle) { id -> nav.navigate("todos/$id") }
            }
            composable(TODO_DETAIL, arguments = listOf(navArgument("id") { type = NavType.IntType })) { entry ->
                val state by todo.state.collectAsStateWithLifecycle()
                val id = requireNotNull(entry.arguments).getInt("id")
                TodoDetailScreen(state, id) { nav.popBackStack() }
            }
        }
    }
}

@Composable
private fun HomeActions(count: Int, onIncrement: () -> Unit, onDetails: () -> Unit, onTodos: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Практические задания", style = MaterialTheme.typography.headlineSmall)
        Text("Счётчик: $count", style = MaterialTheme.typography.titleMedium)
        Button(onClick = onIncrement) { Text("Увеличить") }
        Button(onClick = onDetails) { Text("Открыть детали") }
        Button(onClick = onTodos) { Text("Открыть список задач") }
    }
}
