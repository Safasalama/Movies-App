package com.example.moviesapp.data
//connect view model with api
class MovieRepository(private val api: MovieApi) {
    suspend fun getMovies(category: String = "popular", page: Int = 1): List<MovieDto> {
        return api.getMovieList(category, page).results
    }
}

