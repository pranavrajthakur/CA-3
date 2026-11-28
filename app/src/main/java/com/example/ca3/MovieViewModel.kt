package com.example.ca3

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class MovieViewModel : ViewModel() {

    private val repository = MovieRepository()

    val movieList: StateFlow<List<Movie>> = repository.getAllMovies()

    val movieCount: StateFlow<Int> = movieList.map { it.size }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = 0
        )

    fun addMovie(title: String, genre: String) {
        if (title.isNotBlank() && genre.isNotBlank()) {
            repository.addMovie(Movie(title.trim(), genre.trim()))
        }
    }
}
