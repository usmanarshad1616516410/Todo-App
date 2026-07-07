package com.example.todoapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.domain.model.TodoModel
import com.example.todoapp.domain.repository.TodoRepository
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: TodoRepository
) : ViewModel() {
    val todos = repository.getAllTodos()

    fun deleteTodo(todo: TodoModel) {
        viewModelScope.launch {
            repository.deleteTodo(todo)
        }
    }
}