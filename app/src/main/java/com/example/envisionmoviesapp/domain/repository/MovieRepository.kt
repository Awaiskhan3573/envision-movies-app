package com.example.envisionmoviesapp.domain.repository

import com.example.envisionmoviesapp.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface MovieRepository {

    fun getMovies(): Flow<List<Movie>>
    fun getFavorites(): Flow<List<Movie>>
    suspend fun toggleFavorite(movie: Movie)
}

