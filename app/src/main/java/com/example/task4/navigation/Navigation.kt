package com.example.task4.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.task4.data.model.Todo
import com.example.task4.presentation.ui.screen.TodoDetailScreen
import com.example.task4.presentation.ui.screen.TodoListScreen
import com.example.task4.presentation.viewmodel.TodoViewModel

@Composable
fun Navigation(viewModel: TodoViewModel) {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.List) }
    val selectedTodo by viewModel.selectedTodo.collectAsState()

    when (currentScreen) {
        is Screen.List -> {
            TodoListScreen(
                viewModel = viewModel,
                onAddTodoClick = {
                    viewModel.selectTodo(null)
                    currentScreen = Screen.Detail
                },
                onTodoClick = { todo ->
                    viewModel.selectTodo(todo)
                    currentScreen = Screen.Detail
                }
            )
        }
        is Screen.Detail -> {
            TodoDetailScreen(
                viewModel = viewModel,
                todo = selectedTodo,
                onBackClick = {
                    currentScreen = Screen.List
                }
            )
        }
    }
}

sealed class Screen {
    object List : Screen()
    object Detail : Screen()
}