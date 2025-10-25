package com.example.mymovies.Reposatory

import com.example.mymovies.models.DetailResponse
import com.example.mymovies.models.Title
import com.example.mymovies.network.ApiService
import io.reactivex.rxjava3.core.Single
import io.reactivex.rxjava3.kotlin.Singles

class MediaRepository(
    private val apiService: ApiService
) {
    private val apiKey = "ponnWCo56oQEc52Bh7m7n0dLokNG1z8nxhGiPtdK" // Replace with your actual API key

    // Fetch both movies and TV shows simultaneously using Single.zip
    fun getMoviesAndTvShows(): Single<Pair<List<Title>, List<Title>>> {
        return Singles.zip(
            apiService.getMovies(apiKey).map { it.titles },
            apiService.getTvShows(apiKey).map { it.titles }
        )
    }

    fun getMovies(): Single<List<Title>> {
        return apiService.getMovies(apiKey).map { it.titles }
    }

    fun getTvShows(): Single<List<Title>> {
        return apiService.getTvShows(apiKey).map { it.titles }
    }

    fun getDetails(id: String): Single<DetailResponse> {
        return apiService.getDetails(id, apiKey)
    }
}
