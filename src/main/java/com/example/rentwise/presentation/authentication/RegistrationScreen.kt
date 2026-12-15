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
private val RegisterBlue = Color(0xFF2563EB)
private val RegisterNavy = Color(0xFF142B4A)
private val RegisterLightBlue = Color(0xFF60A5FA)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    onRegisterClick: () -> Unit,
    onLoginClick: () -> Unit
) {

    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var university by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var accountType by remember { mutableStateOf("General Tenant") }
    var expanded by remember { mutableStateOf(false) }

    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    val accountTypes = listOf(
        "Student",
        "General Tenant",
        "Landlord"
    )

    val isStudent = accountType == "Student"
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
                        RegisterNavy,
                        RegisterBlue,
                        RegisterLightBlue
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(40.dp))

            // RentWise Branding

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.White.copy(alpha = 0.15f),
                modifier = Modifier.size(65.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Apartment,
                        contentDescription = "RentWise Logo",
                        tint = Color.White,
                        modifier = Modifier.size(38.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "RentWise",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = "Find Your Space. Manage Your Property.",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.85f)
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Registration Card

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(22.dp)
                ) {

                    Text(
                        text = "Create Account",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = RegisterNavy
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Join RentWise and get started.",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    // Account Type

                    Text(
                        text = "Account Type",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = RegisterNavy
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = {
                            expanded = !expanded
                        }
                    ) {

                        OutlinedTextField(
                            value = accountType,
                            onValueChange = {},
                            readOnly = true,
                            leadingIcon = {
                                Icon(
                                    Icons.Default.Person,
                                    contentDescription = null,
                                    tint = RegisterBlue
                                )
                            },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(
                                    expanded = expanded
                                )
                            },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(13.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = RegisterBlue,
                                unfocusedBorderColor = Color(0xFF070809)
                            )
                        )

                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = {
                                expanded = false
                            }
                        ) {

                            accountTypes.forEach { type ->

                                DropdownMenuItem(
                                    text = { Text(type) },
                                    onClick = {
                                        accountType = type
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(23.dp))

                    Text(
                        text = "Personal Information",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = RegisterNavy
                    )

                    Spacer(modifier = Modifier.height(13.dp))

                    // Full Name

                    RegisterInput(
                        value = fullName,
                        onValueChange = { fullName = it },
                        label = "Full Name",
                        icon = Icons.Default.Person
                    )

                    Spacer(modifier = Modifier.height(13.dp))

                    // Email

                    RegisterInput(
                        value = email,
                        onValueChange = { email = it },
                        label = "Email Address",
                        icon = Icons.Default.Email
                    )

                    Spacer(modifier = Modifier.height(13.dp))

                    // Phone

                    RegisterInput(
                        value = phone,
                        onValueChange = { phone = it },
                        label = "Phone Number",
                        icon = Icons.Default.Phone
                    )

                    // University - Students Only

                    if (isStudent) {

                        Spacer(modifier = Modifier.height(13.dp))

                        RegisterInput(
                            value = university,
                            onValueChange = { university = it },
                            label = "University / College",
                            icon = Icons.Default.School
                        )
                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    Text(
                        text = "Security Information",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = RegisterNavy
                    )

                    Spacer(modifier = Modifier.height(13.dp))

                    // Password

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Lock,
                                contentDescription = null,
                                tint = RegisterBlue
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    passwordVisible = !passwordVisible
                                }
                            ) {
                                Icon(
                                    if (passwordVisible)
                                        Icons.Default.Visibility
                                    else
                                        Icons.Default.VisibilityOff,
                                    contentDescription = "Toggle password"
                                )
                            }
                        },
                        visualTransformation = if (passwordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(13.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = RegisterBlue,
                            unfocusedBorderColor = Color(0xFFE2E8F0)
                        )
                    )

                    Spacer(modifier = Modifier.height(13.dp))

                    // Confirm Password

                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        label = { Text("Confirm Password") },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Lock,
                                contentDescription = null,
                                tint = RegisterBlue
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    confirmPasswordVisible =
                                        !confirmPasswordVisible
                                }
                            ) {
                                Icon(
                                    if (confirmPasswordVisible)
                                        Icons.Default.Visibility
                                    else
                                        Icons.Default.VisibilityOff,
                                    contentDescription = "Toggle password"
                                )
                            }
                        },
                        visualTransformation = if (confirmPasswordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(13.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = RegisterBlue,
                            unfocusedBorderColor = Color(0xFFE2E8F0)
                        )
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    // Create Account Button

                    Button(
                        onClick = {
                            if (
                                fullName.isBlank() ||
                                email.isBlank() ||
                                phone.isBlank() ||
                                password.isBlank()
                            ) {
                                authMessage = "Please fill in all required fields."
                                isError = true

                            } else if (!email.contains("@")) {
                                authMessage = "Please enter a valid email address."
                                isError = true

                            } else if (password.length < 6) {
                                authMessage = "Password must contain at least 6 characters."
                                isError = true

                            } else if (password != confirmPassword) {
                                authMessage = "Passwords do not match."
                                isError = true

                            } else if (isStudent && university.isBlank()) {
                                authMessage = "Please enter your university."
                                isError = true

                            } else {
                                scope.launch {
                                    isLoading = true
                                    authMessage = ""

                                    try {
                                        val result = AuthRepository.registerUser(
                                            fullName = fullName.trim(),
                                            email = email.trim(),
                                            phone = phone.trim(),
                                            password = password,
                                            accountType = accountType,
                                            university = university.trim()
                                        )

                                        if (result.isSuccess) {
                                            isError = false
                                            authMessage = "Account created! Please log in."
                                            onLoginClick()

                                        } else {
                                            isError = true

                                            val errorMessage = result.exceptionOrNull()
                                                ?.message?.lowercase() ?: ""

                                            authMessage = when {
                                                errorMessage.contains("over_email_send_rate_limit") ->
                                                    "Too many registration attempts. Please wait a little while before trying again."

                                                errorMessage.contains("already registered") ||
                                                        errorMessage.contains("already exists") ->
                                                    "This email already has an account. Please log in instead."

                                                errorMessage.contains("invalid email") ->
                                                    "Please enter a valid email address."

                                                errorMessage.contains("password") ->
                                                    "Please check your password and try again."

                                                else ->
                                                    "We couldn't create your account. Please try again."
                                            }
                                        }


                                    } catch (e: Exception) {
                                        isError = true
                                        authMessage = e.message
                                            ?: "Something went wrong. Please try again."
                                    } finally {
                                        isLoading = false
                                    }
                                }
                            }
                        },
                        enabled = !isLoading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RegisterBlue
                        )
                    ) {
                        Text(
                            text = if (isLoading) "Creating Account..." else "Create Account",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.width(10.dp))

                        Icon(
                            Icons.Default.ArrowForward,
                            contentDescription = null
                        )
                    }

                    // Registration feedback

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


                    Spacer(modifier = Modifier.height(20.dp))

                    HorizontalDivider(
                        color = Color(0xFFE2E8F0)
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = "Already have an account?",
                            color = Color.Gray,
                            fontSize = 13.sp
                        )

                        TextButton(
                            onClick = onLoginClick
                        ) {

                            Text(
                                text = "Login",
                                color = RegisterBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(25.dp))
        }
    }
}


// Reusable Registration Input

@Composable
private fun RegisterInput(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = RegisterBlue
            )
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(13.dp),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = RegisterBlue,
            unfocusedBorderColor = Color(0xFFE2E8F0)
        )
    )
}
