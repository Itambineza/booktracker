package com.rine044.rine16book.Data


import kotlinx.coroutines.flow.Flow

interface BookRepository {
    fun getAllBooks(): Flow<List<BookEntity>>
    suspend fun insertSampleBooksIfEmpty()
}

class DefaultBookRepository(
    private val dao: BookDao
) : BookRepository {

    override fun getAllBooks(): Flow<List<BookEntity>> = dao.getAllBooks()

    override suspend fun insertSampleBooksIfEmpty() {
        // Check if DB is empty; if so, pre-populate with some books
        val existing = dao.getAllOnce()
        if (existing.isEmpty()) {
            dao.insertBook(
                BookEntity(
                    title = "Atomic Habits",
                    author = "James Clear",
                    pagesRead = 156,
                    totalPages = 320
                )
            )
            dao.insertBook(
                BookEntity(
                    title = "The Psychology of Money",
                    author = "Morgan Housel",
                    pagesRead = 89,
                    totalPages = 252
                )
            )
            dao.insertBook(
                BookEntity(
                    title = "milk and honey",
                    author = "Rupi Kaur",
                    pagesRead = 208,
                    totalPages = 208
                )
            )
            dao.insertBook(
                BookEntity(
                    title = "The Midnight Library",
                    author = "Matt Haig",
                    pagesRead = 0,
                    totalPages = 304
                )
            )
        }
    }
}
