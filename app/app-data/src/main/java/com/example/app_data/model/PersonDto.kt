package com.example.app_data.model

import com.google.gson.annotations.SerializedName

data class PersonDto(
    val name: String,
    val height: String,
    val mass: String,
    @SerializedName("hair_color")
    val hairColor: String,
    @SerializedName("skin_color")
    val skinColor: String,
    @SerializedName("eye_color")
    val eyeColor: String,
    @SerializedName("birth_year")
    val birthYear: String,
    val gender: String,
    val homeworld: String,
    val films: List<String>,
    val vehicles: List<String>,
    val starships: List<String>,
    val url: String
) {
    val id: String
        get() = url.substringBeforeLast("/").substringAfterLast("/")
}
