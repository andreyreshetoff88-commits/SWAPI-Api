package com.example.app_data.repository

import com.example.app_data.local.LocalStorage
import com.example.app_data.remote.RemoteStorage
import com.example.app_data.utils.mapToEntity
import com.example.app_domain.repository.AppRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject

class AppRepositoryImpl @Inject constructor(
    private val remoteStorage: RemoteStorage,
    private val localStorage: LocalStorage
) : AppRepository {
    override suspend fun loadAllData() = coroutineScope {
        val peopleDeferred = async { remoteStorage.getAllPeople().map { it.mapToEntity() } }
        val filmsDeferred = async { remoteStorage.getAllFilms().map { it.mapToEntity() } }
        val vehiclesDeferred = async { remoteStorage.getAllVehicles().map { it.mapToEntity() } }
        val planetsDeferred = async { remoteStorage.getAllPlanets().map { it.mapToEntity() } }
        val starshipsDeferred = async { remoteStorage.getAllStarship().map { it.mapToEntity() } }

        localStorage.addAllPeopleInDB(peopleDeferred.await())
        localStorage.addAllFilmsInDB(filmsDeferred.await())
        localStorage.addAllVehiclesInBd(vehiclesDeferred.await())
        localStorage.addAllPlanetsInDb(planetsDeferred.await())
        localStorage.addAllStarshipsInDb(starshipsDeferred.await())
    }
}