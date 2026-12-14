package com.example.rentwise.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val PrimaryBlue = Color(0xFF2563EB)
private val DarkNavy = Color(0xFF142B4A)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RentWiseScaffold(
    title: String,
    selectedTab: String = "Home",
    onTabSelected: (String) -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {

    Scaffold(

        topBar = {
            CenterAlignedTopAppBar(

                title = {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavy,
                        fontSize = 21.sp
                    )
                },

                navigationIcon = {
                    Text(
                        text = "R",
                        color = PrimaryBlue,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 25.sp
                    )
                },

                actions = {
                    TextButton(
                        onClick = {}
                    ) {
                        Text(
                            text = "Notifications",
                            color = DarkNavy
                        )
                    }
                },

                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                )
            )
        },

        bottomBar = {

            NavigationBar(
                containerColor = Color.White
            ) {

                val tabs = listOf(
                    "Home",
                    "Saved",
                    "Messages",
                    "Profile"
                )

                tabs.forEach { tab ->

                    NavigationBarItem(

                        selected = selectedTab == tab,

                        onClick = {
                            onTabSelected(tab)
                        },

                        icon = {
                            Text(
                                text = when (tab) {
                                    "Home" -> "⌂"
                                    "Saved" -> "♡"
                                    "Messages" -> "✉"
                                    else -> "●"
                                },
                                fontSize = 20.sp
                            )
                        },

                        label = {
                            Text(tab)
                        },

                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PrimaryBlue,
                            selectedTextColor = PrimaryBlue,
                            indicatorColor = Color(0xFFE5EDFF),
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray
                        )
                    )
                }
            }
        },

        containerColor = Color(0xFFF5F7FB)

    ) { innerPadding ->

        content(innerPadding)
    }
}