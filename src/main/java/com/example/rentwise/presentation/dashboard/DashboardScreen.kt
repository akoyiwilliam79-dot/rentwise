package com.example.rentwise.presentation.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF142B4A)
private val Background = Color(0xFFF5F7FB)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {

    Scaffold(
        containerColor = Background,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "RENTWISE",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2563EB)
                        )

                        Text(
                            text = "Rental Management",
                            fontSize = 11.sp,
                            color = Color.Gray
                        )
                    }
                },

                actions = {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = Navy
                        )
                    }

                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Profile",
                            tint = Navy
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },

        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Properties") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.People, null) },
                    label = { Text("Tenants") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Payments, null) },
                    label = { Text("Payments") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.MoreHoriz, null) },
                    label = { Text("More") }
                )
            }
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            item {
                Column {
                    Text(
                        text = "RENTWISE",
                        color = Color(0xFF2563EB),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Good evening, Landlord 👋",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )

                    Text(
                        text = "Here's your rental overview.",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }
            }

            item {
                Text(
                    text = "Property Overview",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryCard(
                        title = "Properties",
                        value = "05",
                        subtitle = "Registered",
                        modifier = Modifier.weight(1f)
                    )

                    SummaryCard(
                        title = "Total Units",
                        value = "48",
                        subtitle = "All units",
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryCard(
                        title = "Occupied",
                        value = "40",
                        subtitle = "83% occupancy",
                        modifier = Modifier.weight(1f),
                        accentColor = Color(0xFF16A34A)
                    )

                    SummaryCard(
                        title = "Vacant",
                        value = "08",
                        subtitle = "Available units",
                        modifier = Modifier.weight(1f),
                        accentColor = Color(0xFFEA580C)
                    )
                }
            }

            item {
                Text(
                    text = "Financial Overview",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )

                Spacer(modifier = Modifier.height(12.dp))

                FinancialCard(
                    title = "Expected Monthly Rent",
                    amount = "KSh 384,000",
                    description = "Total expected collection",
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FinancialCard(
                        title = "Collected",
                        amount = "KSh 280K",
                        description = "73% collected",
                        backgroundColor = Color(0xFF15803D),
                        modifier = Modifier.weight(1f)
                    )

                    FinancialCard(
                        title = "Outstanding",
                        amount = "KSh 104K",
                        description = "Still unpaid",
                        backgroundColor = Color(0xFFB45309),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                Text(
                    text = "Quick Actions",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickAction(
                        title = "Add Property",
                        modifier = Modifier.weight(1f)
                    )

                    QuickAction(
                        title = "Add Tenant",
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickAction(
                        title = "Record Payment",
                        modifier = Modifier.weight(1f)
                    )

                    QuickAction(
                        title = "View Reports",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                Text(
                    text = "Recent Transactions",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )

                Spacer(modifier = Modifier.height(10.dp))

                TransactionItem(
                    tenant = "John Kamau",
                    property = "Sunshine Apartments - A01",
                    amount = "KSh 8,000",
                    status = "Paid"
                )

                TransactionItem(
                    tenant = "Mary Wanjiku",
                    property = "Green Homes - B04",
                    amount = "KSh 12,000",
                    status = "Pending"
                )

                TransactionItem(
                    tenant = "Peter Mwangi",
                    property = "Sunshine Apartments - A03",
                    amount = "KSh 10,000",
                    status = "Paid"
                )
            }
        }
    }
}

@Composable
fun QuickAction(
    title: String,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = {},
        modifier = modifier.height(65.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = title,
            fontSize = 12.sp
        )
    }
}

@Composable
fun TransactionItem(
    tenant: String,
    property: String,
    amount: String,
    status: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = tenant,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )

                Text(
                    text = property,
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }

            Column {
                Text(
                    text = amount,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )

                Text(
                    text = status,
                    fontSize = 11.sp,
                    color = if (status == "Paid")
                        Color(0xFF16A34A)
                    else
                        Color(0xFFEA580C)
                )
            }
        }
    }
}