package com.example.movies_app.domain

class GetMovieUseCase(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(id: Int): Movie {
        return repository.getMovieById(id)
    }
}