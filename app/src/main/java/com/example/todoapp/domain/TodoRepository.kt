package com.example.todoapp.domain

import androidx.lifecycle.LiveData

interface TodoRepository {

    fun getAllTodos(): LiveData<List<TodoModel>>

    suspend fun insertTodo(todo: TodoModel)

    suspend fun updateTodo(todo: TodoModel)

    suspend fun deleteTodo(todo: TodoModel)
    suspend fun getTodoById(id: Int): TodoModel?
}