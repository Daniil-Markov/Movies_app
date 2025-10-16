package com.example.movies_app.domain

import kotlinx.coroutines.flow.Flow

class GetMoviesListUseCase(private val repository: MovieRepository) {
    suspend operator fun invoke(): List<Movie> {
        return repository.getMovies()
    }
}