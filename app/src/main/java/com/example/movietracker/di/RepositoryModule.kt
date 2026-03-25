package com.example.movietracker.di

import com.example.movietracker.data.RepositoryImpl
import com.example.movietracker.domain.MyRepository
import com.example.movietracker.domain.PopularMoviesResponse
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindItemRepository(
        itemRepositoryImpl: RepositoryImpl): MyRepository
}