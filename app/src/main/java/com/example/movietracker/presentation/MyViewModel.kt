package com.example.movietracker.presentation

import android.view.View
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.movietracker.data.AppDatabase
import com.example.movietracker.data.MovieDetailsDataForRoom
import com.example.movietracker.domain.AddToWatchListUseCase
import com.example.movietracker.domain.GetPopularMoviesUseCase
import com.example.movietracker.domain.Movie
import com.example.movietracker.domain.MovieDetailUseCase
import com.example.movietracker.domain.MovieDetailsData
import com.example.movietracker.domain.MyRepository
import com.example.movietracker.domain.PopularMoviesResponse
import com.example.movietracker.domain.SearchMovieByNameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyViewModel @Inject constructor(
    private val useCase: GetPopularMoviesUseCase,
    private val searchMovieUseCase: SearchMovieByNameUseCase,
    private val movieDetailUseCase: MovieDetailUseCase,
    private val database: AppDatabase,
    private val addToWatchListUseCase: AddToWatchListUseCase,
    private val repository: MyRepository
) : ViewModel() {

    private val _model = MutableLiveData<List<Movie>>()
    val model: LiveData<List<Movie>> = _model

    private val _details = MutableLiveData<MovieDetailsData>()
    val details : LiveData<MovieDetailsData> = _details

    val allUsers: Flow<List<MovieDetailsDataForRoom>> = database.movieDao().getAllUsers()

    fun insert(movie: MovieDetailsDataForRoom) = viewModelScope.launch {
        database.movieDao().insert(movie)
    }

    fun delete(movie: MovieDetailsDataForRoom) = viewModelScope.launch {
        database.movieDao().delete(movie)
    }

    val watchList = repository.getWatchList().asLiveData()

    fun addToWatchList(movie: MovieDetailsData){
        viewModelScope.launch {
            addToWatchListUseCase.invoke(movie)
            //kk
        }
    }

    fun getPopularMovies() {
        viewModelScope.launch {
            val result = useCase.invoke()
            _model.postValue(result.results)
        }
    }

    fun searchMovie(name: String) {
        viewModelScope.launch {
            val result = searchMovieUseCase.invoke(name)
            _model.postValue(result)
        }
    }

    fun getMoviewDetails(id: Int) {
        viewModelScope.launch {
            val resui = movieDetailUseCase.invoke(id)
            _details.postValue(resui)
        }
    }

    fun getMoviewDetoails(id: Int) {
        viewModelScope.launch {
            val resui = movieDetailUseCase.invoke(id)
            _details.postValue(resui)
        }
    }
}
