package com.jii.movieapp.data.remote.response

data class GenreMovieResponse(
    val genres: List<GenreMovieItem>
)

data class GenreMovieItem(
    val id: Int,
    val name: String
)
