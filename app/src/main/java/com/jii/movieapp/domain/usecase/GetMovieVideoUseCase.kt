package com.jii.movieapp.domain.usecase

import com.jii.movieapp.core.utils.Resource
import com.jii.movieapp.data.remote.response.MovieVideoItem
import com.jii.movieapp.domain.repository.IMovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieVideoUseCase @Inject constructor(
    private val repository: IMovieRepository
) {
    suspend operator fun invoke(movieId: Int): Flow<Resource<MovieVideoItem?>> {
        return repository.getMovieVideo(movieId)
    }
}