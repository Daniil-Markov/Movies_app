package com.example.movies_app.presentation

import android.os.Message
import com.example.movies_app.data.MovieRepositoryImpl
import com.example.movies_app.domain.GetMovieUseCase
import com.example.movies_app.domain.Movie

class MovieDetailsViewModel {

    private val repository = MovieRepositoryImpl()

    private val getMovieUseCase = GetMovieUseCase(repository)



}





