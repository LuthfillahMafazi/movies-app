package com.jii.movieapp.presentation.ui.detail

import com.jii.movieapp.data.remote.response.MovieReviewResponse
import com.jii.movieapp.data.remote.response.MovieVideoItem
import com.jii.movieapp.domain.model.MovieDetail

data class DetailUiState (
    val isLoading: Boolean = false,
    val detailData: MovieDetail? = null,
    val videoData: MovieVideoItem? = null,
    val reviewData: MovieReviewResponse? = null,
    val error: String? = null
)