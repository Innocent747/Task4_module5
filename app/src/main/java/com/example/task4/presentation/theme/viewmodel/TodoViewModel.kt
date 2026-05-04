package com.example.task4.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.task4.data.model.Todo
import com.example.task4.data.repository.preferences.CompletedTaskPreferences
import com.example.task4.domain.usecase.GetAllTodosUseCase
import com.example.task4.domain.usecase.ManageTodoUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getAllTodosUseCase: GetAllTodosUseCase,
    private val manageTodoUseCase: ManageTodoUseCase,
    private val preferences: CompletedTaskPreferences
) : ViewModel() {

    val todos: Flow<List<Todo>> = getAllTodosUseCase()
    val completedTaskColor: Flow<String> = preferences.completedTaskColor

    private val _selectedTodo = MutableStateFlow<Todo?>(null)
    val selectedTodo: StateFlow<Todo?> = _selectedTodo

    fun selectTodo(todo: Todo?) {
        _selectedTodo.value = todo
    }

    fun addTodo(title: String, description: String = "") {
        if (title.isNotBlank()) {
            viewModelScope.launch {
                val todo = Todo(title = title, description = description)
                manageTodoUseCase.addTodo(todo)
            }
        }
    }

    fun updateTodo(todo: Todo) {
        viewModelScope.launch {
            manageTodoUseCase.updateTodo(todo)
        }
    }

    fun deleteTodo(todo: Todo) {
        viewModelScope.launch {
            manageTodoUseCase.deleteTodo(todo)
        }
    }

    fun toggleTodoComplete(todo: Todo) {
        val updated = todo.copy(isCompleted = !todo.isCompleted)
        updateTodo(updated)
    }

    fun setCompletedTaskColor(color: String) {
        viewModelScope.launch {
            preferences.setCompletedTaskColor(color)
        }
    }
}

class TodoViewModelFactory(
    private val getAllTodosUseCase: GetAllTodosUseCase,
    private val manageTodoUseCase: ManageTodoUseCase,
    private val preferences: CompletedTaskPreferences
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return TodoViewModel(getAllTodosUseCase, manageTodoUseCase, preferences) as T
    }
}