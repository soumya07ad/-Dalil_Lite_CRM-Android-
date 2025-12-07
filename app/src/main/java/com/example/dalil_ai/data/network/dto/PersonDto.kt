package com.example.dalil_ai.data.network.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * DTO for Person API response.
 * Matches the nested structure from Dalil API.
 */
@JsonClass(generateAdapter = true)
data class PersonDto(
    @Json(name = "id") val id: String,
    @Json(name = "name") val name: NameDto,
    @Json(name = "emails") val emails: EmailsDto,
    @Json(name = "phones") val phones: PhonesDto?,
    @Json(name = "company") val company: CompanyDto?,
    @Json(name = "city") val city: String?
)

@JsonClass(generateAdapter = true)
data class NameDto(
    @Json(name = "firstName") val firstName: String,
    @Json(name = "lastName") val lastName: String
)

@JsonClass(generateAdapter = true)
data class EmailsDto(
    @Json(name = "primaryEmail") val primaryEmail: String
)

@JsonClass(generateAdapter = true)
data class PhonesDto(
    @Json(name = "primaryPhoneNumber") val primaryPhoneNumber: String?
)

@JsonClass(generateAdapter = true)
data class CompanyDto(
    @Json(name = "name") val name: String?
)

/**
 * Response wrapper for GET /people
 */
@JsonClass(generateAdapter = true)
data class PeopleResponse(
    @Json(name = "data") val data: PeopleData
)

@JsonClass(generateAdapter = true)
data class PeopleData(
    @Json(name = "people") val people: List<PersonDto>
)

/**
 * Request body for POST /people
 */
@JsonClass(generateAdapter = true)
data class CreatePersonRequest(
    @Json(name = "name") val name: NameDto,
    @Json(name = "emails") val emails: EmailsDto
)

/**
 * Response wrapper for POST /people
 */
@JsonClass(generateAdapter = true)
data class CreatePersonResponse(
    @Json(name = "data") val data: CreatePersonData
)

@JsonClass(generateAdapter = true)
data class CreatePersonData(
    @Json(name = "createPerson") val createPerson: PersonDto
)
