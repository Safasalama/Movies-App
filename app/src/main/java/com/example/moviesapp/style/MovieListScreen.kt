package com.example.moviesapp.style

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.moviesapp.data.MovieApi
import com.example.moviesapp.ui.theme.DarkGrey
import com.example.moviesapp.ui.theme.lighrGrey
import com.example.moviesapp.ui.theme.selected
import com.example.moviesapp.viewmodel.MovieViewModel

@Composable
fun MovieListScreen(
    viewModel: MovieViewModel,
    onMovieClick: (Int) -> Unit
) {
    val movies = viewModel.movies
    val isLoading = viewModel.isLoading
    val categories = listOf("popular", "top_rated", "upcoming")
    var selectedCategory by remember { mutableStateOf("popular") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkGrey)
            .padding(16.dp)
    ) {
        // Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            categories.forEach { category ->
                Button(
                    onClick = {
                        selectedCategory = category
                        viewModel.fetchMovies(category)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedCategory == category) selected else DarkGrey,
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = category.replace("_", " ").replaceFirstChar { it.uppercase() }
                    )
                }
            }
        }

        // List
        if (isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(movies) { movie ->
                    val imageUrl = movie.poster_path?.let { MovieApi.IMAGE_BASE_URL + it }

                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { movie.id?.let { onMovieClick(it) } }
                                .padding(8.dp)
                        ) {
                            Image(
                                painter = rememberAsyncImagePainter(model = imageUrl),
                                contentDescription = movie.title,
                                modifier = Modifier
                                    .width(100.dp)
                                    .height(150.dp)
                                    .border(1.dp, Color.LightGray),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = movie.title ?: "No title",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White
                                )
                                Text(
                                    text = movie.release_date ?: "",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = lighrGrey
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "⭐ ${movie.vote_average ?: 0.0}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.Yellow
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "(${movie.vote_count ?: 0} votes)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = lighrGrey
                                    )
                                }
                            }
                        }

                        Divider(
                            color = lighrGrey,
                            thickness = 1.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 108.dp)
                        )
                    }
                }
            }
        }
    }
}
