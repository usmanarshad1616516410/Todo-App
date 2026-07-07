package com.example.todoapp.presentation.addedit

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.domain.model.TodoModel
import com.example.todoapp.domain.repository.TodoRepository
import kotlinx.coroutines.launch

class AddEditViewModel(
    private val repository: TodoRepository
) : ViewModel() {
    private val _isSuccess = MutableLiveData<Boolean>()
    val isSuccess: LiveData<Boolean> = _isSuccess

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun saveTodo(id: Int, title: String, description: String) {

        if (title.isBlank()) {
            _errorMessage.value = "Title cannot be empty!"
            return
        }

        viewModelScope.launch {
            if (id == -1) {
                repository.insertTodo(
                    TodoModel(
                        title = title.trim(),
                        description = description.trim()
                    )
                )
            } else {
                repository.updateTodo(
                    TodoModel(
                        id = id,
                        title = title.trim(),
                        description = description.trim()
                    )
                )
            }
            _isSuccess.value = true
        }
    }

    fun getTodoById(id: Int): LiveData<TodoModel?> {
        val result = MutableLiveData<TodoModel?>()
        viewModelScope.launch {
            val todos = repository.getTodoById(id)
            result.postValue(todos)
        }
        return result
    }

}