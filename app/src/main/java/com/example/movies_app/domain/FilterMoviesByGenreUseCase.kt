package com.example.movies_app.domain

class FilterMoviesByGenreUseCase(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(genre: String): List<Movie>{
        return repository.filterMovies(genre)
    }
}