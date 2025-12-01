package com.rine044.rine16book.ui.screens

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rine044.rine16book.data.Book

// -----------------------------------------------------------
// Bottom Navigation Tabs
// -----------------------------------------------------------
enum class BottomTab {
    HOME, LIBRARY, DISCOVER, PROFILE
}

// -----------------------------------------------------------
// Main HomeScreen
// -----------------------------------------------------------
@Composable
fun HomeScreen(
    onBookSelected: (Int) -> Unit
) {
    val homeViewModel: HomeViewModel = viewModel()
    val books by homeViewModel.allBooks.collectAsState(initial = emptyList())
    var selectedTab by rememberSaveable { mutableStateOf(BottomTab.HOME) }

    Scaffold(
        bottomBar = {
            BottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { paddingValues ->

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = Color(0xFFF7F9FC)
        ) {
            when (selectedTab) {
                BottomTab.HOME -> HomeTabContent(books, onBookSelected)
                BottomTab.LIBRARY -> LibraryTabContent()
                BottomTab.DISCOVER -> DiscoverTabContent()
                BottomTab.PROFILE -> ProfileTabContent()
            }
        }
    }
}

// -----------------------------------------------------------
// HOME TAB CONTENT
// -----------------------------------------------------------
@Composable
private fun HomeTabContent(
    books: List<Book>,
    onBookSelected: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {

        Text(
            text = "Good Morning!",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold
            )
        )
        Text(
            text = "Ready to continue reading?",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Spacer(Modifier.height(16.dp))

        // Quick Stats
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard("12", "Books Read", Color(0xFFE9F0FF), Color(0xFF1663FF), Modifier.weight(1f))
            StatCard("3847", "Pages", Color(0xFFE8F9EF), Color(0xFF1B8A4B), Modifier.weight(1f))
            StatCard("7", "Day Streak", Color(0xFFF6EDFF), Color(0xFF7A3EF6), Modifier.weight(1f))
        }

        Spacer(Modifier.height(20.dp))

        // Header Row
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Currently Reading",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold
                )
            )
            Text(
                "See All",
                color = Color(0xFF1663FF),
                modifier = Modifier.clickable {}
            )
        }

        Spacer(Modifier.height(8.dp))

        // Book List
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(books) { book ->
                CurrentlyReadingCard(
                    book = book,
                    onClick = { onBookSelected(book.id) }  // pass ID (Int)
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Recently Finished",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold
            )
        )
    }
}

// -----------------------------------------------------------
// LIBRARY TAB — WebView to OpenLibrary.org
// -----------------------------------------------------------
@Composable
private fun LibraryTabContent() {
    val context = androidx.compose.ui.platform.LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 16.dp)
    ) {

        Text(
            "My Library",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Text(
            "Powered by OpenLibrary.org",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        AndroidView(
            factory = {
                WebView(context).apply {
                    settings.javaScriptEnabled = true
                    webViewClient = WebViewClient()
                    loadUrl("https://openlibrary.org/")
                }
            },
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        )
    }
}

// -----------------------------------------------------------
// DISCOVER TAB — Uses Gemini Website in WebView
// -----------------------------------------------------------
@Composable
private fun DiscoverTabContent() {
    val context = androidx.compose.ui.platform.LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 16.dp)
    ) {

        Text(
            "Discover with AI",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Text(
            "Powered by Google Gemini",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        AndroidView(
            factory = {
                WebView(context).apply {
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    webViewClient = WebViewClient()
                    loadUrl("https://gemini.google.com/")
                }
            },
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        )
    }
}

// -----------------------------------------------------------
// PROFILE TAB
// -----------------------------------------------------------
@Composable
private fun ProfileTabContent() {

    var dailyReminderEnabled by rememberSaveable { mutableStateOf(true) }
    var darkModeEnabled by rememberSaveable { mutableStateOf(false) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Avatar
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFF1663FF), RoundedCornerShape(40.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("E", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(12.dp))

        Text("Estherine Uwase", fontWeight = FontWeight.SemiBold, fontSize = 20.sp)
        Text("BookTracker member", color = Color.Gray)

        Spacer(Modifier.height(24.dp))

        // Stats row
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("12", "Books Read", Color(0xFFE9F0FF), Color(0xFF1663FF), Modifier.weight(1f))
            StatCard("3847", "Pages", Color(0xFFE8F9EF), Color(0xFF1B8A4B), Modifier.weight(1f))
        }

        Spacer(Modifier.height(24.dp))

        Text("Preferences", fontWeight = FontWeight.SemiBold)

        Spacer(Modifier.height(8.dp))

        // Daily Reminder Switch
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Daily reading reminder")
                Text("Get a gentle nudge to read every day.", color = Color.Gray)
            }
            Switch(checked = dailyReminderEnabled, onCheckedChange = { dailyReminderEnabled = it })
        }

        // Dark Mode Switch
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Dark mode")
                Text("Coming soon.", color = Color.Gray)
            }
            Switch(checked = darkModeEnabled, onCheckedChange = { darkModeEnabled = it })
        }
    }
}

// -----------------------------------------------------------
// SHARED CARDS
// -----------------------------------------------------------
@Composable
private fun StatCard(
    value: String,
    label: String,
    background: Color,
    valueColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(70.dp),
        colors = CardDefaults.cardColors(containerColor = background),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, color = valueColor, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
            Text(label, color = Color.DarkGray, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun CurrentlyReadingCard(
    book: Book,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(Modifier.padding(14.dp)) {

            val progress =
                if (book.totalPages > 0) {
                    book.pagesRead.toFloat() / book.totalPages.toFloat()
                } else 0f

            Row(verticalAlignment = Alignment.CenterVertically) {

                // Thumbnail
                Box(
                    modifier = Modifier
                        .size(width = 50.dp, height = 70.dp)
                        .background(Color(0xFFFFF3C4), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(book.title.take(1), fontWeight = FontWeight.Bold)
                }

                Spacer(Modifier.width(12.dp))

                Column(Modifier.weight(1f)) {
                    Text(book.title, fontWeight = FontWeight.SemiBold)
                    Text(book.author, color = Color.Gray)
                    Text("${book.pagesRead} / ${book.totalPages} pages", color = Color.DarkGray)
                }

                Text(
                    text = "${(progress * 100).toInt()}%",
                    color = Color(0xFF1663FF),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = progress.coerceIn(0f, 1f),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .background(Color(0xFFE0E0E0), RoundedCornerShape(50))
            )
        }
    }
}

// -----------------------------------------------------------
// BOTTOM NAVIGATION BAR
// -----------------------------------------------------------
@Composable
private fun BottomBar(
    selectedTab: BottomTab,
    onTabSelected: (BottomTab) -> Unit
) {
    NavigationBar(containerColor = Color.White) {

        NavigationBarItem(
            selected = selectedTab == BottomTab.HOME,
            onClick = { onTabSelected(BottomTab.HOME) },
            icon = { Icon(Icons.Filled.Home, "Home") },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = selectedTab == BottomTab.LIBRARY,
            onClick = { onTabSelected(BottomTab.LIBRARY) },
            icon = { Icon(Icons.Filled.Book, "Library") },
            label = { Text("Library") }
        )

        NavigationBarItem(
            selected = selectedTab == BottomTab.DISCOVER,
            onClick = { onTabSelected(BottomTab.DISCOVER) },
            icon = { Icon(Icons.Filled.Search, "Discover") },
            label = { Text("Discover") }
        )

        NavigationBarItem(
            selected = selectedTab == BottomTab.PROFILE,
            onClick = { onTabSelected(BottomTab.PROFILE) },
            icon = { Icon(Icons.Filled.Person, "Profile") },
            label = { Text("Profile") }
        )
    }
}
