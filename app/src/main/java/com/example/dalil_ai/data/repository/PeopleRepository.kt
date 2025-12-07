package com.example.dalil_ai.data.repository

import com.example.dalil_ai.data.network.RetrofitClient
import com.example.dalil_ai.data.network.dto.CreatePersonRequest
import com.example.dalil_ai.data.network.dto.EmailsDto
import com.example.dalil_ai.data.network.dto.NameDto
import com.example.dalil_ai.data.network.dto.PersonDto
import com.example.dalil_ai.domain.model.Person

/**
 * Repository for managing People data.
 * Handles API calls and DTO to domain model mapping.
 */
class PeopleRepository {
    
    private val apiService = RetrofitClient.apiService
    
    /**
     * Fetch all people from the API.
     * @return List of Person domain models
     * @throws Exception if API call fails
     */
    suspend fun getPeople(): List<Person> {
        val response = apiService.getPeople()
        return response.data.people.map { it.toDomainModel() }
    }
    
    /**
     * Create a new person in the CRM.
     * @param firstName First name of the person
     * @param lastName Last name of the person
     * @param email Primary email address
     * @return Created Person domain model
     * @throws Exception if API call fails
     */
    suspend fun createPerson(
        firstName: String,
        lastName: String,
        email: String
    ): Person {
        val request = CreatePersonRequest(
            name = NameDto(firstName = firstName, lastName = lastName),
            emails = EmailsDto(primaryEmail = email)
        )
        val response = apiService.createPerson(request)
        return response.data.createPerson.toDomainModel()
    }
    
    /**
     * Extension function to map PersonDto to Person domain model.
     */
    private fun PersonDto.toDomainModel(): Person {
        return Person(
            id = this.id,
            firstName = this.name.firstName,
            lastName = this.name.lastName,
            primaryEmail = this.emails.primaryEmail,
            primaryPhoneNumber = this.phones?.primaryPhoneNumber,
            companyName = this.company?.name,
            city = this.city
        )
    }
}
