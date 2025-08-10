package com.example.moviesapp.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviesapp.data.MovieDto
import com.example.moviesapp.data.MovieRepository
import kotlinx.coroutines.launch
//save data and manage
class MovieViewModel(private val repository: MovieRepository) : ViewModel() {

    var movies by mutableStateOf<List<MovieDto>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    init {
        fetchMovies()
    }

    private fun fetchMovies() {
        viewModelScope.launch {
            isLoading = true
            movies = repository.getMovies()
            isLoading = false
        }
    }
    fun fetchMovies(category: String = "popular") {
        viewModelScope.launch {
            isLoading = true
            movies = repository.getMovies(category)
            isLoading = false
        }
    }

}
