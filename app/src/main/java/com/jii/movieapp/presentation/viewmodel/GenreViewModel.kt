package com.jii.movieapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jii.movieapp.core.utils.Resource
import com.jii.movieapp.domain.usecase.GetMovieGenreListUseCase
import com.jii.movieapp.presentation.ui.genre.GenreUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GenreViewModel @Inject constructor(
    private val getMovieGenreListUseCase: GetMovieGenreListUseCase
) : ViewModel() {
    private val _genreUiState = MutableStateFlow(GenreUiState())
    val genreUiState = _genreUiState.asStateFlow()

    init {
        loadGenres()
    }

    private fun loadGenres() {

        viewModelScope.launch {
            getMovieGenreListUseCase().collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _genreUiState.update {
                            it.copy(
                                isLoading = true,
                                error = null
                            )
                        }
                    }
                    is Resource.Success -> {
                        _genreUiState.update {
                            it.copy(
                                isLoading = false,
                                genres = result.data.genres
                            )
                        }
                    }
                    is Resource.Error -> {
                        _genreUiState.update {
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