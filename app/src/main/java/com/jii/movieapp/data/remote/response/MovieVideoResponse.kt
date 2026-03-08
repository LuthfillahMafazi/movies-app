package com.jii.movieapp.data.remote.response

data class MovieVideoResponse(
    val id: Int,
    val results: List<MovieVideoItem>
)

data class MovieVideoItem (
    val key: String,
    val site: String,
    val type: String,
)
