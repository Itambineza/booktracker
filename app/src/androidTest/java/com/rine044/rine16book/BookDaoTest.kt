package com.rine044.rine16book

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rine044.rine16book.data.BookDao
import com.rine044.rine16book.data.BookDatabase
import com.rine044.rine16book.data.BookEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BookDaoTest {

    private lateinit var db: BookDatabase
    private lateinit var dao: BookDao

    @Before
    fun setup() {
        val context: Context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(
            context,
            BookDatabase::class.java
        )
            .allowMainThreadQueries() // OK for tests
            .build()

        dao = db.bookDao()
    }

    @After
    fun teardown() {
        db.close()
    }

    @Test
    fun insertBook_andReadBack() = runBlocking {
        val book = BookEntity(
            id = 0, // or omit if it's auto-generated
            title = "Test Book",
            author = "Test Author",
            pagesRead = 10,
            totalPages = 100
        )

        dao.insertBook(book)

        val allBooks = dao.getAllBooks().first()  // Flow -> List

        assertEquals(1, allBooks.size)
        assertEquals("Test Book", allBooks[0].title)
        assertEquals("Test Author", allBooks[0].author)
    }
}
