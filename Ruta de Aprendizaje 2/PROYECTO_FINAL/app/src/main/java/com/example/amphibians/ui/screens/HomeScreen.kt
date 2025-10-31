package com.example.amphibians.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.amphibians.model.Book

@Composable
fun HomeScreen(
    uiState: BooksUiState,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        is BooksUiState.Loading -> Text("Cargando libros...")
        is BooksUiState.Error -> Text("Error: ${uiState.message}")
        is BooksUiState.Success -> BookGrid(books = uiState.books)
    }
}

@Composable
fun BookGrid(books: List<Book>, modifier: Modifier = Modifier) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(120.dp),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp)
    ) {
        items(books) { book ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(8.dp)
            ) {
                AsyncImage(
                    model = book.imageUrl, // 🔹 CAMBIO AQUÍ
                    contentDescription = book.title,
                    modifier = Modifier
                        .size(150.dp)
                        .padding(4.dp),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = book.title,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
