package com.rine044.rine16book

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rine044.rine16book.ui.screens.AuthScreen
import com.rine044.rine16book.ui.screens.BookDetailsScreen
import com.rine044.rine16book.ui.screens.HomeScreen
import com.rine044.rine16book.ui.screens.WelcomeScreen
import com.rine044.rine16book.ui.theme.Rine16BookTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        com.rine044.rine16book.data.BookDatabase.getInstance(applicationContext)

        setContent {
            Rine16BookTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BookTrackerNav()
                }
            }
        }
    }
}

@Composable
fun BookTrackerNav() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {
        composable("welcome") {
            WelcomeScreen(
                onGetStarted = { navController.navigate("auth") },
                onSignIn = { navController.navigate("auth") }
            )
        }

        composable("auth") {
            AuthScreen(
                onLoginSuccess = { navController.navigate("home") },
                onBack = { navController.popBackStack() }
            )
        }

        composable("home") {
            HomeScreen(
                onBookSelected = { bookId ->
                    navController.navigate("bookDetails/$bookId")   // ✅ use ID
                }
            )
        }


        composable(
            route = "bookDetails/{bookId}",
            arguments = listOf(
                navArgument("bookId") { type = NavType.IntType }   // ✅ Int
            )
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getInt("bookId") ?: -1

            BookDetailsScreen(
                bookId = bookId,
                onBack = { navController.popBackStack() }
            )
        }

    }
}
