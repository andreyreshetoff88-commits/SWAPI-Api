package com.example.app_data.model

data class PlanetResponseDto(
    override val next: String,
    override val results: List<PlanetDto>
) : ApiResponse<PlanetDto>