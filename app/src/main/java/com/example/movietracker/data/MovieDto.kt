package com.example.movietracker.data

data class MovieDto(
    val id:Int,
    val poster_path:String,
    val title:String,
    val vote_average : Double,
    val overview:String
)
