@file:OptIn(ExperimentalMaterial3Api::class)

package com.alfi.simple_registration_page

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alfi.simple_registration_page.ui.theme.SimpleregistrationpageTheme
import com.alfi.simple_registration_page.views.DetailScreen
import com.alfi.simple_registration_page.views.LoginScreen
import com.alfi.simple_registration_page.views.RegistrationScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleregistrationpageTheme {
                val navController = rememberNavController()

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavHost(navController, startDestination = "login") {
                        composable("login") { LoginScreen(navController) }

                        composable("register") { RegistrationScreen(navController) }

                        composable("detail/{nim}/{nama}/{email}") { backStackEntry ->
                            val nim = backStackEntry.arguments?.getString("nim") ?: ""
                            val nama = backStackEntry.arguments?.getString("nama") ?: ""
                            val email = backStackEntry.arguments?.getString("email") ?: ""
                            DetailScreen(nim, nama, email, navController)
                        }
                    }
                }
            }
        }
    }
}
