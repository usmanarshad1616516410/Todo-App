package com.example.todoapp.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.example.todoapp.data.dao.TodoDao
import com.example.todoapp.domain.TodoModel
import com.example.todoapp.domain.TodoRepository

class TodoRepositoryImpl(
    private val dao: TodoDao
) : TodoRepository {

    private fun TodoEntity.toModel(): TodoModel {
        return TodoModel(
            id = this.id,
            title = this.title,
            description = this.description)
    }

    private fun TodoModel.toEntity(): TodoEntity {
        return TodoEntity(
            id = this.id,
            title = this.title,
            description = this.description)
    }

    override fun getAllTodos(): LiveData<List<TodoModel>> {
        return dao.getAllTodos().map { entityList ->  //livedata<list<todoentity>> -> list<todoentity>
            entityList.map { entity -> //todoentity -> entity
                entity.toModel()  //entity -> model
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