package com.example.mymovies.network

import com.example.mymovies.models.MovieResponse
import com.example.mymovies.models.TvShowResponse
import com.example.mymovies.models.DetailResponse
import io.reactivex.rxjava3.core.Single
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("list-titles/")
    fun getMovies(
        @Query("apiKey") apiKey: String,
        @Query("types") types: String = "movie"
    ): Single<MovieResponse>

    @GET("list-titles/")
    fun getTvShows(
        @Query("apiKey") apiKey: String,
        @Query("types") types: String = "tv_series"
    ): Single<TvShowResponse>

    @GET("title/{id}/details/")
    fun getDetails(
        @Path("id") id: String,
        @Query("apiKey") apiKey: String
    ): Single<DetailResponse>
}
