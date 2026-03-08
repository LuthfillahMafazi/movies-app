package com.jii.movieapp.data.remote.response

data class MovieDetailResponse(
    val id: Int,
    val backdrop_path: String,
    val original_title: String,
    val tagline: String,
    val poster_path: String,
    val overview: String,
    val vote_average: Double,
    val runtime: Int,
    val release_date: String,
    val genres: List<GenreMovieItem>
)
