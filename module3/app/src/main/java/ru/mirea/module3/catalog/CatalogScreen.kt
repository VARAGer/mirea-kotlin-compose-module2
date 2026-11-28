package ru.mirea.module3.catalog

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ru.mirea.module3.R

private data class PracticeCard(val title: String, val description: String, @DrawableRes val image: Int)

private val cards = listOf(
    PracticeCard("Прокручиваемый список", "Карточки в LazyColumn", R.drawable.ic_list),
    PracticeCard("Тема приложения", "Цвет, типографика и формы Material 3", R.drawable.ic_theme),
    PracticeCard("Жизненный цикл", "Шесть событий Activity в Logcat", R.drawable.ic_activity),
    PracticeCard("Счётчик", "Состояние во ViewModel", R.drawable.ic_activity),
    PracticeCard("Навигация", "Маршруты Home и Details", R.drawable.ic_list),
    PracticeCard("Адаптивный макет", "Одна или две колонки по ширине окна", R.drawable.ic_theme),
    PracticeCard("Список задач", "Clean Architecture и данные из JSON", R.drawable.ic_list),
    PracticeCard("Тестирование", "Два unit-теста и три UI-теста", R.drawable.ic_activity)
)

@Composable
fun AdaptiveCatalog(width: WindowWidthSizeClass, header: @Composable () -> Unit) {
    when (width) {
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                PracticeList(Modifier.weight(1f))
                Column(Modifier.weight(1f).padding(vertical = 12.dp)) { header() }
            }
        }
        WindowWidthSizeClass.Compact -> PracticeList(header = header)
        else -> PracticeList(header = header)
    }
}

@Composable
private fun PracticeList(modifier: Modifier = Modifier, header: (@Composable () -> Unit)? = null) {
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 12.dp)
    ) {
        if (header != null) {
            item("actions") { header() }
        }
        items(cards, key = { it.title }) { card ->
            Card(Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(painterResource(card.image), contentDescription = null, Modifier.size(36.dp))
                    Column {
                        Text(card.title, style = MaterialTheme.typography.titleMedium)
                        Text(card.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
