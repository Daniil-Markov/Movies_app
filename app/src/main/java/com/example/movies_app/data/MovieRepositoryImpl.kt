package com.example.movies_app.data

import com.example.movies_app.domain.Movie
import com.example.movies_app.domain.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.flow.update

class MovieRepositoryImpl : MovieRepository {

    private val testData = mutableListOf<Movie>().apply{
        repeat(10){
            add(Movie(it, "Фильм $it", "Name $it", it, it.toFloat(), "", "Описание фильма $it", listOf("genre 1, genre 2")))
        }

    }
    private val moviesListFlow = MutableStateFlow<List<Movie>>(testData)

    override suspend fun getMovies(): List<Movie> {
        return moviesListFlow.value
    }

    override suspend fun filterMovies(genre: String): List<Movie> {
         return moviesListFlow.value.filter {
             it.genres.contains(genre)
         }
    }

    override suspend fun getMovieById(id: Int): Movie {
        return moviesListFlow.value.first{
            it.id == id
        }
    }
}