package com.example.app_data.remote

import com.example.app_data.model.FilmsResponseDto
import com.example.app_data.model.PeopleResponseDto
import com.example.app_data.model.PlanetResponseDto
import com.example.app_data.model.StarshipResponseDto
import com.example.app_data.model.VehiclesResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Url

interface AppApiService {
    @GET
    suspend fun getPeopleByUrl(@Url url: String): Response<PeopleResponseDto>

    @GET
    suspend fun getFilmsByUrl(@Url url: String): Response<FilmsResponseDto>

    @GET
    suspend fun getVehiclesByUrl(@Url url: String): Response<VehiclesResponseDto>

    @GET
    suspend fun getPlanetsByUrl(@Url url: String): Response<PlanetResponseDto>

    @GET
    suspend fun getStarshipByUrl(@Url url: String): Response<StarshipResponseDto>
}