package com.example.movietracker.data

import androidx.lifecycle.LiveData
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.movietracker.domain.MovieDetailsData
import kotlinx.coroutines.flow.Flow

interface MovieDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movie: MovieDetailsDataForRoom)

    @Query("SELECT * FROM movies")
    fun getAllUsers(): Flow<List<MovieDetailsDataForRoom>>

    @Delete
    suspend fun delete(movie: MovieDetailsDataForRoom)
}