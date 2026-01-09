package com.example.envisionmoviesapp.domain.repository

import com.example.envisionmoviesapp.domain.model.Movie
import kotlinx.coroutines.flow.Flow

// In MovieRepository.kt
interface MovieRepository {
    // CHANGE: This now returns a Flow
    fun getMovies(): Flow<List<Movie>>
    fun getFavorites(): Flow<List<Movie>>
    suspend fun toggleFavorite(movie: Movie)
}

/*
interface MovieRepository {
    suspend fun getMovies(): List<Movie>
    fun getFavorites(): Flow<List<Movie>>
    suspend fun toggleFavorite(movie: Movie)
}*/
