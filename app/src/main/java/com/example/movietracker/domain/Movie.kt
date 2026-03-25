package com.example.movietracker.domain

data class Movie(
    val id:Int,
    val posterPath:String?,
    val title:String,
    val voteAverage : Double,
    val overview:String
)
