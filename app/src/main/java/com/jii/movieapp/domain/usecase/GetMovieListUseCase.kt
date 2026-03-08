package com.jii.movieapp.domain.usecase

import com.jii.movieapp.core.utils.Resource
import com.jii.movieapp.domain.model.MoviePage
import com.jii.movieapp.domain.repository.IMovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMovieListUseCase @Inject constructor(
    private val repository: IMovieRepository
) {
    suspend operator fun invoke(genreId: Int, page: Int): Flow<Resource<MoviePage?>> {
        return repository.getMovieList(genreId, page)
    }
}