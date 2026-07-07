package com.example.todoapp.presentation.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todoapp.R
import com.example.todoapp.data.database.TodoDatabase
import com.example.todoapp.data.repository.TodoRepositoryImpl
import com.example.todoapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var todoAdapter: TodoAdapter

    private val viewModel: HomeViewModel by viewModels {
        val database = TodoDatabase.getDatabase(requireContext())
        val repository = TodoRepositoryImpl(database.todoDao())
        HomeViewModelFactory(repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeTodos()
        setupFab()
    }

    private fun setupRecyclerView() {
        todoAdapter = TodoAdapter(
            onItemClick = { todo ->
                val bundle = Bundle().apply { putInt("todoId", todo.id) }
                findNavController().navigate(R.id.action_home_to_addEdit, bundle)
            },
            onDeleteClick = { todo ->
                showDeleteDialog {
                    viewModel.deleteTodo(todo)
                }
            },

            )

        binding.recyclerView.apply {
            adapter = todoAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun observeTodos() {
        viewModel.todos.observe(viewLifecycleOwner) { todoList ->
            todoAdapter.submitList(todoList)

            if (todoList.isEmpty()) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.recyclerView.visibility = View.GONE
            } else {
                binding.tvEmpty.visibility = View.GONE
                binding.recyclerView.visibility = View.VISIBLE
            }
        }
    }

    private fun setupFab() {
        binding.fabAdd.setOnClickListener {

//            val bundle = Bundle().apply { putInt("todoId", -1) }
            val bundle = Bundle()
            bundle.putInt("todoId", -1)
            findNavController().navigate(R.id.action_home_to_addEdit, bundle)
        }
    }

    private fun showDeleteDialog(onConfirm: () -> Unit) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Todo")
            .setMessage("Are you sure you want to delete this todo?")
            .setPositiveButton("Yes") { dialog, _ ->
                onConfirm()
                dialog.dismiss()
            }
            .setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}