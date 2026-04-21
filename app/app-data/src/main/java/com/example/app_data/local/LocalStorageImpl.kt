package com.example.app_data.local

import com.example.core.database.dao.FilmDao
import com.example.core.database.dao.PersonDao
import com.example.core.database.dao.PlanetDao
import com.example.core.database.dao.StarshipDao
import com.example.core.database.dao.VehiclesDao
import com.example.core.database.entity.FilmEntity
import com.example.core.database.entity.PersonEntity
import com.example.core.database.entity.PlanetEntity
import com.example.core.database.entity.StarshipEntity
import com.example.core.database.entity.VehiclesEntity
import javax.inject.Inject

class LocalStorageImpl @Inject constructor(
    private val personDao: PersonDao,
    private val filmDao: FilmDao,
    private val vehiclesDao: VehiclesDao,
    private val planetDao: PlanetDao,
    private val starshipDao: StarshipDao
) : LocalStorage {
    override suspend fun addAllPeopleInDB(people: List<PersonEntity>) {
        if (people.isNotEmpty()) {
            val localPeopleIds = personDao.getAllIds()
            val remotePeopleIds = people.map { it.id }.toSet()
            localPeopleIds.forEach { personId ->
                if (!remotePeopleIds.contains(personId))
                    personDao.delete(personId)
            }
            people.forEach { person ->
                if (!localPeopleIds.contains(person.id))
                    personDao.insert(person)
            }
        }
    }

    override suspend fun addAllFilmsInDB(films: List<FilmEntity>) {
        if (films.isNotEmpty()) {
            val localFilmsIds = filmDao.getFilmsEpisodesIds()
            val remoteFilmsIds = films.map { it.episodeId }.toSet()
            localFilmsIds.forEach { personId ->
                if (!remoteFilmsIds.contains(personId))
                    filmDao.delete(personId)
            }
            films.forEach { film ->
                if (!localFilmsIds.contains(film.episodeId))
                    filmDao.insert(film)
            }
        }
    }

    override suspend fun addAllVehiclesInBd(vehicles: List<VehiclesEntity>) {
        if (vehicles.isNotEmpty()) {
            val localVehiclesIds = vehiclesDao.getAllVehiclesIds()
            val remoteVehiclesIds = vehicles.map { it.id }.toSet()
            localVehiclesIds.forEach { vehiclesId ->
                if (!remoteVehiclesIds.contains(vehiclesId))
                    vehiclesDao.delete(vehiclesId)
            }
            vehicles.forEach { vehicles ->
                if (!localVehiclesIds.contains(vehicles.id))
                    vehiclesDao.insert(vehicles)
            }
        }
    }

    override suspend fun addAllPlanetsInDb(planets: List<PlanetEntity>) {
        if (planets.isNotEmpty()) {
            val localPlanetsIds = planetDao.getAllPlanetsIds()
            val remotePlanetsIds = planets.map { it.id }.toSet()
            localPlanetsIds.forEach { planetId ->
                if (!remotePlanetsIds.contains(planetId))
                    planetDao.delete(planetId)
            }
            planets.forEach { planet ->
                if (!localPlanetsIds.contains(planet.id))
                    planetDao.insert(planet)
            }
        }
    }

    override suspend fun addAllStarshipsInDb(starships: List<StarshipEntity>) {
        if (starships.isNotEmpty()) {
            val localStarshipsIds = starshipDao.getAllStarshipsIds()
            val remoteStarshipsIds = starships.map { it.id }.toSet()
            localStarshipsIds.forEach { starshipId ->
                if (!remoteStarshipsIds.contains(starshipId))
                    starshipDao.delete(starshipId)
            }
            starships.forEach { starship ->
                if (!localStarshipsIds.contains(starship.id))
                    starshipDao.insert(starship)
            }
        }
    }
}