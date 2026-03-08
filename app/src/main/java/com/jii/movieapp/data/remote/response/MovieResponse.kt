package com.jii.movieapp.data.remote.response

data class MovieResponse(
    val page: Int,
    val total_pages: Int,
    val results: List<MovieItem>
)

data class MovieItem(
    val id: Int,
    val backdrop_path: String,
    val original_title: String,
    val overview: String,
    val poster_path: String,
    val release_date: String,
    val video: Boolean,
    val vote_average: Double,
)
