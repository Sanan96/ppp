package com.example.movietracker.domain

import javax.inject.Inject

class AddToWatchListUseCase @Inject constructor (private val repository: MyRepository) {
  suspend fun invoke(move:MovieDetailsData) {
        repository.addToWatchList(move)
    }
}