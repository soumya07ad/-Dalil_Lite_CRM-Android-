package com.example.dalil_ai.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dalil_ai.data.repository.TasksRepository
import com.example.dalil_ai.domain.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for managing Tasks list and creation.
 * Exposes state via StateFlow for Compose UI.
 */
class TasksViewModel : ViewModel() {
    
    private val repository = TasksRepository()
    
    // State: List of tasks
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()
    
    // State: Loading indicator
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    // State: Error message
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    /**
     * Load tasks from the API.
     * Updates tasks state on success, errorMessage on failure.
     */
    fun loadTasks() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            try {
                val result = repository.getTasks()
                _tasks.value = result
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to load tasks"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    /**
     * Create a new task and refresh the list.
     * @param title Task title
     * @return true if successful, false otherwise
     */
    fun createTask(title: String): Boolean {
        var success = false
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            try {
                repository.createTask(title)
                // Refresh the list after successful creation
                loadTasks()
                success = true
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to create task"
                _isLoading.value = false
            }
        }
        return success
    }
    
    /**
     * Clear error message.
     */
    fun clearError() {
        _errorMessage.value = null
    }
}
