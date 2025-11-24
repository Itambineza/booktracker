package com.rine044.rine16book.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rine044.rine16book.Data.BookEntity
import com.rine044.rine16book.Data.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: BookRepository
) : ViewModel() {

    private val _currentlyReading = MutableStateFlow<List<Book>>(emptyList())
    val currentlyReading: StateFlow<List<Book>> = _currentlyReading

    private val _recentlyFinished = MutableStateFlow<List<Book>>(emptyList())
    val recentlyFinished: StateFlow<List<Book>> = _recentlyFinished

    init {
        viewModelScope.launch {
            // Pre-populate DB the first time
            repository.insertSampleBooksIfEmpty()

            // Listen to all books and split into two lists for the UI
            repository.getAllBooks().collect { entities ->
                val uiBooks = entities.map { it.toUiBook() }

                // For now: first 2 as "currently reading", rest as "recently finished"
                _currentlyReading.value = uiBooks.take(2)
                _recentlyFinished.value = uiBooks.drop(2)
            }
        }
    }
}

// Mapper from Room entity -> UI model
private fun BookEntity.toUiBook(): Book {
    return Book(
        title = this.title,
        author = this.author,
        pagesRead = this.pagesRead,
        totalPages = this.totalPages
    )
}
