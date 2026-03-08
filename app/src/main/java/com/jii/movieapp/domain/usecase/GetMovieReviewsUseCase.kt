package com.jii.movieapp.domain.usecase

import com.jii.movieapp.core.utils.Resource
import com.jii.movieapp.data.remote.response.MovieReviewResponse
import com.jii.movieapp.domain.repository.IMovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieReviewsUseCase @Inject constructor(
    private val repository: IMovieRepository
) {
    suspend operator fun invoke(genreId: Int, page: Int): Flow<Resource<MovieReviewResponse?>> {
        return repository.getMovieReviews(genreId, page)
    }
}