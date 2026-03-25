package com.example.movietracker.data

import org.intellij.lang.annotations.Language
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("movie/popular")
   suspend fun getPopularMovies(): PopularMoviesResponseDTO

   @GET ("search/movie")
   suspend fun getMovieByName(@Query ("query") query: String): SearchMoviesResponseDto

   @GET("movie/{movie_id}")
   suspend fun getMovieDetails(@Path("movie_id") movieId:Int): MovieDetailsDto

}