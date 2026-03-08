package com.jii.movieapp.presentation.ui.movie

import com.jii.movieapp.domain.model.MoviePage

data class MovieUiState (
    val isLoading: Boolean = false,
    val page: Int = 0,
    val discoverData: MoviePage? = null,
    val error: String? = null
)