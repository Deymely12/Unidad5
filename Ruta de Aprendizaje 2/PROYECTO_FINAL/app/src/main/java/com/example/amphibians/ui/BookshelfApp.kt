package com.example.amphibians.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.amphibians.ui.screens.BooksUiState
import com.example.amphibians.ui.screens.BookshelfViewModel
import com.example.amphibians.ui.screens.HomeScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookshelfApp() {
    val viewModel: BookshelfViewModel = viewModel(factory = BookshelfViewModel.Factory)
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Bookshelf") }) }
    ) { innerPadding ->
        HomeScreen(
            uiState = uiState,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
