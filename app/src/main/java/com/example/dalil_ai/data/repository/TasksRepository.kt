package com.example.dalil_ai.data.repository

import com.example.dalil_ai.data.network.RetrofitClient
import com.example.dalil_ai.data.network.dto.CreateTaskRequest
import com.example.dalil_ai.data.network.dto.TaskDto
import com.example.dalil_ai.domain.model.Task

/**
 * Repository for managing Tasks data.
 * Handles API calls and DTO to domain model mapping.
 */
class TasksRepository {
    
    private val apiService = RetrofitClient.apiService
    
    /**
     * Fetch all tasks from the API.
     * @return List of Task domain models
     * @throws Exception if API call fails
     */
    suspend fun getTasks(): List<Task> {
        val response = apiService.getTasks()
        return response.data.tasks.map { it.toDomainModel() }
    }
    
    /**
     * Create a new task in the CRM.
     * @param title Title of the task
     * @return Created Task domain model
     * @throws Exception if API call fails
     */
    suspend fun createTask(title: String): Task {
        val request = CreateTaskRequest(title = title)
        val response = apiService.createTask(request)
        return response.data.createTask.toDomainModel()
    }
    
    /**
     * Extension function to map TaskDto to Task domain model.
     */
    private fun TaskDto.toDomainModel(): Task {
        return Task(
            id = this.id,
            title = this.title,
            status = this.status,
            createdAt = this.createdAt,
            dueAt = this.dueAt
        )
    }
}
