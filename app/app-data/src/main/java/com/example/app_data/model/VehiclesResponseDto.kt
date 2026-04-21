package com.example.app_data.model

data class VehiclesResponseDto(
    override val next: String,
    override val results: List<VehiclesDto>
) : ApiResponse<VehiclesDto>
