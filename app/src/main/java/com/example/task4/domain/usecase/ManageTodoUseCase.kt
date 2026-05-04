package com.example.task4.domain.usecase

import com.example.task4.data.model.Todo
import com.example.task4.domain.repository.ITodoRepository

class ManageTodoUseCase(private val repository: ITodoRepository) {

    suspend fun addTodo(todo: Todo): Long = repository.insertTodo(todo)

    suspend fun updateTodo(todo: Todo) = repository.updateTodo(todo)

    suspend fun deleteTodo(todo: Todo) = repository.deleteTodo(todo)

    suspend fun getTodoById(id: Int): Todo? = repository.getTodoById(id)
}