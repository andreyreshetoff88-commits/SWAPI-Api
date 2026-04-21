package com.example.app_data.remote

import com.example.app_data.model.FilmDto
import com.example.app_data.model.PersonDto
import com.example.app_data.model.PlanetDto
import com.example.app_data.model.StarshipDto
import com.example.app_data.model.VehiclesDto

interface RemoteStorage {
    suspend fun getAllPeople(): List<PersonDto>
    suspend fun getAllFilms(): List<FilmDto>
    suspend fun getAllVehicles(): List<VehiclesDto>
    suspend fun getAllPlanets(): List<PlanetDto>
    suspend fun getAllStarship(): List<StarshipDto>
}