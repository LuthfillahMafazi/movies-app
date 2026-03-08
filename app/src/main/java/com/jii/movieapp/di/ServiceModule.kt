package com.jii.movieapp.di

import com.jii.movieapp.BuildConfig
import com.jii.movieapp.data.remote.service.MovieApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {
    @Singleton
    @Provides
    fun provideMovieService(
        client: OkHttpClient
    ) : MovieApiService {
        return NetworkModule
            .buildRetrofit(BuildConfig.BASE_URL, client)
            .create(MovieApiService::class.java)
    }
}