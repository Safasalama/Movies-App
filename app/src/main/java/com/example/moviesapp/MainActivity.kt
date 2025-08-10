package com.example.moviesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.moviesapp.data.MovieRepository
import com.example.moviesapp.data.RetrofitInstance
import com.example.moviesapp.style.MovieDetailScreen
import com.example.moviesapp.style.MovieListScreen
import com.example.moviesapp.ui.theme.MoviesAppTheme
import com.example.moviesapp.viewmodel.MovieViewModel
import com.example.moviesapp.viewmodel.MovieViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MoviesAppTheme {
                val navController = rememberNavController()
                val repository = MovieRepository(RetrofitInstance.api)
                val viewModelFactory = MovieViewModelFactory(repository)
                val viewModel: MovieViewModel = viewModel(factory = viewModelFactory)

                NavHost(navController = navController, startDestination = "movie_list") {
                    composable("movie_list") {
                        MovieListScreen(
                            viewModel = viewModel,
                            onMovieClick = { movieId ->
                                navController.navigate("movie_detail/$movieId")
                            }
                        )
                    }
                    composable(
                        route = "movie_detail/{movieId}",
                        arguments = listOf(navArgument("movieId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val movieId = backStackEntry.arguments?.getInt("movieId") ?: 0
                        MovieDetailScreen(movieId = movieId, viewModel = viewModel,
                            onBackClick = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}


