package com.jii.movieapp.data.remote.response

data class MovieReviewResponse(
    val id: Int,
    val page: Int,
    val total_pages: Int,
    val results: List<MovieReviewItem>,
)

data class MovieReviewItem(
    val id: String,
    val author: String,
    val content: String
)
