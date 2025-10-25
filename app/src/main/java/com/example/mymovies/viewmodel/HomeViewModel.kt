package com.example.mymovies.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mymovies.Reposatory.MediaRepository
import com.example.mymovies.models.MediaItem
import com.example.mymovies.models.Title

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel(
    private val repository: MediaRepository
) : ViewModel() {

    private val disposables = CompositeDisposable()

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _movies = MutableStateFlow<List<MediaItem>>(emptyList())
    val movies: StateFlow<List<MediaItem>> = _movies.asStateFlow()

    private val _tvShows = MutableStateFlow<List<MediaItem>>(emptyList())
    val tvShows: StateFlow<List<MediaItem>> = _tvShows.asStateFlow()

    init {
        loadContent()
    }

    fun loadContent() {
        _uiState.value = HomeUiState.Loading

        disposables.add(
            repository.getMoviesAndTvShows()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                    { (movies, tvShows) ->
                        _movies.value = movies.map { it.toMediaItem() }
                        _tvShows.value = tvShows.map { it.toMediaItem() }
                        _uiState.value = HomeUiState.Success
                    },
                    { error ->
                        _uiState.value = HomeUiState.Error(
                            error.message ?: "Unknown error occurred"
                        )
                    }
                )
        )
    }

    private fun Title.toMediaItem(): MediaItem {
        return MediaItem(
            id = id.toString(),
            title = title,
            overview = "",
            posterUrl = "",
            rating = 0.0,
            releaseDate = year?.toString(),
            type = type
        )
    }

    override fun onCleared() {
        super.onCleared()
        disposables.clear()
    }
}

sealed class HomeUiState {
    object Loading : HomeUiState()
    object Success : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}
