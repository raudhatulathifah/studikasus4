package com.example.mycv.ui.theme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mycv.screen.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val userViewModel: UserViewModel = viewModel()

            NavHost(navController = navController, startDestination = "login") {
                composable("login") { LoginScreen(navController, userViewModel) }
                composable("daftar") { DaftarScreen(navController, userViewModel) }
                composable("detail") { DetailScreen(navController, userViewModel) }
            }
        }
    }
}
