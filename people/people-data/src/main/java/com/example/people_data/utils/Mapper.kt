package com.example.people_data.utils

import com.example.core.database.entity.FilmEntity
import com.example.core.database.entity.PersonEntity
import com.example.core.database.entity.PlanetEntity
import com.example.core.database.entity.StarshipEntity
import com.example.core.database.entity.VehiclesEntity
import com.example.people_domain.model.Film
import com.example.people_domain.model.Person
import com.example.people_domain.model.PersonForPager
import com.example.people_domain.model.Planet
import com.example.people_domain.model.Starship
import com.example.people_domain.model.Vehicles

fun PersonEntity.mapToDomain(
    homeworld: Planet,
    films: List<Film>,
    vehicles: List<Vehicles>,
    starships: List<Starship>
) =
    Person(
        id = this.id,
        name = this.name,
        height = this.height,
        mass = this.mass,
        hairColor = this.hairColor,
        skinColor = this.skinColor,
        eyeColor = this.eyeColor,
        birthYear = this.birthYear,
        gender = this.gender,
        homeworld = homeworld,
        films = films,
        vehicles = vehicles,
        starships = starships,
        url = this.url
    )

fun PlanetEntity.mapToDomain() = Planet(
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

fun FilmEntity.mapToDomain() = Film(
    id = this.id,
    title = this.title,
    episodeId = this.episodeId,
    openingCrawl = this.openingCrawl,
    director = this.director,
    producer = this.producer,
    releaseDate = this.releaseDate,
    url = this.url
)

fun VehiclesEntity.mapToDomain() = Vehicles(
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

fun StarshipEntity.mapToDomain() = Starship(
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

fun PersonEntity.mapToPager() = PersonForPager(
    id = this.id,
    name = this.name,
    height = this.height,
    mass = this.mass,
    hairColor = this.hairColor,
    skinColor = this.skinColor,
    eyeColor = this.eyeColor,
    birthYear = this.birthYear,
    gender = this.gender,
    homeworld = this.homeworld,
    films = this.films,
    vehicles = this.vehicles,
    starships = this.starships,
    url = this.url
)