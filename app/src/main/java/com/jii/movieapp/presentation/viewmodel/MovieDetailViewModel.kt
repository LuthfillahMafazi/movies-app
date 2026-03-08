package com.jii.movieapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jii.movieapp.core.utils.Resource
import com.jii.movieapp.domain.usecase.GetMovieDetailUseCase
import com.jii.movieapp.domain.usecase.GetMovieReviewsUseCase
import com.jii.movieapp.domain.usecase.GetMovieVideoUseCase
import com.jii.movieapp.presentation.ui.detail.DetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val getMovieDetailUseCase: GetMovieDetailUseCase,
    private val getMovieVideoUseCase: GetMovieVideoUseCase,
    private val getMovieReviewsUseCase: GetMovieReviewsUseCase
) : ViewModel() {

    private var currentPage = 1
    private var isLoading = false
    private var isLastPage = false

    private val _detailUiState = MutableStateFlow(DetailUiState())
    val detailUiState = _detailUiState.asStateFlow()

    fun loadDetailMovie(movieId: Int) {
        viewModelScope.launch {
            getMovieDetailUseCase(movieId).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _detailUiState.update {
                            it.copy(
                                isLoading = true,
                                error = null
                            )
                        }
                    }
                    is Resource.Success -> {
                        _detailUiState.update {
                            it.copy(
                                isLoading = false,
                                detailData = result.data
                            )
                        }
                    }
                    is Resource.Error -> {
                        _detailUiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                    }
                }
            }
        }
    }

    fun loadMovieVideo(movieId: Int) {
        viewModelScope.launch {
            getMovieVideoUseCase(movieId).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _detailUiState.update {
                            it.copy(
                                isLoading = true,
                                error = null
                            )
                        }
                    }
                    is Resource.Success -> {
                        _detailUiState.update {
                            it.copy(
                                isLoading = false,
                                videoData = result.data
                            )
                        }
                    }
                    is Resource.Error -> {
                        _detailUiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                    }
                }
            }
        }
    }

    fun loadMovieReviews(movieId: Int) {
        if (isLoading || isLastPage) return

        viewModelScope.launch {
            getMovieReviewsUseCase(movieId, currentPage).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        isLoading = true
                        _detailUiState.update {
                            it.copy(
                                isLoading = true,
                                error = null
                            )
                        }
                    }
                    is Resource.Success -> {
                        val data = result.data ?: return@collect
                        val newItems = data.results
                        val currentItems = _detailUiState.value.reviewData?.results ?: emptyList()
                        val updatedList = currentItems + newItems

                        isLastPage = currentPage >= data.total_pages
                        _detailUiState.update {
                            it.copy(
                                isLoading = false,
                                reviewData = data.copy(results = updatedList)
                            )
                        }

                        currentPage++
                        isLoading = false
                    }
                    is Resource.Error -> {
                        isLoading = false
                        _detailUiState.update {
                            it.copy(
                                isLoading = false,
                                error = result.message
                            )
                        }
                    }
                }
            }
        }
    }
}