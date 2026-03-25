package com.example.movietracker.data

data class PopularMoviesResponseDTO(
    val page: Int,
    val results: List<MovieDto>
)
