package com.example.mymovies.viewmodel
import androidx.lifecycle.ViewModel
import com.example.mymovies.Reposatory.MediaRepository
import com.example.mymovies.models.DetailResponse
import com.example.mymovies.models.MediaItem

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DetailsViewModel(
    private val repository: MediaRepository
) : ViewModel() {

    private val disposables = CompositeDisposable()

    private val _uiState = MutableStateFlow<DetailsUiState>(DetailsUiState.Loading)
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    private val _mediaItem = MutableStateFlow<MediaItem?>(null)
    val mediaItem: StateFlow<MediaItem?> = _mediaItem.asStateFlow()

    fun loadDetails(id: String) {
        _uiState.value = DetailsUiState.Loading

        disposables.add(
            repository.getDetails(id)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                    { details ->
                        _mediaItem.value = details.toMediaItem()
                        _uiState.value = DetailsUiState.Success
                    },
                    { error ->
                        _uiState.value = DetailsUiState.Error(
                            error.message ?: "Unknown error occurred"
                        )
                    }
                )
        )
    }

    private fun DetailResponse.toMediaItem(): MediaItem {
        return MediaItem(
            id = id.toString(),
            title = title,
            overview = plotOverview ?: "No overview available",
            posterUrl = poster ?: "",
            rating = userRating ?: 0.0,
            releaseDate = releaseDate,
            type = type
        )
    }

    override fun onCleared() {
        super.onCleared()
        disposables.clear()
    }
}

sealed class DetailsUiState {
    object Loading : DetailsUiState()
    object Success : DetailsUiState()
    data class Error(val message: String) : DetailsUiState()
}

// ui/viewmodel/ViewModelModule.kt
