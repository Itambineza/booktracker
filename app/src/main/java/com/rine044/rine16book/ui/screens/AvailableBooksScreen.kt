package com.rine044.rine16book.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AvailableBooksScreen(onBookClick: (String) -> Unit) {

    val books = listOf("Book A", "Book B", "Book C")

    LazyColumn {
        items(books) { book ->
            Card(
                onClick = { onBookClick(book) },
                modifier = Modifier.padding(8.dp)
            ) {
                Text(book, modifier = Modifier.padding(16.dp))
            }
        }
    }
}
