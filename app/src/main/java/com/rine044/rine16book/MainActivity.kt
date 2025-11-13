package com.rine044.rine16book

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rine044.rine16book.ui.theme.Rine16BookTheme
import com.rine044.rine16book.ui.screens.AuthScreen
import com.rine044.rine16book.ui.screens.AvailableBooksScreen
import com.rine044.rine16book.ui.screens.BookDetailsScreen
import com.rine044.rine16book.ui.screens.HomeScreen
import com.rine044.rine16book.ui.screens.MyLibraryScreen
import com.rine044.rine16book.ui.screens.WelcomeScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Rine16BookTheme {
                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "welcome"
                    ) {

                        // 1. Welcome
                        composable("welcome") {
                            WelcomeScreen(
                                onGetStarted = { navController.navigate("auth") },
                                onContinueAsGuest = { navController.navigate("home") }
                            )
                        }

                        // 2. Login / Auth
                        composable("auth") {
                            AuthScreen(
                                onLoginSuccess = { navController.navigate("home") }
                            )
                        }

                        // 3. Home
                        composable("home") {
                            HomeScreen(
                                onAvailableBooks = { navController.navigate("availableBooks") },
                                onMyLibrary = { navController.navigate("myLibrary") },
                                onMyReviews = { navController.navigate("myReviews") }
                            )
                        }

                        // 4. Available books
                        composable("availableBooks") {
                            AvailableBooksScreen(
                                onBookClick = { bookId ->
                                    navController.navigate("bookDetails/$bookId")
                                }
                            )
                        }

                        // 5. Book details + review
                        composable("bookDetails/{bookId}") { backStackEntry ->
                            val bookId = backStackEntry.arguments?.getString("bookId") ?: ""
                            BookDetailsScreen(bookId = bookId)
                        }

                        // 6. My library
                        composable("myLibrary") {
                            MyLibraryScreen()
                        }

                        // 7. My reviews (placeholder for now)
                        composable("myReviews") {
                            Text(text = "My Reviews screen (coming soon)")
                        }
                    }
                }
            }
        }
    }
}
