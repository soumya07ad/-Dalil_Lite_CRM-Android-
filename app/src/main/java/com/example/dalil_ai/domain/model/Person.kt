package com.example.dalil_ai.domain.model

/**
 * Domain model representing a Person in the CRM.
 * This is the clean model used throughout the UI layer.
 */
data class Person(
    val id: String,
    val firstName: String,
    val lastName: String,
    val primaryEmail: String,
    val primaryPhoneNumber: String?,
    val companyName: String?,
    val city: String?
) {
    val fullName: String
        get() = "$firstName $lastName"
}
