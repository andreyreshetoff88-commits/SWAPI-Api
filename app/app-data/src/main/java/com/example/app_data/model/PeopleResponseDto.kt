package com.example.app_data.model

data class PeopleResponseDto(
    override val next: String?,
    override val results: List<PersonDto>
) : ApiResponse<PersonDto>
