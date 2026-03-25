package com.example.movietracker.domain

import javax.inject.Inject

class MovieDetailUseCase @Inject constructor (private val repository: MyRepository) {
    suspend fun invoke(id:Int): MovieDetailsData{
        return repository.movieDetails(id)
    }
}