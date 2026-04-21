package com.example.core.local

import android.content.Context
import androidx.room.Room
import com.example.core.database.SwapiDatabase
import com.example.core.database.dao.FilmDao
import com.example.core.database.dao.PersonDao
import com.example.core.database.dao.PlanetDao
import com.example.core.database.dao.StarshipDao
import com.example.core.database.dao.VehiclesDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class LocalModule {
    @Provides
    @Singleton
    fun provideSwapiDatabase(@ApplicationContext context: Context): SwapiDatabase {
        return Room.databaseBuilder(
            context = context,
            klass = SwapiDatabase::class.java,
            name = "swapi.db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun providePersonDao(database: SwapiDatabase): PersonDao = database.personDao()

    @Provides
    fun provideFilmDao(database: SwapiDatabase): FilmDao = database.filmDao()

    @Provides
    fun provideVehiclesDao(database: SwapiDatabase): VehiclesDao = database.vehiclesDao()

    @Provides
    fun providePlanetDao(database: SwapiDatabase): PlanetDao = database.planetDao()

    @Provides
    fun provideStarshipDao(database: SwapiDatabase): StarshipDao = database.starshipDao()
}