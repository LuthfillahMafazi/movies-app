package com.jii.movieapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jii.movieapp.core.utils.Resource
import com.jii.movieapp.domain.usecase.GetMovieListUseCase
import com.jii.movieapp.presentation.ui.movie.MovieUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieViewModel @Inject constructor(
    private val getMovieListUseCase: GetMovieListUseCase
) : ViewModel() {

    private var currentPage = 1
    private var isLoading = false
    private var isLastPage = false

    private val _movieUiState = MutableStateFlow(MovieUiState())
    val movieUiState = _movieUiState.asStateFlow()

    fun loadMovieList(genreId: Int) {
        if (isLoading || isLastPage) return

        viewModelScope.launch {
            getMovieListUseCase(genreId, currentPage).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        isLoading = true

                        _movieUiState.update {
                            it.copy(
                                isLoading = true,
                                error = null
                            )
                        }
                    }

                    is Resource.Success -> {

                        val data = result.data ?: return@collect
                        val newItems = data.movies
                        val currentItems = _movieUiState.value.discoverData?.movies ?: emptyList()
                        val updatedList = currentItems + newItems

                        isLastPage = currentPage >= data.totalPages

                        _movieUiState.update {
                            it.copy(
                                isLoading = false,
                                discoverData = data.copy(
                                    movies = updatedList
                                )
                            )
                        }

                        currentPage++
                        isLoading = false
                    }

                    is Resource.Error -> {
                        isLoading = false
                        _movieUiState.update {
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