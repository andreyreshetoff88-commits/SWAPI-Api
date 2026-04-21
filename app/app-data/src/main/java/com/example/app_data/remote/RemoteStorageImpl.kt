package com.example.app_data.remote

import android.util.Log
import com.example.app_data.model.ApiResponse
import com.example.app_data.model.FilmDto
import com.example.app_data.model.PersonDto
import com.example.app_data.model.PlanetDto
import com.example.app_data.model.StarshipDto
import com.example.app_data.model.VehiclesDto
import kotlinx.coroutines.delay
import retrofit2.Response
import javax.inject.Inject

class RemoteStorageImpl @Inject constructor(
    private val apiService: AppApiService
) : RemoteStorage {
    override suspend fun getAllPeople(): List<PersonDto> = fetchAll(
        startUrl = "https://swapi.py4e.com/api/people",
        fetcher = apiService::getPeopleByUrl
    )

    override suspend fun getAllFilms(): List<FilmDto> = fetchAll(
        startUrl = "https://swapi.py4e.com/api/films",
        fetcher = apiService::getFilmsByUrl
    )

    override suspend fun getAllVehicles(): List<VehiclesDto> = fetchAll(
        startUrl = "https://swapi.py4e.com/api/vehicles",
        fetcher = apiService::getVehiclesByUrl
    )

    override suspend fun getAllPlanets(): List<PlanetDto> = fetchAll(
        startUrl = "https://swapi.py4e.com/api/planets",
        fetcher = apiService::getPlanetsByUrl
    )

    override suspend fun getAllStarship(): List<StarshipDto> = fetchAll(
        startUrl = "https://swapi.py4e.com/api/starships",
        fetcher = apiService::getStarshipByUrl
    )

    private suspend fun <T, R : ApiResponse<T>> fetchAll(
        startUrl: String,
        fetcher: suspend (String) -> Response<R>
    ): List<T> {
        var nextUrl: String? = startUrl
        val items = mutableListOf<T>()
        while (nextUrl != null) {
            val currentUrl = nextUrl
            try {
                val response = fetchWithRetry { fetcher(currentUrl) }
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        items.addAll(body.results)
                        nextUrl = body.next
                    } else {
                        break
                    }
                } else {
                    break
                }
            } catch (e: Exception) {
                break
            }
        }
        return items
    }

    private suspend fun <T> fetchWithRetry(
        maxRetries: Int = 3,
        block: suspend () -> T
    ): T {
        var attempt = 0
        while (attempt < maxRetries) {
            try {
                return block()
            } catch (e: Exception) {
                attempt++
                if (attempt >= maxRetries) throw e
                delay(1000L * attempt)
            }
        }
        throw IllegalStateException("Unreachable")
    }
}