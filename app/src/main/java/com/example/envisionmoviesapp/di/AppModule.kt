package com.example.envisionmoviesapp.di

import android.content.Context
import androidx.room.Room
import com.example.envisionmoviesapp.data.local.MovieDao
import com.example.envisionmoviesapp.data.local.MovieDatabase
import com.example.envisionmoviesapp.data.remote.MovieApi
import com.example.envisionmoviesapp.data.repository.MovieRepositoryImpl
import com.example.envisionmoviesapp.domain.repository.MovieRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApi(): MovieApi =
        Retrofit.Builder()
            .baseUrl("https://ghibliapi.vercel.app/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MovieApi::class.java)

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MovieDatabase =
        Room.databaseBuilder(
            context,
            MovieDatabase::class.java,
            "movies.db"
        ).build()

    @Provides
    fun provideDao(db: MovieDatabase) = db.movieDao()

    @Provides
    fun provideRepository(
        api: MovieApi,
        dao: MovieDao
    ): MovieRepository = MovieRepositoryImpl(api, dao)
}