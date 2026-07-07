package com.example.todoapp.presentation.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todoapp.databinding.ItemTodoBinding
import com.example.todoapp.domain.model.TodoModel

class TodoAdapter(
    private val onItemClick: (TodoModel) -> Unit,
    private val onDeleteClick: (TodoModel) -> Unit
) : ListAdapter<TodoModel, TodoAdapter.TodoViewHolder>(DiffCallback()) {

    inner class TodoViewHolder(
        private val binding: ItemTodoBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(todo: TodoModel) {

            binding.tvTitle.text = todo.title
            binding.tvDescription.text = todo.description

            binding.root.setOnClickListener {
                onItemClick(todo)
            }

            binding.ivDelete.setOnClickListener {
                onDeleteClick(todo)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTodoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<TodoModel>() {
        override fun areItemsTheSame(oldItem: TodoModel, newItem: TodoModel): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: TodoModel, newItem: TodoModel): Boolean {
            return oldItem == newItem
        }
    }
}