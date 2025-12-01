package com.rine044.rine16book.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rine044.rine16book.data.Book
import com.rine044.rine16book.data.BookDatabase
import kotlinx.coroutines.launch

@Composable
fun BookDetailsScreen(
    bookId: Int,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var book by remember { mutableStateOf<Book?>(null) }
    var reviewText by rememberSaveable { mutableStateOf("") }

    // Load the book from DB when the screen opens
    LaunchedEffect(bookId) {
        val dao = BookDatabase.getInstance(context).bookDao()
        val loaded = dao.getBookById(bookId)
        book = loaded
        reviewText = loaded?.review.orEmpty()
    }

    // Simple "loading" or "not found" fallback
    if (book == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Loading book details...", style = MaterialTheme.typography.bodyMedium)
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = book!!.title,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold
            )
        )

        Text(
            text = "Write your review:",
            style = MaterialTheme.typography.bodyMedium
        )

        OutlinedTextField(
            value = reviewText,
            onValueChange = { reviewText = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            placeholder = { Text("Type your thoughts about this book...") }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = onBack,
                modifier = Modifier.weight(1f)
            ) {
                Text("Cancel")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = {
                    scope.launch {
                        if (reviewText.isNotBlank()) {
                            val dao = BookDatabase.getInstance(context).bookDao()
                            dao.updateReview(bookId, reviewText)   // ✅ update by ID

                            Toast
                                .makeText(context, "Review saved", Toast.LENGTH_SHORT)
                                .show()

                            onBack()
                        } else {
                            Toast
                                .makeText(context, "Review cannot be empty", Toast.LENGTH_SHORT)
                                .show()
                        }
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Save Review")
            }
        }
    }
}
