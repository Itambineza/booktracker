package com.rine044.rine16book.ui.screens

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.rine044.rine16book.data.Book
import com.rine044.rine16book.data.BookDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    // Get DAO from your Room database
    private val bookDao = BookDatabase.getInstance(application).bookDao()

    // Expose all books as a StateFlow backed by Room
    val allBooks: StateFlow<List<Book>> = bookDao.getAllBooks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )
}
