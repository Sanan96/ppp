package com.example.movietracker.data

data class SearchMoviesResponseDto(
    val page: Int,
    val results: List<MovieDto>
)
