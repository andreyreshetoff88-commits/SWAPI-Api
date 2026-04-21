package com.example.people_domain.model

import java.io.Serializable

data class Planet(
    val id: String,
    val name: String,
    val rotationPeriod: String,
    val orbitalPeriod: String,
    val diameter: String,
    val climate: String,
    val gravity: String,
    val terrain: String,
    val surfaceWater: String,
    val population: String,
    val url: String
) : Serializable
