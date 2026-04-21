package com.example.app_data.utils

import com.example.app_data.model.FilmDto
import com.example.app_data.model.PersonDto
import com.example.app_data.model.PlanetDto
import com.example.app_data.model.StarshipDto
import com.example.app_data.model.VehiclesDto
import com.example.core.database.entity.FilmEntity
import com.example.core.database.entity.PersonEntity
import com.example.core.database.entity.PlanetEntity
import com.example.core.database.entity.StarshipEntity
import com.example.core.database.entity.VehiclesEntity

fun PersonDto.mapToEntity() = PersonEntity(
    id = this.id,
    name = this.name,
    height = this.height,
    mass = this.mass,
    hairColor = this.hairColor,
    skinColor = this.skinColor,
    eyeColor = this.eyeColor,
    birthYear = this.birthYear,
    gender = this.gender,
    homeworld = this.homeworld.substringBeforeLast("/").substringAfterLast("/"),
    films = this.films.map { it.substringBeforeLast("/").substringAfterLast("/") },
    vehicles = this.vehicles.map { it.substringBeforeLast("/").substringAfterLast("/") },
    starships = this.starships.map { it.substringBeforeLast("/").substringAfterLast("/") },
    url = this.url
)

fun FilmDto.mapToEntity() = FilmEntity(
    id = this.id,
    title = this.title,
    episodeId = this.episodeId,
    openingCrawl = this.openingCrawl,
    director = this.director,
    producer = this.producer,
    releaseDate = this.releaseDate,
    url = this.url
)

fun VehiclesDto.mapToEntity() = VehiclesEntity(
    id = this.id,
    name = this.name,
    model = this.model,
    manufacturer = this.manufacturer,
    costInCredits = this.costInCredits,
    length = this.length,
    maxAtmospheringSpeed = this.maxAtmospheringSpeed,
    crew = this.crew,
    passengers = this.passengers,
    cargoCapacity = this.cargoCapacity,
    consumables = this.consumables,
    vehicleClass = this.vehicleClass,
    url = this.url
)

fun PlanetDto.mapToEntity() = PlanetEntity(
    id = this.id,
    name = this.name,
    rotationPeriod = this.rotationPeriod,
    orbitalPeriod = this.orbitalPeriod,
    diameter = this.diameter,
    climate = this.climate,
    gravity = this.gravity,
    terrain = this.terrain,
    surfaceWater = this.surfaceWater,
    population = this.population,
    url = this.url
)

fun StarshipDto.mapToEntity() = StarshipEntity(
    id = this.id,
    name = this.name,
    model = this.model,
    manufacturer = this.manufacturer,
    costInCredits = this.costInCredits,
    length = this.length,
    maxAtmospheringSpeed = this.maxAtmospheringSpeed,
    crew = this.crew,
    passengers = this.passengers,
    cargoCapacity = this.cargoCapacity,
    consumables = this.consumables,
    hyperdriveRating = this.hyperdriveRating,
    MGLT = this.MGLT,
    starshipClass = this.starshipClass,
    url = this.url
)