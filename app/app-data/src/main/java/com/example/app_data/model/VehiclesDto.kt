package com.example.app_data.model

import com.google.gson.annotations.SerializedName

data class VehiclesDto(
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
    @SerializedName("vehicle_class")
    val vehicleClass: String,
    val url: String
){
    val id: String
        get() = url.substringBeforeLast("/").substringAfterLast("/")
}
