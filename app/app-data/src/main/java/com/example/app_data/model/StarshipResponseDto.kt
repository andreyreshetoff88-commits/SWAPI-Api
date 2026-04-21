package com.example.app_data.model

data class StarshipResponseDto(
    override val next: String,
    override val results: List<StarshipDto>
) : ApiResponse<StarshipDto>
