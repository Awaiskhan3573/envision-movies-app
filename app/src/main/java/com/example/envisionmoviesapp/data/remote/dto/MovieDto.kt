package com.example.envisionmoviesapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MovieDto(
    val id: String,
    val title: String,
    val image: String,
    val description: String,
    @SerializedName("release_date")
    val releaseDate: String
)