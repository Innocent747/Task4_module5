package com.example.task4.domain.repository

import com.example.task4.data.model.Todo
import kotlinx.coroutines.flow.Flow

interface ITodoRepository {
    fun getAllTodos(): Flow<List<Todo>>
    suspend fun getTodoById(id: Int): Todo?
    suspend fun insertTodo(todo: Todo): Long
    suspend fun updateTodo(todo: Todo)
    suspend fun deleteTodo(todo: Todo)
    suspend fun deleteAllTodos()
    suspend fun getTodosCount(): Int
}