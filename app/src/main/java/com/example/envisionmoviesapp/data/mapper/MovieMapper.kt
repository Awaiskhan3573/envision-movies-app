package com.example.envisionmoviesapp.data.mapper

import com.example.envisionmoviesapp.data.local.MovieEntity
import com.example.envisionmoviesapp.data.remote.dto.MovieDto
import com.example.envisionmoviesapp.domain.model.Movie

fun MovieDto.toDomain(isFavorite: Boolean) =
    Movie(id, title, image, description, releaseDate, isFavorite)

fun MovieEntity.toDomain() =
    Movie(id, title, image, description, releaseYear, true)

fun Movie.toEntity() =
    MovieEntity(id, title, image, description, releaseYear)