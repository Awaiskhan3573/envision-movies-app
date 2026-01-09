package com.example.envisionmoviesapp.data.remote

import com.example.envisionmoviesapp.data.remote.dto.MovieDto
import retrofit2.http.GET

interface MovieApi {

    @GET("films")
    suspend fun getMovies(): List<MovieDto>
}