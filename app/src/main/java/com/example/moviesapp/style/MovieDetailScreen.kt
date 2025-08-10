package com.example.moviesapp.style

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.moviesapp.R
import com.example.moviesapp.data.MovieApi
import com.example.moviesapp.ui.theme.DarkGrey
import com.example.moviesapp.ui.theme.lighrGrey
import com.example.moviesapp.ui.theme.selected
import com.example.moviesapp.viewmodel.MovieViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailScreen(
    movieId: Int,
    viewModel: MovieViewModel,
    onBackClick: () -> Unit
) {
    val movie = viewModel.movies.find { it.id == movieId }

    if (movie != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkGrey)
        ) {
            TopAppBar(
                title = {
                    Text(
                        text = movie.title ?: "",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { onBackClick() }) {
                        Icon(
                            painter = painterResource(id = R.drawable.backicon),
                            contentDescription = "Back",
                            tint = selected
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkGrey
                )
            )

            Column(modifier = Modifier.padding(16.dp)) {
                val imageUrl = movie.poster_path?.let { MovieApi.IMAGE_BASE_URL + it }

                Image(
                    painter = rememberAsyncImagePainter(imageUrl),
                    contentDescription = movie.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Release: ${movie.release_date}",
                    style = MaterialTheme.typography.bodySmall.copy( color = lighrGrey)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = movie.overview ?: "",
                    style = MaterialTheme.typography.bodyLarge.copy(color = Color.White)
                )
            }
        }
    } else {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Movie not found.", color = Color.White)
        }
    }
}
