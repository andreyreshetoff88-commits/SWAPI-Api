package com.example.app_data.model

import com.google.gson.annotations.SerializedName

data class PlanetDto(
    val name: String,
    @SerializedName("rotation_period")
    val rotationPeriod: String,
    @SerializedName("orbital_period")
    val orbitalPeriod: String,
    val diameter: String,
    val climate: String,
    val gravity: String,
    val terrain: String,
    @SerializedName("surface_water")
    val surfaceWater: String,
    val population: String,
    val url: String
){
    val id: String
        get() = url.substringBeforeLast("/").substringAfterLast("/")
}
