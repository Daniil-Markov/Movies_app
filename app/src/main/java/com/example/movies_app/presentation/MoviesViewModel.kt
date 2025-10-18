package com.example.movies_app.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movies_app.data.MovieRepositoryImpl
import com.example.movies_app.domain.FilterMoviesByGenreUseCase
import com.example.movies_app.domain.GetMoviesListUseCase
import com.example.movies_app.domain.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.selects.select

class MoviesViewModel: ViewModel() {

    private val repository = MovieRepositoryImpl()
    private val getMoviesListUseCase = GetMoviesListUseCase(repository)
    private val filterMoviesByGenreUseCase = FilterMoviesByGenreUseCase(repository)
    private val _state = MutableStateFlow<MoviesScreenState>(MoviesScreenState.Loading)

    val state = _state.asStateFlow()

    init {
        Log.d("MoviesViewModel", "MoviesViewModel")
        viewModelScope.launch {
            try {
                val movies = getMoviesListUseCase()
                val genres = movies.flatMap { it.genres }.distinct()
                _state.value = MoviesScreenState.Success(
                    movies = movies,
                    selectedGenre = "",
                    genres = genres
                    )
            }
            catch (e: Exception){
                _state.value = MoviesScreenState.Error(e.message ?: "Unknown Error")
            }
        }
    }


    fun onGenreClicked(genre: String){
        viewModelScope.launch {
            val filtered = filterMoviesByGenreUseCase(genre)
            val movies = getMoviesListUseCase()
            val genres = movies.flatMap { it.genres }.distinct()
            _state.value = MoviesScreenState.Success(
                movies = filtered,
                selectedGenre = genre,
                genres = genres
            )
        }
    }

    fun onMovieClicked(movie: Movie){
        Log.d("MoviesViewModel", "onMovieClicked")
    }

}

sealed interface MoviesScreenState{
    data object Loading: MoviesScreenState
    data class Success(
        val movies: List<Movie>,
        val selectedGenre: String,
        val genres: List<String>
    ): MoviesScreenState

    data class Error(val message: String): MoviesScreenState
}