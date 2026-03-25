package com.example.movietracker.domain

import javax.inject.Inject

class SearchMovieByNameUseCase @Inject constructor (private val repository: MyRepository) {
    suspend fun invoke (query:String): List<Movie>{
        return repository.searchMovieByName(query)
    }
}