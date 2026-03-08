package com.jii.movieapp.domain.usecase

import com.jii.movieapp.core.utils.Resource
import com.jii.movieapp.domain.model.MovieDetail
import com.jii.movieapp.domain.repository.IMovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieDetailUseCase @Inject constructor(
    private val repository: IMovieRepository
) {
    suspend operator fun invoke(movieId: Int): Flow<Resource<MovieDetail?>> {
        return repository.getDetailMovie(movieId)
    }
}