package com.example.movietracker.domain


data class PopularMoviesResponse(
    val page: Int,
    val results: List<Movie>
)
