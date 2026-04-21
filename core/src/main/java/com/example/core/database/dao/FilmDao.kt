package com.example.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.core.database.entity.FilmEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FilmDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(film: FilmEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(films: List<FilmEntity>)

    @Query("SELECT * FROM films WHERE id = :id")
    fun getFilm(id: String): Flow<FilmEntity?>

    @Query("SELECT * FROM films")
    fun getFilms(): Flow<List<FilmEntity>>

    @Query("SELECT episodeId FROM films")
    suspend fun getFilmsEpisodesIds(): List<Int>

    @Query("DELETE FROM films WHERE episodeId = :episodeId")
    suspend fun delete(episodeId: Int)
}