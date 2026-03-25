package com.example.movietracker.data

import android.annotation.SuppressLint
import androidx.lifecycle.map
import com.example.movietracker.domain.Movie
import com.example.movietracker.domain.MovieDetailsData
import com.example.movietracker.domain.MyRepository
import com.example.movietracker.domain.NameAndIdData
import com.example.movietracker.domain.PopularMoviesResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RepositoryImpl @Inject constructor (private val apiService: ApiService, private val dao: MovieDao): MyRepository {

    @SuppressLint("SuspiciousIndentation")
    override suspend fun getPopularMovies(): PopularMoviesResponse {
    val api = apiService.getPopularMovies()
        return api.toDomain()

    }

    override suspend fun searchMovieByName(query: String): List<Movie> {
        val res = apiService.getMovieByName(query)
       return res.results.map { it.toDomain() }
    }

    override suspend fun movieDetails(id: Int): MovieDetailsData {
        val res = apiService.getMovieDetails(id)
        return res.toDomain()
    }

    override suspend fun addToWatchList(movie: MovieDetailsData) {
        dao.insert(movie.toEntity())
    }

    override fun getWatchList(): Flow<List<MovieDetailsData>> {
        return dao.getAllUsers().map { list ->
            list.map { it.toDomain() }
        }
    }

    fun MovieDetailsData.toEntity(): MovieDetailsDataForRoom{
        return MovieDetailsDataForRoom(
            genres = genres.map { it.toEntity() },
            id = id,
            imdbId = imdbId,
            overview = overview,
            posterPath = posterPath,
            releaseDate = releaseDate,
            runtime = runtime,
            title = title,
            backdropPath = backdropPath
        )
    }


    fun MovieDetailsDataForRoom.toDomain(): MovieDetailsData{
        return MovieDetailsData(
            genres = genres.map{it.toDomain()},
            id = id,
            imdbId = imdbId,
            overview = overview,
            posterPath = posterPath,
            releaseDate = releaseDate,
            runtime = runtime,
            title = title,
            backdropPath = backdropPath
        )
    }


    fun MovieDetailsDto.toDomain(): MovieDetailsData{
       return MovieDetailsData(
           genres = genres.map { it.toDomain() },
           id = id,
           imdbId = imdb_id,
           overview = overview,
           posterPath = poster_path,
           releaseDate = release_date,
           runtime = runtime,
           title = title,
           backdropPath = backdrop_path
        )
    }

    fun NameAndIdDto.toDomain(): NameAndIdData{
        return NameAndIdData(
            id = id,
            name = name
        )
    }



    fun PopularMoviesResponseDTO.toDomain(): PopularMoviesResponse{
        return PopularMoviesResponse(
            page = page,
            results = results.map { it.toDomain() }
        )
    }


    fun MovieDto.toDomain(): Movie{
        return Movie(
            id = id,
            posterPath = poster_path,
            title = title,
            voteAverage = vote_average,
            overview = overview
        )
    }
}