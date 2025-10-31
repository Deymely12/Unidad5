package com.example.amphibians.data

import com.example.amphibians.model.Book

interface BooksRepository {
    suspend fun getBooks(query: String): List<Book>
}
