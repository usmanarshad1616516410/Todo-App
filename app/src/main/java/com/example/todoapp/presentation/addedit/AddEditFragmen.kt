package com.example.todoapp.presentation.addedit

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.todoapp.data.database.TodoDatabase
import com.example.todoapp.data.repository.TodoRepositoryImpl
import com.example.todoapp.databinding.FragmentAddEditBinding

class AddEditFragment : Fragment() {

    private var _binding: FragmentAddEditBinding? = null
    private val binding get() = _binding!!

    private var todoId: Int = -1

    private val viewModel: AddEditViewModel by viewModels {
        val todoDao = TodoDatabase.getDatabase(requireContext()).todoDao()
        val repository = TodoRepositoryImpl(todoDao)
        AddEditViewModelFactory(repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddEditBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        todoId = arguments?.getInt("todoId", -1) ?: -1

        setupUI()
        observeViewModel()
    }

    private fun setupUI() {

        binding.etTitle.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                binding.tilTitle.error = null
            }

            override fun afterTextChanged(s: android.text.Editable?) {}
        })

        if (todoId != -1) {
            viewModel.getTodoById(todoId).observe(viewLifecycleOwner) { todo ->
                todo?.let {
                    binding.etTitle.setText(it.title)
                    binding.etDescription.setText(it.description)
                }
            }
        }

        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString()
            val description = binding.etDescription.text.toString()
            viewModel.saveTodo(todoId, title, description)
        }
    }

    private fun observeViewModel() {
        viewModel.isSuccess.observe(viewLifecycleOwner) { success ->
            if (success) {
                findNavController().navigateUp()
            }
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { message ->
            if (message.isNotEmpty()) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}