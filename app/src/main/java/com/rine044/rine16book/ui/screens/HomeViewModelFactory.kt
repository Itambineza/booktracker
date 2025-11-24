package com.rine044.rine16book.ui.screens

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.rine044.rine16book.Data.BookDatabase
import com.rine044.rine16book.Data.DefaultBookRepository

class HomeViewModelFactory(
    private val appContext: Context
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST") // 👈 removes the unchecked cast warning
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            val db = BookDatabase.getInstance(appContext)
            val repo = DefaultBookRepository(db.bookDao())
            return HomeViewModel(repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
