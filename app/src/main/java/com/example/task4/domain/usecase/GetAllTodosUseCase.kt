package com.example.task4.domain.usecase

import com.example.task4.data.model.Todo
import com.example.task4.domain.repository.ITodoRepository
import kotlinx.coroutines.flow.Flow

class GetAllTodosUseCase(private val repository: ITodoRepository) {
    operator fun invoke(): Flow<List<Todo>> = repository.getAllTodos()
}