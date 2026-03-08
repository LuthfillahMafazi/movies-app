package com.jii.movieapp.presentation.ui.genre

import com.jii.movieapp.data.remote.response.GenreMovieItem

data class GenreUiState(
    val isLoading: Boolean = false,
    val genres: List<GenreMovieItem> = emptyList(),
    val error: String? = null
)