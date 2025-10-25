package com.example.mymovies.models

data class MediaItem(
    val id: String,
    val title: String,
    val overview: String,
    val posterUrl: String,
    val rating: Double,
    val releaseDate: String? = null,
    val type: String = "movie"
)
