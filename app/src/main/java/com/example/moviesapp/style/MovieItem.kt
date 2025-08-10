package com.example.moviesapp.style

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.moviesapp.data.MovieApi
import com.example.moviesapp.data.MovieDto
import com.example.moviesapp.ui.theme.DarkGrey

@Composable
fun MovieItem(movie: MovieDto) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(DarkGrey, shape = RoundedCornerShape(12.dp))
            .padding(8.dp)
    ) {
        val imageUrl = "${MovieApi.IMAGE_BASE_URL}${movie.poster_path}"

        AsyncImage(
            model = imageUrl,
            contentDescription = movie.title,
            modifier = Modifier
                .width(100.dp)
                .height(150.dp)
                .clip(RoundedCornerShape(8.dp))
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(
                text = movie.title ?: "No Title",
                style = MaterialTheme.typography.titleLarge.copy(color = Color.White),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = movie.overview ?: "No Description",
                style = MaterialTheme.typography.bodyMedium.copy(color = Color.White),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
