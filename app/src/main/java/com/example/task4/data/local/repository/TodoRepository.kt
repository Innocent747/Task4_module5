package com.example.task4.data.repository

import com.example.task4.data.local.TodoDao
import com.example.task4.data.model.Todo
import com.example.task4.data.model.toModel
import com.example.task4.data.model.toEntity
import com.example.task4.domain.repository.ITodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map

class TodoRepository(private val todoDao: TodoDao) : ITodoRepository {

    override fun getAllTodos(): Flow<List<Todo>> {
        return todoDao.getAllTodos().map { entities ->
            entities.map { it.toModel() }
        }.flowOn(Dispatchers.IO)
    }

    override suspend fun getTodoById(id: Int): Todo? {
        return todoDao.getTodoById(id).map { it?.toModel() }.flowOn(Dispatchers.IO).let {
            var result: Todo? = null
            it.collect { result = it }
            result
        }
    }

    override suspend fun insertTodo(todo: Todo): Long {
        return todoDao.insertTodo(todo.toEntity())
    }

    override suspend fun updateTodo(todo: Todo) {
        todoDao.updateTodo(todo.toEntity())
    }

    override suspend fun deleteTodo(todo: Todo) {
        todoDao.deleteTodo(todo.toEntity())
    }

    override suspend fun deleteAllTodos() {
        todoDao.deleteAllTodos()
    }

    override suspend fun getTodosCount(): Int {
        var count = 0
        todoDao.getTodosCount().collect { count = it }
        return count
    }
}