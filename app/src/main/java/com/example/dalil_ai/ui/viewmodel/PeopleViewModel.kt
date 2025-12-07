package com.example.dalil_ai.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dalil_ai.data.repository.PeopleRepository
import com.example.dalil_ai.domain.model.Person
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for managing People list and creation.
 * Exposes state via StateFlow for Compose UI.
 */
class PeopleViewModel : ViewModel() {
    
    private val repository = PeopleRepository()
    
    // State: List of people
    private val _people = MutableStateFlow<List<Person>>(emptyList())
    val people: StateFlow<List<Person>> = _people.asStateFlow()
    
    // State: Loading indicator
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    // State: Error message
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()
    
    /**
     * Load people from the API.
     * Updates people state on success, errorMessage on failure.
     */
    fun loadPeople() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            try {
                val result = repository.getPeople()
                _people.value = result
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to load people"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    /**
     * Create a new person and refresh the list.
     * @param firstName First name
     * @param lastName Last name
     * @param email Primary email
     * @return true if successful, false otherwise
     */
    fun createPerson(firstName: String, lastName: String, email: String): Boolean {
        var success = false
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            
            try {
                repository.createPerson(firstName, lastName, email)
                // Refresh the list after successful creation
                loadPeople()
                success = true
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to create person"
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
