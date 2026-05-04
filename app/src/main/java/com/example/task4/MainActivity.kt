package com.example.task4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.task4.data.local.TodoDatabase
import com.example.task4.data.repository.TodoRepository
import com.example.task4.data.repository.preferences.CompletedTaskPreferences
import com.example.task4.domain.usecase.GetAllTodosUseCase
import com.example.task4.domain.usecase.ManageTodoUseCase
import com.example.task4.navigation.Navigation
import com.example.task4.presentation.ui.theme.Task4Theme
import com.example.task4.presentation.viewmodel.TodoViewModel
import com.example.task4.presentation.viewmodel.TodoViewModelFactory
import com.example.task4.utils.JsonImporter
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlin.OptIn
import kotlin.experimental.ExperimentalTypeInference

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Импортируем JSON один раз при запуске
        @OptIn(ExperimentalTypeInference::class)
        GlobalScope.launch {
            JsonImporter.importFromJson(this@MainActivity, "todos.json")
        }

        setContent {
            Task4Theme {
                val database = remember { TodoDatabase.getInstance(this@MainActivity) }
                val repository = remember { TodoRepository(database.todoDao()) }
                val preferences = remember { CompletedTaskPreferences(this@MainActivity) }
                val getAllTodosUseCase = remember { GetAllTodosUseCase(repository) }
                val manageTodoUseCase = remember { ManageTodoUseCase(repository) }

                val viewModel: TodoViewModel = viewModel(
                    factory = TodoViewModelFactory(
                        getAllTodosUseCase,
                        manageTodoUseCase,
                        preferences
                    )
                )

                Navigation(viewModel)
            }
        }
    }
}