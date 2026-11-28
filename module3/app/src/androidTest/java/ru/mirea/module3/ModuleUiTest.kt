package ru.mirea.module3

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ModuleUiTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun showsThreeTasksFromJson() {
        openTodos()
        listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android").forEach { title ->
            compose.onNodeWithText(title).assertIsDisplayed()
        }
    }

    @Test
    fun checkboxTogglesTaskStatus() {
        openTodos()
        val checkbox = compose.onNodeWithTag("todo-checkbox-1", useUnmergedTree = true)
        checkbox.assertIsOff().performClick().assertIsOn()
        checkbox.performClick().assertIsOff()
    }

    @Test
    fun navigatesFromListToDetailsAndBack() {
        openTodos()
        compose.onNodeWithText("Купить молоко").performClick()
        compose.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        compose.onNodeWithText("В работе").assertIsDisplayed()
        compose.onNodeWithText("Назад").performClick()
        compose.onNodeWithText("Список задач").assertIsDisplayed()
        compose.onNodeWithText("Купить молоко").assertIsDisplayed()
    }

    @Test
    fun counterSurvivesActivityRecreation() {
        compose.onNodeWithText("Увеличить").performClick().performClick()
        compose.activityRule.scenario.recreate()
        compose.onNode(hasText("Счётчик: 2")).assertIsDisplayed()
    }

    private fun openTodos() {
        compose.onNodeWithText("Открыть список задач").performClick()
        compose.waitUntil(timeoutMillis = 5_000) {
            compose.onAllNodesWithText("Купить молоко").fetchSemanticsNodes().isNotEmpty()
        }
    }
}
