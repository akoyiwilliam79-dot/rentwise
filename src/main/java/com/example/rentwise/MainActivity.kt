package com.example.rentwise

import androidx.compose.runtime.LaunchedEffect
import android.util.Log
import com.example.rentwise.data.remote.SupabaseConnectionTest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.rentwise.presentation.authentication.WelcomeScreen
import com.example.rentwise.presentation.authentication.RegisterScreen
import com.example.rentwise.presentation.authentication.LoginScreen
import com.example.rentwise.presentation.properties.PropertyListingsScreen
import com.example.rentwise.presentation.properties.SavedPropertiesScreen
import com.example.rentwise.presentation.messages.MessagesScreen
import com.example.rentwise.presentation.profile.ProfileScreen
import com.example.rentwise.ui.theme.RentWiseTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RentWiseTheme {

                var currentScreen by remember {
                    mutableStateOf("welcome")
                }
                LaunchedEffect(Unit) {
                    val connected = SupabaseConnectionTest.testConnection()

                    if (connected) {
                        Log.d("RENTWISE_SUPABASE", "RentWise connected to Supabase!")
                    } else {
                        Log.e("RENTWISE_SUPABASE", "RentWise could not connect to Supabase!")
                    }
                }

                // Handle Android back button
                BackHandler(
                    enabled = currentScreen != "welcome"
                ) {
                    currentScreen = when (currentScreen) {
                        "register" -> "welcome"
                        "login" -> "register"
                        "home", "saved", "messages", "profile" -> "home"
                        else -> "welcome"
                    }
                }

                when (currentScreen) {

                    // WELCOME SCREEN
                    "welcome" -> {
                        WelcomeScreen(
                            onFindHomeClick = {
                                currentScreen = "register"
                            },
                            onListPropertyClick = {
                                currentScreen = "register"
                            }
                        )
                    }

                    // REGISTRATION SCREEN
                    "register" -> {
                        RegisterScreen(
                            onRegisterClick = {
                                currentScreen = "home"
                            },
                            onLoginClick = {
                                currentScreen = "login"
                            }
                        )
                    }

                    // LOGIN SCREEN
                    "login" -> {
                        LoginScreen(
                            onLoginClick = {
                                currentScreen = "home"
                            },
                            onForgotPasswordClick = {
                                // Forgot password will be implemented later
                            },
                            onRegisterClick = {
                                currentScreen = "register"
                            }
                        )
                    }

                    // HOME SCREEN
                    "home" -> {
                        PropertyListingsScreen(
                            onTabSelected = { tab ->
                                currentScreen = tab.lowercase()
                            }
                        )
                    }

                    // SAVED PROPERTIES
                    "saved" -> {
                        SavedPropertiesScreen(
                            onTabSelected = { tab ->
                                currentScreen = tab.lowercase()
                            }
                        )
                    }

                    // MESSAGES
                    "messages" -> {
                        MessagesScreen(
                            onTabSelected = { tab ->
                                currentScreen = tab.lowercase()
                            }
                        )
                    }

                    // PROFILE
                    "profile" -> {
                        ProfileScreen(
                            onTabSelected = { tab ->
                                currentScreen = tab.lowercase()
                            },
                            onLogout = {
                                currentScreen = "welcome"
                            }
                        )
                    }
                }
            }
        }
    }
}