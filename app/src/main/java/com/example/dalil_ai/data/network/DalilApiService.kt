package com.example.dalil_ai.data.network

import com.example.dalil_ai.data.network.dto.*
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * Retrofit API service for Dalil AI CRM REST API.
 * Base URL: https://api.usedalil.ai/rest/
 */
interface DalilApiService {
    
    /**
     * Get list of all people from the CRM.
     * GET /people
     */
    @GET("people")
    suspend fun getPeople(): PeopleResponse
    
    /**
     * Create a new person in the CRM.
     * POST /people
     */
    @POST("people")
    suspend fun createPerson(@Body request: CreatePersonRequest): CreatePersonResponse
    
    /**
     * Get list of all tasks from the CRM.
     * GET /tasks
     */
    @GET("tasks")
    suspend fun getTasks(): TasksResponse
    
    /**
     * Create a new task in the CRM.
     * POST /tasks
     */
    @POST("tasks")
    suspend fun createTask(@Body request: CreateTaskRequest): CreateTaskResponse
}
