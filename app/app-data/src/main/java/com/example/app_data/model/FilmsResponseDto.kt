package com.example.app_data.model

data class FilmsResponseDto(
    override val next: String?,
    override val results: List<FilmDto>
): ApiResponse<FilmDto>
