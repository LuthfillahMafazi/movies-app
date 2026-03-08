package com.jii.movieapp.domain.model


data class MovieDetail(
    val id: Int,
    val backdropPath: String,
    val originalTitle: String,
    val tagline: String,
    val posterPath: String,
    val overview: String,
    val voteAverage: String,
    val runtime: String,
    val releaseDate: String,
    val genres: String
)
