package com.example.ca3

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MovieRepository {
    private val movies = MutableStateFlow<List<Movie>>(emptyList())

    fun getAllMovies(): StateFlow<List<Movie>> = movies.asStateFlow()

    fun addMovie(movie: Movie) {
        movies.value = movies.value + movie
    }
}
