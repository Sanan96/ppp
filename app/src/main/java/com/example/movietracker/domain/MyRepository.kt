package com.example.movietracker.domain

import com.example.movietracker.data.MovieDto
import kotlinx.coroutines.flow.Flow

interface MyRepository {
    suspend fun getPopularMovies(): PopularMoviesResponse

    suspend fun searchMovieByName(query: String): List<Movie>

    suspend fun movieDetails(id: Int): MovieDetailsData

    suspend fun addToWatchList(movie: MovieDetailsData)
    fun getWatchList(): Flow<List<MovieDetailsData>>

}