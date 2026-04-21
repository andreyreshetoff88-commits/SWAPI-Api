package com.example.app_domain.repository

interface AppRepository {
    suspend fun loadAllData()
}