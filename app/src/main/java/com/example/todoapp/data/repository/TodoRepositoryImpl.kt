package com.example.todoapp.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.example.todoapp.data.dao.TodoDao
import com.example.todoapp.data.mapper.toEntity
import com.example.todoapp.data.mapper.toModel
import com.example.todoapp.domain.model.TodoModel
import com.example.todoapp.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val dao: TodoDao
) : TodoRepository {

    override fun getAllTodos(): LiveData<List<TodoModel>> {
        return dao.getAllTodos().map { entityList ->
            entityList.map { entity ->
                entity.toModel()
            }
        }
    }
    override suspend fun getTodoById(id: Int): TodoModel? {
        return dao.getTodoById(id)?.toModel()
    }

    override suspend fun insertTodo(todo: TodoModel) {
        dao.insertTodo(todo.toEntity())
    }

    override suspend fun updateTodo(todo: TodoModel) {
        dao.updateTodo(todo.toEntity())
    }

    override suspend fun deleteTodo(todo: TodoModel) {
        dao.deleteTodo(todo.toEntity())
    }
}