package com.example.envisionmoviesapp.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Movie(
    val id: String,
    val title: String,
    val image: String,
    val description: String,
    val releaseYear: String,
    val isFavorite: Boolean
) : Parcelable