package com.jii.movieapp.domain.repository

import com.jii.movieapp.core.utils.Resource
import com.jii.movieapp.data.remote.response.GenreMovieResponse
import com.jii.movieapp.data.remote.response.MovieReviewResponse
import com.jii.movieapp.data.remote.response.MovieVideoItem
import com.jii.movieapp.domain.model.MovieDetail
import com.jii.movieapp.domain.model.MoviePage
import kotlinx.coroutines.flow.Flow

interface IMovieRepository {
    suspend fun getMovieGenreList(): Flow<Resource<GenreMovieResponse>>
    suspend fun getMovieList(genreId: Int, page: Int): Flow<Resource<MoviePage?>>
    suspend fun getDetailMovie(movieId: Int): Flow<Resource<MovieDetail?>>
    suspend fun getMovieVideo(movieId: Int): Flow<Resource<MovieVideoItem?>>
    suspend fun getMovieReviews(movieId: Int, page: Int): Flow<Resource<MovieReviewResponse?>>
}