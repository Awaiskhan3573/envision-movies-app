package com.example.envisionmoviesapp.presentation.movie_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.envisionmoviesapp.domain.model.Movie
import com.example.envisionmoviesapp.domain.repository.MovieRepository
import com.example.envisionmoviesapp.presentation.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _filterState = MutableStateFlow(false) // false = all, true = favorites

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<UiState<List<Movie>>> = _filterState.flatMapLatest { favoritesOnly ->
        val sourceFlow = if (favoritesOnly) {
            repository.getFavorites()
        } else {
            // Now we just collect the flow from getMovies()
            repository.getMovies()
        }

        sourceFlow
            .map<List<Movie>, UiState<List<Movie>>> { UiState.Success(it) }
            .catch { e -> emit(UiState.Error(e.message)) }

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UiState.Loading
    )

    // SIMPLIFIED: toggleFavorite no longer needs to reload anything
    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.toggleFavorite(movie)
            // REMOVED: No need to call loadMovies() anymore!
        }
    }

    fun setFilter(favoritesOnly: Boolean) {
        _filterState.value = favoritesOnly
    }
}


/*
@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _state =
        MutableStateFlow<UiState<List<Movie>>>(UiState.Loading)
    val state: StateFlow<UiState<List<Movie>>> = _state

    private var showFavoritesOnly = false


    fun loadMovies() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                val data = if (showFavoritesOnly) {
                    repository.getFavorites().first()
                } else {
                    repository.getMovies()
                }
                _state.value = UiState.Success(data)
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message)
            }
        }
    }

    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch {
            repository.toggleFavorite(movie)
            loadMovies()
        }
    }

    fun setFilter(favoritesOnly: Boolean) {
        showFavoritesOnly = favoritesOnly
        loadMovies()
    }
}*/
