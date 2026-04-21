package com.example.core.database.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.core.database.entity.PersonEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(person: PersonEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(people: List<PersonEntity>)

    @Query("SELECT * FROM people WHERE id = :id")
    fun getPerson(id: String): Flow<PersonEntity?>

    @Query("SELECT * FROM people")
    fun getAllPeople(): Flow<List<PersonEntity>>

    @Query("SELECT id FROM people")
    suspend fun getAllIds(): List<String>

    @Query("SELECT * FROM people ORDER BY name")
    fun getPagingSource(): PagingSource<Int, PersonEntity>

    @Query("DELETE FROM people WHERE id = :id")
    suspend fun delete(id: String)
}