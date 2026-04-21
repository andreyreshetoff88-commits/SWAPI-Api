package com.example.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.withTransaction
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

@Database(
    entities = [
        PersonEntity::class,
        FilmEntity::class,
        VehiclesEntity::class,
        PlanetEntity::class,
        StarshipEntity::class
    ],
    version = 6
)
@TypeConverters(ListConverters::class)
abstract class SwapiDatabase : RoomDatabase() {
    abstract fun personDao(): PersonDao
    abstract fun filmDao(): FilmDao
    abstract fun vehiclesDao(): VehiclesDao
    abstract fun planetDao(): PlanetDao
    abstract fun starshipDao(): StarshipDao
}