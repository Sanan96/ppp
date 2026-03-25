package com.example.movietracker.data

data class MovieDetailsDto(
    val genres: List<NameAndIdDto>,
    val id:Int,
    val imdb_id: String,
    val overview: String,
    val poster_path : String,
    val release_date : String,
    val runtime: String,
    val title: String,
    val backdrop_path:String
)
