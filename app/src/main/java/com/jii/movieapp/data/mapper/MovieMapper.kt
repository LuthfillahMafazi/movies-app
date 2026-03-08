package com.jii.movieapp.data.mapper

import android.annotation.SuppressLint
import com.jii.movieapp.BuildConfig
import com.jii.movieapp.data.remote.response.MovieDetailResponse
import com.jii.movieapp.data.remote.response.MovieItem
import com.jii.movieapp.data.remote.response.MovieResponse
import com.jii.movieapp.domain.model.Movie
import com.jii.movieapp.domain.model.MovieDetail
import com.jii.movieapp.domain.model.MoviePage

fun MovieResponse.toDomain(): MoviePage {
    return MoviePage(
        page = page,
        totalPages = total_pages,
        movies = results.map { it.toDomain() }
    )
}

@SuppressLint("DefaultLocale")
fun MovieItem.toDomain(): Movie {
    return Movie(
        id = id,
        backdropPath = BuildConfig.BASE_IMAGE_URL + backdrop_path,
        originalTitle = original_title,
        overview = overview,
        posterPath = BuildConfig.BASE_IMAGE_URL + poster_path,
        releaseDate = release_date.take(4),
        video = video,
        voteAverage = String.format("%.1f", vote_average)
    )
}

@SuppressLint("DefaultLocale")
fun MovieDetailResponse.toDomain(): MovieDetail {
    return MovieDetail(
        id = id,
        backdropPath = BuildConfig.BASE_IMAGE_URL + backdrop_path,
        originalTitle = original_title,
        tagline = tagline,
        posterPath = BuildConfig.BASE_IMAGE_URL + poster_path,
        overview = overview,
        voteAverage = String.format("%.1f", vote_average),
        releaseDate = release_date.take(4),
        runtime = "$runtime Min",
        genres = genres.joinToString(" • ") { it.name }
    )
}