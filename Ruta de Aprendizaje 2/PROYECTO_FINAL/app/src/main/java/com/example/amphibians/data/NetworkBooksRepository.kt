package com.example.amphibians.data

import com.example.amphibians.model.Book
import com.example.amphibians.model.BookResponse
import com.example.amphibians.network.BooksApiService

class NetworkBooksRepository(
    private val booksApiService: BooksApiService
) : BooksRepository {

    override suspend fun getBooks(query: String): List<Book> {
        val response: BookResponse = booksApiService.getBooks(query)
        val items = response.items ?: emptyList() // 🔹 Evita el error de null list

        return items.mapNotNull { item ->
            val volumeInfo = item.volumeInfo
            val imageUrl = volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://")
                ?: volumeInfo.imageLinks?.smallThumbnail?.replace("http://", "https://")
                ?: return@mapNotNull null

            Book(
                id = item.id,
                title = volumeInfo.title,
                imageUrl = imageUrl
            )
        }
    }
}
