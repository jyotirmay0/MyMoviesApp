package com.example.mymovies.models

import com.google.gson.annotations.SerializedName

data class MovieResponse(
    @SerializedName("titles")
    val titles: List<Title>
)

data class TvShowResponse(
    @SerializedName("titles")
    val titles: List<Title>
)

data class Title(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("year")
    val year: Int?,
    @SerializedName("imdb_id")
    val imdbId: String?,
    @SerializedName("tmdb_id")
    val tmdbId: Int?,
    @SerializedName("type")
    val type: String
)

data class DetailResponse(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("original_title")
    val originalTitle: String?,
    @SerializedName("plot_overview")
    val plotOverview: String?,
    @SerializedName("type")
    val type: String,
    @SerializedName("runtime_minutes")
    val runtimeMinutes: Int?,
    @SerializedName("year")
    val year: Int?,
    @SerializedName("release_date")
    val releaseDate: String?,
    @SerializedName("imdb_id")
    val imdbId: String?,
    @SerializedName("tmdb_id")
    val tmdbId: Int?,
    @SerializedName("poster")
    val poster: String?,
    @SerializedName("backdrop")
    val backdrop: String?,
    @SerializedName("user_rating")
    val userRating: Double?
)
