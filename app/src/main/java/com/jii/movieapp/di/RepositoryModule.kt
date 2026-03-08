package com.jii.movieapp.di

import com.jii.movieapp.data.remote.service.MovieApiService
import com.jii.movieapp.data.repository.MovieRepositoryImpl
import com.jii.movieapp.domain.repository.IMovieRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideAuthRepository(
        api: MovieApiService,
    ): IMovieRepository {
        return MovieRepositoryImpl(api)
    }
}