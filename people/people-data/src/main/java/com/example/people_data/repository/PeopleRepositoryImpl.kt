package com.example.people_data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.core.database.dao.FilmDao
import com.example.core.database.dao.PersonDao
import com.example.core.database.dao.PlanetDao
import com.example.core.database.dao.StarshipDao
import com.example.core.database.dao.VehiclesDao
import com.example.people_data.utils.mapToDomain
import com.example.people_data.utils.mapToPager
import com.example.people_domain.model.Person
import com.example.people_domain.model.PersonForPager
import com.example.people_domain.repository.PeopleRepository
import com.example.people_domain.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PeopleRepositoryImpl @Inject constructor(
    private val personDao: PersonDao,
    private val planetDao: PlanetDao,
    private val filmDao: FilmDao,
    private val vehiclesDao: VehiclesDao,
    private val starshipDao: StarshipDao
) : PeopleRepository {
    override fun getPagingPeople(): Flow<PagingData<PersonForPager>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
                prefetchDistance = 5,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { personDao.getPagingSource() }
        ).flow.map { pagingData ->
            pagingData.map { personEntity ->
                personEntity.mapToPager()
            }
        }
    }

    override fun getPersonDetails(personId: String): Flow<Resource<Person>> = flow {
        emit(Resource.Loading())

        try {
            val personEntity = personDao.getPerson(personId)
                .filter { it != null }
                .first()
            val homeworld = planetDao.getPlanetById(personEntity!!.homeworld)
                .filter { it != null }
                .first()!!.mapToDomain()
            val films = personEntity.films.map { filmId ->
                filmDao.getFilm(filmId)
                    .filter { it != null }
                    .first()!!.mapToDomain()
            }
            val vehicles = if (personEntity.vehicles.isNotEmpty()) {
                personEntity.vehicles.map { vehiclesId ->
                    vehiclesDao.getVehiclesById(vehiclesId)
                        .filter { it != null }
                        .first()!!.mapToDomain()
                }
            } else {
                emptyList()
            }
            val starships = if (personEntity.starships.isNotEmpty()) {
                personEntity.starships.map { starshipId ->
                    starshipDao.getStarshipById(starshipId)
                        .filter { it != null }
                        .first()!!.mapToDomain()
                }
            } else {
                emptyList()
            }

            emit(
                Resource.Success(
                    data = personEntity.mapToDomain(
                        homeworld = homeworld,
                        films = films,
                        vehicles = vehicles,
                        starships = starships
                    )
                )
            )
        } catch (e: Exception) {
            emit(Resource.Error(message = e.localizedMessage ?: "Ой что-то пошло не так!!"))
        }
    }
}