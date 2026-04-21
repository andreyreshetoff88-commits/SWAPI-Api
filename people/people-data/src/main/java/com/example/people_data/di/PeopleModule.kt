package com.example.people_data.di

import com.example.core.database.dao.FilmDao
import com.example.core.database.dao.PersonDao
import com.example.core.database.dao.PlanetDao
import com.example.core.database.dao.StarshipDao
import com.example.core.database.dao.VehiclesDao
import com.example.people_data.repository.PeopleRepositoryImpl
import com.example.people_domain.repository.PeopleRepository
import com.example.people_domain.usecase.GetPeopleUseCase
import com.example.people_domain.usecase.GetPersonDetailUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@InstallIn(SingletonComponent::class)
@Module
class PeopleModule {
    @Provides
    fun providePeopleRepository(
        personDao: PersonDao,
        planetDao: PlanetDao,
        filmDao: FilmDao,
        vehiclesDao: VehiclesDao,
        starshipDao: StarshipDao
    ): PeopleRepository {
        return PeopleRepositoryImpl(
            personDao = personDao,
            planetDao = planetDao,
            filmDao = filmDao,
            vehiclesDao = vehiclesDao,
            starshipDao = starshipDao
        )
    }

    @Provides
    fun provideGetPeopleUseCase(peopleRepository: PeopleRepository) =
        GetPeopleUseCase(peopleRepository = peopleRepository)

    @Provides
    fun provideGetPersonDetailUseCase(peopleRepository: PeopleRepository) =
        GetPersonDetailUseCase(peopleRepository = peopleRepository)
}