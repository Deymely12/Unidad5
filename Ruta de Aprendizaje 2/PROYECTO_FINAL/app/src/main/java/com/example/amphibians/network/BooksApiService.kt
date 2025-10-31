package com.example.amphibians.network

import com.example.amphibians.model.BookResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface BooksApiService {
    @GET("volumes")
    suspend fun getBooks(
        @Query("q") query: String
    ): BookResponse
}
