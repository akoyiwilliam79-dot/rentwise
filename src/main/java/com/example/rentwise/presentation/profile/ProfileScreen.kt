package com.example.rentwise.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rentwise.ui.components.RentWiseScaffold

private val PrimaryBlue = Color(0xFF2563EB)
private val DarkNavy = Color(0xFF142B4A)

@Composable
fun ProfileScreen(
    onLogout: () -> Unit = {},
    onTabSelected: (String) -> Unit = {}
) {
    var showLogoutDialog by remember { mutableStateOf(false) }

    var notificationsEnabled by remember { mutableStateOf(true) }
    var darkModeEnabled by remember { mutableStateOf(false) }

    RentWiseScaffold(
        title = "My Profile",
        selectedTab = "Profile",
        onTabSelected = { tab ->
            onTabSelected(tab)
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            // PROFILE HEADER

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(82.dp)
                        .background(
                            Color(0xFFE5EDFF),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "W",
                        color = PrimaryBlue,
                        fontSize = 34.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "William Akoyi",
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavy
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Student Tenant",
                        fontSize = 14.sp,
                        color = PrimaryBlue
                    )

                    Text(
                        text = "william@example.com",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // PERSONAL INFORMATION

            ProfileSectionTitle("Personal Information")

            ProfileMenuItem(
                icon = "👤",
                title = "Edit Personal Details",
                subtitle = "Name, phone number and email"
            )

            ProfileMenuItem(
                icon = "🎓",
                title = "University Information",
                subtitle = "Egerton University"
            )

            ProfileMenuItem(
                icon = "📍",
                title = "Preferred Location",
                subtitle = "Njoro, Nakuru County"
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ACCOUNT SETTINGS

            ProfileSectionTitle("Account Settings")

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Notifications",
                        fontWeight = FontWeight.SemiBold,
                        color = DarkNavy
                    )
                    Text(
                        text = "Receive messages and property updates",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }

                Switch(
                    checked = notificationsEnabled,
                    onCheckedChange = {
                        notificationsEnabled = it
                    }
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Dark Mode",
                        fontWeight = FontWeight.SemiBold,
                        color = DarkNavy
                    )
                    Text(
                        text = "Change the app appearance",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }

                Switch(
                    checked = darkModeEnabled,
                    onCheckedChange = {
                        darkModeEnabled = it
                    }
                )
            }

            ProfileMenuItem(
                icon = "🔒",
                title = "Privacy and Security",
                subtitle = "Password and account protection"
            )

            Spacer(modifier = Modifier.height(20.dp))

            // SUPPORT

            ProfileSectionTitle("Support")

            ProfileMenuItem(
                icon = "❓",
                title = "Help Centre",
                subtitle = "Frequently asked questions"
            )

            ProfileMenuItem(
                icon = "☎",
                title = "Contact Support",
                subtitle = "Get assistance from RentWise"
            )

            ProfileMenuItem(
                icon = "ℹ",
                title = "About RentWise",
                subtitle = "Find Your Space. Manage Your Property."
            )

            Spacer(modifier = Modifier.height(24.dp))

            // LOGOUT

            OutlinedButton(
                onClick = { showLogoutDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFFDC2626)
                )
            ) {
                Text(
                    text = "Log Out",
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "RentWise v1.0.0",
                modifier = Modifier.fillMaxWidth(),
                color = Color.Gray,
                fontSize = 12.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }

    // LOGOUT CONFIRMATION

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = {
                showLogoutDialog = false
            },
            title = {
                Text("Log Out?")
            },
            text = {
                Text("Are you sure you want to log out of RentWise?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    }
                ) {
                    Text(
                        "Log Out",
                        color = Color(0xFFDC2626)
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun ProfileSectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 17.sp,
        fontWeight = FontWeight.Bold,
        color = DarkNavy,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
private fun ProfileMenuItem(
    icon: String,
    title: String,
    subtitle: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(42.dp)
                .background(
                    Color(0xFFEFF4FF),
                    RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = icon,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                fontWeight = FontWeight.SemiBold,
                color = DarkNavy,
                fontSize = 14.sp
            )

            Text(
                text = subtitle,
                color = Color.Gray,
                fontSize = 12.sp
            )
        }

        Text(
            text = "›",
            fontSize = 25.sp,
            color = Color.Gray
        )
    }
}