package com.example.rentwise

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.rentwise.data.remote.SupabaseClient
import com.example.rentwise.data.remote.SupabaseConnectionTest
import com.example.rentwise.presentation.authentication.WelcomeScreen
import com.example.rentwise.presentation.authentication.RegisterScreen
import com.example.rentwise.presentation.authentication.LoginScreen
import com.example.rentwise.presentation.properties.PropertyListingsScreen
import com.example.rentwise.presentation.properties.SavedPropertiesScreen
import com.example.rentwise.presentation.messages.MessagesScreen
import com.example.rentwise.presentation.profile.ProfileScreen
import com.example.rentwise.ui.theme.RentWiseTheme
import io.github.jan.supabase.auth.handleDeeplinks

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Process Supabase email verification links
        SupabaseClient.client.handleDeeplinks(intent)

        val openedFromVerification =
            intent?.data?.scheme == "com.example.rentwise" &&
                    intent?.data?.host == "login-callback"

        setContent {
            RentWiseTheme {

                var currentScreen by remember {
                    mutableStateOf(
                        if (openedFromVerification) "login" else "welcome"
                    )
                }

                LaunchedEffect(Unit) {
                    val connected =
                        SupabaseConnectionTest.testConnection()

                    if (connected) {
                        Log.d(
                            "RENTWISE_SUPABASE",
                            "RentWise connected to Supabase!"
                        )
                    } else {
                        Log.e(
                            "RENTWISE_SUPABASE",
                            "RentWise could not connect to Supabase!"
                        )
                    }
                }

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

                    "home" -> {
                        PropertyListingsScreen(
                            onTabSelected = { tab ->
                                currentScreen = tab.lowercase()
                            }
                        )
                    }

                    "saved" -> {
                        SavedPropertiesScreen(
                            onTabSelected = { tab ->
                                currentScreen = tab.lowercase()
                            }
                        )
                    }

                    "messages" -> {
                        MessagesScreen(
                            onTabSelected = { tab ->
                                currentScreen = tab.lowercase()
                            }
                        )
                    }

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