package com.jii.movieapp.data.repository

import com.jii.movieapp.core.utils.Resource
import com.jii.movieapp.data.mapper.toDomain
import com.jii.movieapp.data.remote.response.GenreMovieResponse
import com.jii.movieapp.data.remote.response.MovieReviewResponse
import com.jii.movieapp.data.remote.response.MovieVideoItem
import com.jii.movieapp.data.remote.service.MovieApiService
import com.jii.movieapp.domain.model.MovieDetail
import com.jii.movieapp.domain.model.MoviePage
import com.jii.movieapp.domain.repository.IMovieRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import java.io.IOException
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val apiService: MovieApiService
) : IMovieRepository {
    override suspend fun getMovieGenreList(): Flow<Resource<GenreMovieResponse>> = flow {
        emit(Resource.Loading)

        try {
            val response = apiService.getMovieGenreList()

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null) {
                    emit(Resource.Success(body))
                } else {
                    emit(Resource.Error("Empty response body"))
                }
            } else {
                emit(Resource.Error("Error ${response.code()} ${response.message()}"))
            }
        } catch (_: IOException) {
            emit(Resource.Error("No internet connection"))
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun getMovieList(genreId: Int, page: Int): Flow<Resource<MoviePage?>> = flow {
        emit(Resource.Loading)
        try {
            val response = apiService.getMovieList(genreId, page)

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    val movies = response.body()?.toDomain()
                    emit(Resource.Success(movies))
                } else {
                    emit(Resource.Error("Empty response body"))
                }
            } else {
                emit(Resource.Error("Error ${response.code()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown error"))
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun getDetailMovie(movieId: Int): Flow<Resource<MovieDetail?>> = flow {
        emit(Resource.Loading)
        try {
            val response = apiService.getMovieDetail(movieId)

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    val movies = response.body()?.toDomain()
                    emit(Resource.Success(movies))
                } else {
                    emit(Resource.Error("Empty response body"))
                }
            } else {
                emit(Resource.Error("Error ${response.code()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown error"))
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun getMovieVideo(movieId: Int): Flow<Resource<MovieVideoItem?>> = flow {
        emit(Resource.Loading)
        try {
            val response = apiService.getMovieDetailVideo(movieId)

            if (response.isSuccessful) {
                val body = response.body()
                if (body?.results != null) {
                    val movie = response.body()?.results?.firstOrNull {
                        it.site == "YouTube" && it.type == "Trailer"
                    }
                    emit(Resource.Success(movie))
                } else {
                    emit(Resource.Error("Empty response body"))
                }
            } else {
                emit(Resource.Error("Error ${response.code()}"))
            }
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "Unknown error"))
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun getMovieReviews(
        movieId: Int,
        page: Int
    ): Flow<Resource<MovieReviewResponse?>> =
        flow {
            emit(Resource.Loading)
            try {
                val response = apiService.getMovieReviews(movieId, page)

                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        emit(Resource.Success(body))
                    } else {
                        emit(Resource.Error("Empty response body"))
                    }
                } else {
                    emit(Resource.Error("Error ${response.code()}"))
                }
            } catch (e: Exception) {
                emit(Resource.Error(e.message ?: "Unknown error"))
            }
        }.flowOn(Dispatchers.IO)
}
