package com.example.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.core.database.entity.StarshipEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StarshipDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(starship: StarshipEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(starship: List<StarshipEntity>)

    @Query("SELECT * FROM starship WHERE id = :id")
    fun getStarshipById(id: String): Flow<StarshipEntity?>

    @Query("SELECT * FROM starship")
    fun getAllStarships(): Flow<List<StarshipEntity>>

    @Query("SELECT id FROM starship")
    suspend fun getAllStarshipsIds(): List<String>

    @Query("DELETE FROM starship WHERE id = :id")
    suspend fun delete(id: String)
}