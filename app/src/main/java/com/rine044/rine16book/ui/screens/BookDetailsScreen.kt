package com.rine044.rine16book.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

enum class BookStatus { TO_READ, READING, FINISHED }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailsScreen(
    bookId: String,
    onBack: () -> Unit = {}
) {
    // simple placeholder "book data" based on id
    val title = if (bookId.isNotBlank()) bookId else "Where the Crawdads Sing"
    val author = "Delia Owens"

    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("About", "Review", "Notes")

    var status by remember { mutableStateOf(BookStatus.TO_READ) }
    var reviewText by remember { mutableStateOf("") }
    var notesText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO: share */ }) {
                        Icon(Icons.Filled.Share, contentDescription = "Share")
                    }
                    IconButton(onClick = { /* TODO: more */ }) {
                        Icon(Icons.Filled.MoreVert, contentDescription = "More options")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // HEADER
            BookHeaderSectionSimple(
                title = title,
                author = author,
                status = status,
                onStatusChange = { status = it }
            )

            // TABS
            TabRow(selectedTabIndex = selectedTabIndex) {
                tabs.forEachIndexed { index, tabTitle ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = { Text(tabTitle) }
                    )
                }
            }

            when (selectedTabIndex) {
                0 -> AboutSectionSimple()
                1 -> ReviewSectionSimple(
                    reviewText = reviewText,
                    onReviewChange = { reviewText = it }
                )
                2 -> NotesSectionSimple(
                    notesText = notesText,
                    onNotesChange = { notesText = it }
                )
            }
        }
    }
}

@Composable
private fun BookHeaderSectionSimple(
    title: String,
    author: String,
    status: BookStatus,
    onStatusChange: (BookStatus) -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.Top) {

            // SIMPLE GREY PLACEHOLDER INSTEAD OF NETWORK IMAGE
            Box(
                modifier = Modifier
                    .size(width = 100.dp, height = 150.dp)
                    .background(Color.LightGray, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("Cover", color = Color.DarkGray)
            }

            Spacer(Modifier.width(16.dp))

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = author,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray
                )

                Spacer(Modifier.height(8.dp))
                Text("☆☆☆☆☆", style = MaterialTheme.typography.titleMedium, color = Color.Gray)

                Spacer(Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AssistChip(onClick = { }, label = { Text("Fiction") })
                    AssistChip(onClick = { }, label = { Text("384 pages") })
                    AssistChip(onClick = { }, label = { Text("2018") })
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // STATUS ROW
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
        ) {
            StatusItemSimple(
                label = "To Read",
                isSelected = status == BookStatus.TO_READ,
                modifier = Modifier.weight(1f)
            ) { onStatusChange(BookStatus.TO_READ) }

            Divider(
                modifier = Modifier
                    .width(1.dp)
                    .height(24.dp)
                    .align(Alignment.CenterVertically),
                color = Color.LightGray
            )

            StatusItemSimple(
                label = "Reading",
                isSelected = status == BookStatus.READING,
                modifier = Modifier.weight(1f)
            ) { onStatusChange(BookStatus.READING) }

            Divider(
                modifier = Modifier
                    .width(1.dp)
                    .height(24.dp)
                    .align(Alignment.CenterVertically),
                color = Color.LightGray
            )

            StatusItemSimple(
                label = "Finished",
                isSelected = status == BookStatus.FINISHED,
                modifier = Modifier.weight(1f)
            ) { onStatusChange(BookStatus.FINISHED) }
        }
    }
}

@Composable
private fun StatusItemSimple(
    label: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val bg = if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
    val fg =
        if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface

    Box(
        modifier = modifier
            .clickable(onClick = onClick)
            .background(bg)
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = fg)
    }
}

@Composable
private fun AboutSectionSimple() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            "About this book",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "A mysterious and moving story of Kya, the \"Marsh Girl,\" who raises herself in the marshes of North Carolina.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            OutlinedButton(
                onClick = { /* TODO: add to list */ },
                modifier = Modifier.weight(1f)
            ) {
                Text("Add to List")
            }
            Spacer(Modifier.width(16.dp))
            Button(
                onClick = { /* TODO: remove */ },
                modifier = Modifier.weight(1f)
            ) {
                Text("Remove")
            }
        }
    }
}

@Composable
private fun ReviewSectionSimple(
    reviewText: String,
    onReviewChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text("Write your review:", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = reviewText,
            onValueChange = onReviewChange,
            placeholder = { Text("Your thoughts...") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = { /* TODO: save review */ },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Save Review") }
    }
}

@Composable
private fun NotesSectionSimple(
    notesText: String,
    onNotesChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Notes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = notesText,
            onValueChange = onNotesChange,
            placeholder = { Text("Your personal notes…") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )
    }
}
