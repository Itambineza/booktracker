package com.rine044.rine16book.data

import kotlinx.coroutines.flow.Flow

interface BookRepository {

    fun getAllBooks(): Flow<List<Book>>

    suspend fun getBookById(bookId: Int): Book?

    suspend fun updateReview(bookId: Int, review: String)
}
