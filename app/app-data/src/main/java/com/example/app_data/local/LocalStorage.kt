package com.example.app_data.local

import com.example.core.database.entity.FilmEntity
import com.example.core.database.entity.PersonEntity
import com.example.core.database.entity.PlanetEntity
import com.example.core.database.entity.StarshipEntity
import com.example.core.database.entity.VehiclesEntity

interface LocalStorage {
    suspend fun addAllPeopleInDB(people: List<PersonEntity>)
    suspend fun addAllFilmsInDB(films: List<FilmEntity>)
    suspend fun addAllVehiclesInBd(vehicles: List<VehiclesEntity>)
    suspend fun addAllPlanetsInDb(planets: List<PlanetEntity>)
    suspend fun addAllStarshipsInDb(starships: List<StarshipEntity>)
}