package com.example.app_data.model

interface ApiResponse<T> {
    val next: String?
    val results: List<T>
}