package com.example.movies_app.domain

import kotlinx.coroutines.flow.FlowCollector

interface MovieRepository {
    suspend fun getMovies(): List<Movie>

    suspend fun filterMovies(genre: String): List<Movie>
    suspend fun getMovieById(id: Int): Movie
}