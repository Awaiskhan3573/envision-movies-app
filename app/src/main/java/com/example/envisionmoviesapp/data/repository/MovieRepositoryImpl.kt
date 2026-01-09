package com.example.envisionmoviesapp.data.repository

import com.example.envisionmoviesapp.data.local.MovieDao
import com.example.envisionmoviesapp.data.mapper.toDomain
import com.example.envisionmoviesapp.data.mapper.toEntity
import com.example.envisionmoviesapp.data.remote.MovieApi
import com.example.envisionmoviesapp.domain.model.Movie
import com.example.envisionmoviesapp.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val api: MovieApi,
    private val dao: MovieDao
) : MovieRepository {

    // CHANGE: Make getMovies return a Flow
    override fun getMovies(): Flow<List<Movie>> {
        // 1. Get the stream of favorite movies from the database
        val favoritesFlow = dao.getFavorites().map { favoriteEntities ->
            // Create a Set of favorite IDs for quick lookups
            favoriteEntities.map { it.id }.toSet()
        }

        // 2. Fetch the movie list from the API once
        val networkMoviesFlow = flow {
            emit(api.getMovies())
        }

        // 3. Combine the network data with the favorites data
        return combine(networkMoviesFlow, favoritesFlow) { networkMovies, favoriteIds ->
            // For each movie from the network, check if its ID is in our set of favorite IDs
            networkMovies.map { movieDto ->
                movieDto.toDomain(isFavorite = favoriteIds.contains(movieDto.id))
            }
        }
    }

    override fun getFavorites(): Flow<List<Movie>> =
        dao.getFavorites().map { entities -> entities.map { it.toDomain() } }

    override suspend fun toggleFavorite(movie: Movie) {
        // This logic is correct and does not need to change
        if (movie.isFavorite) {
            dao.delete(movie.id)
        } else {
            dao.insert(movie.toEntity())
        }
    }
}




/*
class MovieRepositoryImpl @Inject constructor(
    private val api: MovieApi,
    private val dao: MovieDao
) : MovieRepository {

    override suspend fun getMovies(): List<Movie> {
        val favoriteIds = dao.getFavorites().first().map { it.id }
        return api.getMovies().map {
            it.toDomain(favoriteIds.contains(it.id))
        }
    }

    override fun getFavorites(): Flow<List<Movie>> =
        dao.getFavorites().map { it.map { entity -> entity.toDomain() } }

    override suspend fun toggleFavorite(movie: Movie) {
        if (movie.isFavorite) dao.delete(movie.id)
        else dao.insert(movie.toEntity())
    }
}*/
