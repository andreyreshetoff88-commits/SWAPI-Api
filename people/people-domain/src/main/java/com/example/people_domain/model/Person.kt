package com.example.people_domain.model

import java.io.Serializable

data class Person(
    val id: String,
    val name: String,
    val height: String,
    val mass: String,
    val hairColor: String,
    val skinColor: String,
    val eyeColor: String,
    val birthYear: String,
    val gender: String,
    val homeworld: Planet,
    val films: List<Film>,
    val vehicles: List<Vehicles>,
    val starships: List<Starship>,
    val url: String
) : Serializable
