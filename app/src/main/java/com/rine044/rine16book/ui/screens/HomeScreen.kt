package com.rine044.rine16book.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rine044.rine16book.ui.theme.Rine16BookTheme

// ---------- Data models ----------
data class Book(
    val title: String,
    val author: String,
    val pagesRead: Int,
    val totalPages: Int
)

data class NavItem(val label: String, val icon: ImageVector, val route: String)

// ---------- Main Home screen ----------
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onBookSelected: (String) -> Unit = {}
) {
    val currentlyReading by viewModel.currentlyReading.collectAsState()
    val recentlyFinished by viewModel.recentlyFinished.collectAsState()

    val navItems = listOf(
        NavItem("Home", Icons.Default.Home, "home"),
        NavItem("Library", Icons.Default.LibraryBooks, "library"),
        NavItem("Discover", Icons.Default.Search, "discover"),
        NavItem("Profile", Icons.Default.Person, "profile"),
    )

    Scaffold(
        bottomBar = { AppBottomNavigation(navItems) }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp)
        ) {
            item { GreetingSection() }
            item { Spacer(Modifier.height(24.dp)) }
            item { ReadingStatistics() }
            item { Spacer(Modifier.height(24.dp)) }

            item {
                CurrentlyReadingSection(
                    books = currentlyReading,
                    onBookSelected = { book -> onBookSelected(book.title) }
                )
            }

            item { Spacer(Modifier.height(24.dp)) }
            item { RecommendedForYouSection() }
            item { Spacer(Modifier.height(24.dp)) }

            item {
                RecentlyFinishedSection(
                    books = recentlyFinished,
                    onBookSelected = { book -> onBookSelected(book.title) }
                )
            }
        }
    }
}

// ---------- Sections ----------
@Composable
fun GreetingSection() {
    Text(
        text = "Welcome Back!",
        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
    )
}

@Composable
fun ReadingStatistics() {
    Column {
        Text("Your Activity", style = MaterialTheme.typography.titleMedium, color = Color.Gray)
        Spacer(Modifier.height(8.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                StatItem("12", "Books Read")
                StatItem("3847", "Total Pages")
                StatItem("7", "Day Streak")
            }
        }
    }
}

@Composable
fun RowScope.StatItem(value: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.weight(1f)
    ) {
        Text(
            value,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.primary
        )
        Text(label, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
    }
}

@Composable
fun CurrentlyReadingSection(
    books: List<Book>,
    onBookSelected: (Book) -> Unit
) {
    Column {
        Text("Currently Reading", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))
        books.forEach { book ->
            BookCard(
                book = book,
                onClick = { onBookSelected(book) }
            )
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun BookCard(
    book: Book,
    onClick: () -> Unit
) {
    val progress =
        if (book.totalPages > 0)
            (book.pagesRead.toFloat() / book.totalPages.toFloat()).coerceIn(0f, 1f)
        else 0f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {

            Box(
                modifier = Modifier
                    .size(80.dp, 120.dp)
                    .background(Color.LightGray, shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Image, contentDescription = "Book cover")
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    book.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(book.author, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                Spacer(Modifier.height(8.dp))

                if (book.totalPages > 0) {
                    LinearProgressIndicator(
                        progress = progress,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .background(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                RoundedCornerShape(4.dp)
                            ),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "${(progress * 100).toInt()}% complete (${book.pagesRead}/${book.totalPages} pages)",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}

@Composable
fun RecommendedForYouSection() {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Recommended For You", style = MaterialTheme.typography.titleMedium)
            TextButton(onClick = { /* TODO */ }) {
                Text("See All")
            }
        }
        Spacer(Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Transparent)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(Color(0xFF673AB7), Color(0xFF4A148C))
                        )
                    )
                    .padding(16.dp)
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.AutoMirrored.Filled.TrendingUp,
                            contentDescription = "Trending",
                            tint = Color.White
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Trending in Fiction",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Where the Crawdads Sing",
                        color = Color.White,
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        "Based on your interest in fiction and nature writing",
                        color = Color.White.copy(alpha = 0.8f),
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(Modifier.height(16.dp))
                    Button(
                        onClick = { /* TODO */ },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("View Details", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}

@Composable
fun RecentlyFinishedSection(
    books: List<Book>,
    onBookSelected: (Book) -> Unit
) {
    Column {
        Text("Recently Finished", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            books.take(4).forEach { book ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp)
                        .clickable { onBookSelected(book) }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .background(Color.LightGray, shape = RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Image, contentDescription = null, modifier = Modifier.size(40.dp))
                    }
                    Spacer(Modifier.height(4.dp))
                    Text(book.title, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                    Text(book.author, style = MaterialTheme.typography.bodySmall, color = Color.Gray, maxLines = 1)
                }
            }
        }
    }
}

@Composable
fun AppBottomNavigation(items: List<NavItem>) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = contentColorFor(MaterialTheme.colorScheme.surface)
    ) {
        items.forEachIndexed { index, item ->
            val selected = index == 0
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = selected,
                onClick = { /* TODO: handle nav later */ }
            )
        }
    }
}

// ---------- Preview (for design only) ----------
@Preview(showBackground = true)
@Composable
fun PreviewHomeScreen_NoVM() {
    Rine16BookTheme {
        // Just show a bit of the UI without ViewModel
        GreetingSection()
    }
}

