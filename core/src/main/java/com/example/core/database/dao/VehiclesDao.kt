package com.example.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.core.database.entity.VehiclesEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VehiclesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(vehicles: VehiclesEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vehicles: List<VehiclesEntity>)

    @Query("SELECT * FROM vehicles WHERE id = :id")
    fun getVehiclesById(id: String): Flow<VehiclesEntity?>

    @Query("SELECT * FROM vehicles")
    fun getAllVehicles(): Flow<List<VehiclesEntity>>

    @Query("SELECT id FROM vehicles")
    suspend fun getAllVehiclesIds(): List<String>

    @Query("DELETE FROM vehicles WHERE id = :id")
    suspend fun delete(id: String)
}