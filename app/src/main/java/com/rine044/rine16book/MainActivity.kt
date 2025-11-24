package com.rine044.rine16book

import androidx.lifecycle.viewmodel.compose.viewModel
import com.rine044.rine16book.ui.screens.HomeViewModel
import com.rine044.rine16book.ui.screens.HomeViewModelFactory
import com.rine044.rine16book.ui.screens.HomeScreen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.rine044.rine16book.ui.screens.WelcomeScreen
import com.rine044.rine16book.ui.screens.AuthScreen
import com.rine044.rine16book.ui.screens.AvailableBooksScreen
import com.rine044.rine16book.ui.screens.BookDetailsScreen
import com.rine044.rine16book.ui.screens.MyLibraryScreen

import com.rine044.rine16book.ui.theme.Rine16BookTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Rine16BookTheme {

                Surface(color = MaterialTheme.colorScheme.background) {

                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "welcome"
                    ) {

                        // ⭐ Welcome Screen
                        composable("welcome") {
                            WelcomeScreen(
                                onGetStarted = { navController.navigate("auth") },
                                onSignIn = { navController.navigate("auth") }
                            )
                        }

                        // ⭐ Auth (Login) Screen
                        composable("auth") {
                            AuthScreen(
                                onBack = { navController.popBackStack() },
                                onLoginSuccess = { navController.navigate("home") },
                                onSignUp = { navController.navigate("home") },
                                onGoogleSignIn = { /* TODO later */ }
                            )
                        }

                        // ⭐ Home Screen
                        composable("home") {
                            val homeViewModel: HomeViewModel = viewModel(
                                factory = HomeViewModelFactory(applicationContext)
                            )

                            HomeScreen(
                                viewModel = homeViewModel,
                                onBookSelected = { bookId ->
                                    navController.navigate("bookDetails/$bookId")
                                }
                            )
                        }




                        // ⭐ Available Books Screen
                        composable("availableBooks") {
                            AvailableBooksScreen(
                                onBookClick = { bookId ->
                                    navController.navigate("bookDetails/$bookId")
                                }
                            )
                        }

                        // ⭐ Book Details Screen
                        composable("bookDetails/{bookId}") { backStack ->
                            val bookId = backStack.arguments?.getString("bookId") ?: ""
                            BookDetailsScreen(
                                bookId = bookId,
                                onBack = { navController.popBackStack() }
                            )
                        }


                        // ⭐ My Library Screen
                        composable("myLibrary") {
                            MyLibraryScreen()
                        }

                        // ⭐ Placeholder for My Reviews
                        composable("myReviews") {
                            Text("My Reviews Screen (coming soon)")
                        }
                    }
                }
            }
        }
    }
}
