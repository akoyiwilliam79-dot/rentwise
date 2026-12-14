package com.example.rentwise.presentation.properties

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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
import com.example.rentwise.domain.model.Property
import com.example.rentwise.ui.components.RentWiseScaffold

@Composable
fun ContactLandlordScreen(
    property: Property,
    landlordName: String = "Property Owner",
    landlordPhone: String = "+254 712 345 678",
    landlordEmail: String = "landlord@example.com",
    onBackClick: () -> Unit = {},
    onSendInquiry: (String, String) -> Unit = { _, _ -> }
) {
    var phone by remember { mutableStateOf("") }
    var message by remember {
        mutableStateOf(
            "Hello, I am interested in your ${property.title}. " +
                    "Is it still available?"
        )
    }

    var contactMethod by remember { mutableStateOf("Phone") }

    val blue = Color(0xFF2563EB)
    val navy = Color(0xFF142B4A)

    RentWiseScaffold(
        title = "Contact Landlord",
        selectedTab = "Home"
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(18.dp)
        ) {

            Text(
                text = "Get in Touch",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = navy
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Contact the property owner to make an inquiry.",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(22.dp))

            // Property information

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFEAF2FF)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "PROPERTY OF INTEREST",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = blue
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = property.title,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = navy
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "${property.location}, ${property.town}",
                        fontSize = 13.sp,
                        color = Color.DarkGray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "KSh ${property.rentAmount.toInt()} / month",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = blue
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Landlord information

            Text(
                text = "Landlord Information",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = navy
            )

            Spacer(modifier = Modifier.height(13.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(15.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = landlordName,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = navy
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    ContactInfoRow(
                        label = "Phone Number",
                        value = landlordPhone
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    ContactInfoRow(
                        label = "Email Address",
                        value = landlordEmail
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Contact method

            Text(
                text = "Preferred Contact Method",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = navy
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                listOf("Phone", "Email", "RentWise").forEach { method ->

                    FilterChip(
                        selected = contactMethod == method,
                        onClick = { contactMethod = method },
                        label = { Text(method) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Tenant phone number

            Text(
                text = "Your Phone Number",
                fontWeight = FontWeight.SemiBold,
                color = navy
            )

            Spacer(modifier = Modifier.height(7.dp))

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("+254 7XX XXX XXX")
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedBorderColor = blue
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            // Message

            Text(
                text = "Your Message",
                fontWeight = FontWeight.SemiBold,
                color = navy
            )

            Spacer(modifier = Modifier.height(7.dp))

            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp),
                placeholder = {
                    Text("Write your inquiry here...")
                },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedBorderColor = blue
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Send inquiry

            Button(
                onClick = {
                    if (phone.isNotBlank() && message.isNotBlank()) {
                        onSendInquiry(phone, message)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(53.dp),
                shape = RoundedCornerShape(13.dp)
            ) {
                Text(
                    text = "Send Inquiry",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onBackClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(13.dp)
            ) {
                Text("Go Back")
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun ContactInfoRow(
    label: String,
    value: String
) {
    Column {
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(3.dp))

        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF142B4A)
        )
    }
}