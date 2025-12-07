package com.example.dalil_ai.data.network.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * DTO for Task API response.
 */
@JsonClass(generateAdapter = true)
data class TaskDto(
    @Json(name = "id") val id: String,
    @Json(name = "title") val title: String,
    @Json(name = "status") val status: String,
    @Json(name = "createdAt") val createdAt: String,
    @Json(name = "dueAt") val dueAt: String?
)

/**
 * Response wrapper for GET /tasks
 */
@JsonClass(generateAdapter = true)
data class TasksResponse(
    @Json(name = "data") val data: TasksData
)

@JsonClass(generateAdapter = true)
data class TasksData(
    @Json(name = "tasks") val tasks: List<TaskDto>
)

/**
 * Request body for POST /tasks
 */
@JsonClass(generateAdapter = true)
data class CreateTaskRequest(
    @Json(name = "title") val title: String
)

/**
 * Response wrapper for POST /tasks
 */
@JsonClass(generateAdapter = true)
data class CreateTaskResponse(
    @Json(name = "data") val data: CreateTaskData
)

@JsonClass(generateAdapter = true)
data class CreateTaskData(
    @Json(name = "createTask") val createTask: TaskDto
)
