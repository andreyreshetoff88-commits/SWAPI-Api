package com.example.app_domain.usecase

import com.example.app_domain.repository.AppRepository
import javax.inject.Inject

class LoadAllDataUseCase @Inject constructor(private val appRepository: AppRepository) {
    suspend fun execute() = appRepository.loadAllData()
}