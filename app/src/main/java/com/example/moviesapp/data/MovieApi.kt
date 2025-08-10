package com.example.moviesapp.data

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

// Retrofit Interface
interface MovieApi {
    @GET("movie/{category}")
    suspend fun getMovieList(
        @Path("category") category: String,
        @Query("page") page: Int,
        @Query("api_key") apiKey: String = API_KEY
    ):MovieListDto
    companion object{
        const val BASE_URL="https://api.themoviedb.org/3/"
        const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"
        const val API_KEY = "f7797223cf66ab98618977305054a9fe"

    }
}