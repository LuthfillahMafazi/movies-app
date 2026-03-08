package com.jii.movieapp.domain.usecase

import com.jii.movieapp.core.utils.Resource
import com.jii.movieapp.data.remote.response.GenreMovieResponse
import com.jii.movieapp.domain.repository.IMovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieGenreListUseCase @Inject constructor(
    private val repository: IMovieRepository
) {

    suspend operator fun invoke(): Flow<Resource<GenreMovieResponse>> {
        return repository.getMovieGenreList()
    }
}