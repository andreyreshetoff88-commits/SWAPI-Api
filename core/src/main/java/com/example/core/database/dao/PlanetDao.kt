package com.example.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.core.database.entity.PlanetEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlanetDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(planet: PlanetEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(planets: List<PlanetEntity>)

    @Query("SELECT * FROM planet WHERE id = :id")
    fun getPlanetById(id: String): Flow<PlanetEntity?>

    @Query("SELECT * FROM planet")
    fun getAllPlanets(): Flow<List<PlanetEntity>>

    @Query("SELECT id FROM planet")
    suspend fun getAllPlanetsIds(): List<String>

    @Query("DELETE FROM planet WHERE id = :id")
    suspend fun delete(id: String)
}