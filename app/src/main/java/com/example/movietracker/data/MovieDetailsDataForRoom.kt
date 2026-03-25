package com.example.movietracker.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.movietracker.domain.NameAndIdData

@Entity(tableName = "movies")
data class MovieDetailsDataForRoom(
    val genres: List<NameAndIdDataForRoom>,
    @PrimaryKey(autoGenerate = true)
    val id:Int,
    @ColumnInfo(name = "imdb_id")
    val imdbId: String,
    @ColumnInfo(name = "overview")
    val overview: String,
    @ColumnInfo(name = "posterPath")
    val posterPath : String,
    @ColumnInfo(name = "releaseDate")
    val releaseDate : String,
    @ColumnInfo(name = "runtime")
    val runtime: String,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "backdropPath")
    val backdropPath:String
)
