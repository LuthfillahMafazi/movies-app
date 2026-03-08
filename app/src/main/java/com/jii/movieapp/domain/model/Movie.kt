package com.jii.movieapp.domain.model

data class MoviePage(
    val page: Int,
    val totalPages: Int,
    val movies: List<Movie>
)

data class Movie(
    val id: Int,
    val backdropPath: String,
    val originalTitle: String,
    val overview: String,
    val posterPath: String,
    val releaseDate: String,
    val video: Boolean,
    val voteAverage: String,
)
