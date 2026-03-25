package com.example.movietracker.domain

data class MovieDetailsData(
    val genres: List<NameAndIdData>,
    val id:Int,
    val imdbId: String,
    val overview: String,
    val posterPath : String,
    val releaseDate : String,
    val runtime: String,
    val title: String,
    val backdropPath:String
)
