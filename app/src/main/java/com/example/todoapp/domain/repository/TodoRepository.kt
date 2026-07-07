package com.example.todoapp.domain.repository

import androidx.lifecycle.LiveData
import com.example.todoapp.domain.model.TodoModel

interface TodoRepository {

    fun getAllTodos(): LiveData<List<TodoModel>>

    suspend fun insertTodo(todo: TodoModel)

    suspend fun updateTodo(todo: TodoModel)

    suspend fun deleteTodo(todo: TodoModel)
    suspend fun getTodoById(id: Int): TodoModel?
}