package com.example.movieapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.movieapp.screens.HomeScreen
import com.example.movieapp.screens.SearchActors
import com.example.movieapp.screens.SearchOnline
import com.example.movieapp.screens.SearchScreen

// Main Activity for setting up the navigation host and navigating between screens
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Optional, used for edge-to-edge display on supported devices

        // Set content to the Compose UI
        setContent {
            // Create a NavController to manage navigation between screens
            val navController = rememberNavController()

            // Define the navigation host and routes for different screens
            NavHost(navController = navController, startDestination = "home") {
                // Home screen composable
                composable("home") {
                    HomeScreen(navController = navController)
                }
                // Search screen composable
                composable("search") {
                    SearchScreen(navController = navController)
                }
                // Search actors screen composable
                composable("actors") {
                    SearchActors(navController = navController)
                }
                // Search online movies screen composable
                composable("online") {
                    SearchOnline(navController = navController)
                }
            }
        }
    }
}
