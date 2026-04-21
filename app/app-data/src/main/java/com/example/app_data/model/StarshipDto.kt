package com.example.app_data.model

import com.google.gson.annotations.SerializedName

data class StarshipDto(
    val name: String,
    val model: String,
    val manufacturer: String,
    @SerializedName("cost_in_credits")
    val costInCredits: String,
    val length: String,
    @SerializedName("max_atmosphering_speed")
    val maxAtmospheringSpeed: String,
    val crew: String,
    val passengers: String,
    @SerializedName("cargo_capacity")
    val cargoCapacity: String,
    val consumables: String,
    @SerializedName("hyperdrive_rating")
    val hyperdriveRating: String,
    val MGLT: String,
    @SerializedName("starship_class")
    val starshipClass: String,
    val url: String
) {
    val id: String
        get() = url.substringBeforeLast("/").substringAfterLast("/")
}