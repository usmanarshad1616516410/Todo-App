package com.example.todoapp.data.mapper

import com.example.todoapp.data.entity.TodoEntity
import com.example.todoapp.domain.model.TodoModel

fun TodoEntity.toModel(): TodoModel {
    return TodoModel(
        id = this.id,
        title = this.title,
        description = this.description
    )
}

fun TodoModel.toEntity(): TodoEntity {
    return TodoEntity(
        id = this.id,
        title = this.title,
        description = this.description
    )
}