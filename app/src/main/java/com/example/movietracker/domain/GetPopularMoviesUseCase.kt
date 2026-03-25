package com.example.movietracker.domain

import javax.inject.Inject

class GetPopularMoviesUseCase @Inject constructor (private val repository: MyRepository) {
   suspend fun invoke(): PopularMoviesResponse{
    return repository.getPopularMovies()
    }
}