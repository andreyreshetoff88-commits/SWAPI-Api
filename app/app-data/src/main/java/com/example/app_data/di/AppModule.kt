package com.example.app_data.di

import com.example.app_data.local.LocalStorage
import com.example.app_data.local.LocalStorageImpl
import com.example.app_data.remote.AppApiService
import com.example.app_data.remote.RemoteStorage
import com.example.app_data.remote.RemoteStorageImpl
import com.example.app_data.repository.AppRepositoryImpl
import com.example.app_domain.repository.AppRepository
import com.example.app_domain.usecase.LoadAllDataUseCase
import com.example.core.database.dao.FilmDao
import com.example.core.database.dao.PersonDao
import com.example.core.database.dao.PlanetDao
import com.example.core.database.dao.StarshipDao
import com.example.core.database.dao.VehiclesDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class AppModule {
    @Singleton
    @Provides
    fun providePeopleApiService(retrofit: Retrofit) =
        retrofit.create(AppApiService::class.java)!!

    @Provides
    fun provideRemoteStorage(apiService: AppApiService): RemoteStorage {
        return RemoteStorageImpl(apiService = apiService)
    }

    @Provides
    fun provideLocalStorage(
        personDao: PersonDao,
        filmDao: FilmDao,
        vehiclesDao: VehiclesDao,
        planetDao: PlanetDao,
        starshipDao: StarshipDao
    ): LocalStorage {
        return LocalStorageImpl(
            personDao = personDao,
            filmDao = filmDao,
            vehiclesDao = vehiclesDao,
            planetDao = planetDao,
            starshipDao = starshipDao
        )
    }

    @Provides
    fun provideAppRepository(
        remoteStorage: RemoteStorage,
        localStorage: LocalStorage
    ): AppRepository {
        return AppRepositoryImpl(remoteStorage = remoteStorage, localStorage = localStorage)
    }

    @Provides
    fun provideLoadAllDataUseCase(appRepository: AppRepository) =
        LoadAllDataUseCase(appRepository = appRepository)
}