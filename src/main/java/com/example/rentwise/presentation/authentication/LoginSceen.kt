
package com.example.rentwise.presentation.authentication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rentwise.data.auth.AuthRepository
import kotlinx.coroutines.launch

private val PrimaryBlue = Color(0xFF2563EB)
private val DarkNavy = Color(0xFF142B4A)
private val LightBlue = Color(0xFF60A5FA)

@Composable
fun LoginScreen(
    onLoginClick: () -> Unit,
    onForgotPasswordClick: () -> Unit,
    onRegisterClick: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    var isLoading by remember { mutableStateOf(false) }
    var authMessage by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        DarkNavy,
                        PrimaryBlue,
                        LightBlue
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(55.dp))

            // RentWise Branding

            Surface(
                shape = RoundedCornerShape(22.dp),
                color = Color.White.copy(alpha = 0.15f),
                modifier = Modifier.size(75.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Apartment,
                        contentDescription = "RentWise Logo",
                        tint = Color.White,
                        modifier = Modifier.size(42.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "RentWise",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = "Find Your Space. Manage Your Property.",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.85f)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Login Card

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(25.dp)
                ) {

                    Text(
                        text = "Welcome Back!",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavy
                    )

                    Spacer(modifier = Modifier.height(7.dp))

                    Text(
                        text = "Sign in to continue to your account.",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    Text(
                        text = "Email Address",
                        fontWeight = FontWeight.SemiBold,
                        color = DarkNavy,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = {
                            Text("Enter your email")
                        },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Email,
                                contentDescription = null,
                                tint = PrimaryBlue
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            unfocusedBorderColor = Color(0xFFE2E8F0)
                        )
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Password",
                        fontWeight = FontWeight.SemiBold,
                        color = DarkNavy,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = {
                            Text("Enter your password")
                        },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Lock,
                                contentDescription = null,
                                tint = PrimaryBlue
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    passwordVisible = !passwordVisible
                                }
                            ) {
                                Icon(
                                    imageVector = if (passwordVisible)
                                        Icons.Default.Visibility
                                    else
                                        Icons.Default.VisibilityOff,
                                    contentDescription = "Toggle password visibility"
                                )
                            }
                        },
                        visualTransformation = if (passwordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            unfocusedBorderColor = Color(0xFFE2E8F0)
                        )
                    )

                    TextButton(
                        onClick = onForgotPasswordClick,
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text(
                            "Forgot Password?",
                            color = PrimaryBlue,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                   // Sign In Button
                    Button(
                        onClick = {
                            if (email.isBlank() || password.isBlank()) {
                                authMessage = "Please enter your email and password."
                                isError = true
                            } else {
                                scope.launch {
                                    isLoading = true
                                    authMessage = ""

                                    try {
                                        val result = AuthRepository.loginUser(
                                            email = email.trim(),
                                            password = password
                                        )

                                        if (result.isSuccess) {
                                            isError = false
                                            authMessage = ""
                                            onLoginClick()
                                        } else {
                                            isError = true

                                            val errorMessage = result.exceptionOrNull()
                                                ?.message?.lowercase() ?: ""

                                            authMessage = when {
                                                errorMessage.contains("invalid login credentials") ->
                                                    "Incorrect email or password. Please check your details."

                                                errorMessage.contains("email not confirmed") ->
                                                    "Please verify your email address before logging in."

                                                errorMessage.contains("over_request_rate_limit") ||
                                                        errorMessage.contains("rate limit") ->
                                                    "Too many login attempts. Please wait a moment and try again."

                                                errorMessage.contains("network") ->
                                                    "Connection problem. Please check your internet connection."

                                                else ->
                                                    "We couldn't log you in. Please try again."
                                            }
                                        }
                                    } catch (e: Exception) {
                                        isError = true
                                        authMessage = "Something went wrong. Please try again."
                                    } finally {
                                        isLoading = false
                                    }
                                }
                            }
                        },
                        enabled = !isLoading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PrimaryBlue
                        )
                    ) {
                        Text(
                            text = if (isLoading) "Signing In..." else "Sign In",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Icon(
                            Icons.Default.ArrowForward,
                            contentDescription = null
                        )
                    }

                    // Login Feedback
                    if (authMessage.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(12.dp))

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = if (isError)
                                Color(0xFFFFF1F2)
                            else
                                Color(0xFFECFDF5)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (isError)
                                        Icons.Default.ErrorOutline
                                    else
                                        Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = if (isError)
                                        Color(0xFFDC2626)
                                    else
                                        Color(0xFF16A34A)
                                )

                                Spacer(modifier = Modifier.width(10.dp))

                                Text(
                                    text = authMessage,
                                    color = if (isError)
                                        Color(0xFFB91C1C)
                                    else
                                        Color(0xFF15803D),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }

                    // Divider
                    Spacer(modifier = Modifier.height(25.dp))

                    HorizontalDivider(
                        color = Color(0xFFE2E8F0)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Create Account Navigation
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "New to RentWise?",
                            color = Color.Gray,
                            fontSize = 13.sp
                        )

                        TextButton(
                            onClick = onRegisterClick
                        ) {
                            Text(
                                text = "Create Account",
                                color = PrimaryBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}