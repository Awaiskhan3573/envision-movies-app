package com.example.envisionmoviesapp.data.repository

import com.example.envisionmoviesapp.data.local.MovieDao
import com.example.envisionmoviesapp.data.mapper.toDomain
import com.example.envisionmoviesapp.data.mapper.toEntity
import com.example.envisionmoviesapp.data.remote.MovieApi
import com.example.envisionmoviesapp.domain.model.Movie
import com.example.envisionmoviesapp.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val api: MovieApi,
    private val dao: MovieDao
) : MovieRepository {

    override fun getMovies(): Flow<List<Movie>> {
        val favoritesFlow = dao.getFavorites().map { favoriteEntities ->
            favoriteEntities.map { it.id }.toSet()
        }

        val networkMoviesFlow = flow {
            emit(api.getMovies())
        }

        return combine(networkMoviesFlow, favoritesFlow) { networkMovies, favoriteIds ->
            networkMovies.map { movieDto ->
                movieDto.toDomain(isFavorite = favoriteIds.contains(movieDto.id))
            }
        }
    }

    override fun getFavorites(): Flow<List<Movie>> =
        dao.getFavorites().map { entities -> entities.map { it.toDomain() } }

    override suspend fun toggleFavorite(movie: Movie) {
        if (movie.isFavorite) {
            dao.delete(movie.id)
        } else {
            dao.insert(movie.toEntity())
        }
    }
}

