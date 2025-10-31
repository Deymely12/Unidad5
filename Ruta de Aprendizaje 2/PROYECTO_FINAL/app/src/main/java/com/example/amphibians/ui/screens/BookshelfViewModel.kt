package com.example.amphibians.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.amphibians.BookshelfApplication
import com.example.amphibians.data.BooksRepository
import com.example.amphibians.model.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface BooksUiState {
    data class Success(val books: List<Book>) : BooksUiState
    data class Error(val message: String) : BooksUiState
    object Loading : BooksUiState
}

class BookshelfViewModel(
    private val repository: BooksRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<BooksUiState>(BooksUiState.Loading)
    val uiState: StateFlow<BooksUiState> = _uiState

    init {
        getBooks()
    }

    private fun getBooks() {
        viewModelScope.launch {
            try {
                val result = repository.getBooks("android")
                _uiState.value = BooksUiState.Success(result)
            } catch (e: Exception) {
                _uiState.value = BooksUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as BookshelfApplication)
                BookshelfViewModel(application.container.booksRepository)
            }
        }
    }
}
