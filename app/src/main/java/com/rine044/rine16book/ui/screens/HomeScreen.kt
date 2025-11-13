package com.rine044.rine16book.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onAvailableBooks: () -> Unit,
    onMyLibrary: () -> Unit,
    onMyReviews: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text("Welcome Back!", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(30.dp))

        Button(
            onClick = onAvailableBooks,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Available Books") }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = onMyLibrary,
            modifier = Modifier.fillMaxWidth()
        ) { Text("My Library") }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = onMyReviews,
            modifier = Modifier.fillMaxWidth()
        ) { Text("My Reviews") }
    }
}
