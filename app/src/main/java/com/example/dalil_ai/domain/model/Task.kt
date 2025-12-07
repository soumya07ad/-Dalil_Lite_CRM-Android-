package com.example.dalil_ai.domain.model

/**
 * Domain model representing a Task in the CRM.
 * This is the clean model used throughout the UI layer.
 */
data class Task(
    val id: String,
    val title: String,
    val status: String,
    val createdAt: String,
    val dueAt: String?
)
