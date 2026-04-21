package com.example.people_domain.model

import java.io.Serializable

data class Film(
    val id: String,
    val title: String,
    val episodeId: Int,
    val openingCrawl: String,
    val director: String,
    val producer: String,
    val releaseDate: String,
    val url: String
) : Serializable
