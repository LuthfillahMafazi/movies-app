package com.jii.movieapp.data.remote.service

import com.jii.movieapp.data.remote.response.MovieResponse
import com.jii.movieapp.data.remote.response.GenreMovieResponse
import com.jii.movieapp.data.remote.response.MovieDetailResponse
import com.jii.movieapp.data.remote.response.MovieReviewResponse
import com.jii.movieapp.data.remote.response.MovieVideoResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieApiService {
    @GET("genre/movie/list")
    suspend fun getMovieGenreList(): Response<GenreMovieResponse>

    @GET("discover/movie")
    suspend fun getMovieList(
        @Query("with_genres") withGenres: Int,
        @Query("page") page: Int,
    ): Response<MovieResponse>

    @GET("movie/{id}")
    suspend fun getMovieDetail(
        @Path("id") movieId: Int,
    ): Response<MovieDetailResponse>

    @GET("movie/{id}/videos")
    suspend fun getMovieDetailVideo(
        @Path("id") movieId: Int,
    ): Response<MovieVideoResponse>

    @GET("movie/{id}/reviews")
    suspend fun getMovieReviews(
        @Path("id") movieId: Int,
        @Query("page") page: Int
    ): Response<MovieReviewResponse>
}