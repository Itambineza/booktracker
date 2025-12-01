package com.rine044.rine16book.data

import kotlinx.coroutines.flow.Flow

class DefaultBookRepository(
    private val dao: BookDao
) : BookRepository {

    override fun getAllBooks(): Flow<List<Book>> = dao.getAllBooks()

    override suspend fun getBookById(bookId: Int): Book? =
        dao.getBookById(bookId)

    override suspend fun updateReview(bookId: Int, review: String) {
        dao.updateReview(bookId, review)
    }
}
