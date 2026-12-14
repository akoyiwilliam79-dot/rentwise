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
import com.example.rentwise.ui.components.RentWiseScaffold

data class PropertyFilters(
    val county: String = "Any County",
    val town: String = "Any Town",
    val propertyType: String = "Any Type",
    val minRent: String = "",
    val maxRent: String = "",
    val bedrooms: String = "Any",
    val availableOnly: Boolean = true
)

@Composable
fun PropertySearchScreen(
    onBackClick: () -> Unit,
    onApplyFilters: (PropertyFilters) -> Unit
) {
    var county by remember { mutableStateOf("Any County") }
    var town by remember { mutableStateOf("Any Town") }
    var propertyType by remember { mutableStateOf("Any Type") }
    var minRent by remember { mutableStateOf("") }
    var maxRent by remember { mutableStateOf("") }
    var bedrooms by remember { mutableStateOf("Any") }
    var availableOnly by remember { mutableStateOf(true) }

    val primaryBlue = MaterialTheme.colorScheme.primary

    RentWiseScaffold(
        title = "Search Properties",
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
                text = "Find Your Perfect Home",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF142B4A)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Set your preferences to find suitable accommodation.",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(25.dp))

            FilterSectionTitle("Location")

            FilterDropdown(
                label = "County",
                selectedValue = county,
                options = listOf(
                    "Any County",
                    "Nakuru",
                    "Nairobi",
                    "Kiambu",
                    "Uasin Gishu",
                    "Kisumu",
                    "Mombasa"
                ),
                onValueChange = { county = it }
            )

            Spacer(modifier = Modifier.height(14.dp))

            FilterDropdown(
                label = "Town",
                selectedValue = town,
                options = listOf(
                    "Any Town",
                    "Njoro",
                    "Nakuru",
                    "Naivasha",
                    "Eldoret",
                    "Nairobi",
                    "Kisumu"
                ),
                onValueChange = { town = it }
            )

            Spacer(modifier = Modifier.height(25.dp))

            FilterSectionTitle("Property Details")

            FilterDropdown(
                label = "Property Type",
                selectedValue = propertyType,
                options = listOf(
                    "Any Type",
                    "Bedsitter",
                    "Single Room",
                    "Studio",
                    "Apartment",
                    "One Bedroom",
                    "Two Bedroom",
                    "House"
                ),
                onValueChange = { propertyType = it }
            )

            Spacer(modifier = Modifier.height(14.dp))

            FilterDropdown(
                label = "Bedrooms",
                selectedValue = bedrooms,
                options = listOf(
                    "Any",
                    "1",
                    "2",
                    "3",
                    "4",
                    "5+"
                ),
                onValueChange = { bedrooms = it }
            )

            Spacer(modifier = Modifier.height(25.dp))

            FilterSectionTitle("Monthly Rent (KSh)")

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                OutlinedTextField(
                    value = minRent,
                    onValueChange = {
                        if (it.all { char -> char.isDigit() }) {
                            minRent = it
                        }
                    },
                    modifier = Modifier.weight(1f),
                    label = { Text("Minimum") },
                    placeholder = { Text("e.g. 3000") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedBorderColor = primaryBlue
                    )
                )

                OutlinedTextField(
                    value = maxRent,
                    onValueChange = {
                        if (it.all { char -> char.isDigit() }) {
                            maxRent = it
                        }
                    },
                    modifier = Modifier.weight(1f),
                    label = { Text("Maximum") },
                    placeholder = { Text("e.g. 15000") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black,
                        focusedBorderColor = primaryBlue
                    )
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            FilterSectionTitle("Availability")

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {
                    Text(
                        text = "Available properties only",
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )

                    Text(
                        text = "Hide properties that are already occupied.",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }

                Switch(
                    checked = availableOnly,
                    onCheckedChange = { availableOnly = it }
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    val min = minRent.toDoubleOrNull()
                    val max = maxRent.toDoubleOrNull()

                    if (min != null && max != null && min > max) {
                        return@Button
                    }

                    onApplyFilters(
                        PropertyFilters(
                            county = county,
                            town = town,
                            propertyType = propertyType,
                            minRent = minRent,
                            maxRent = maxRent,
                            bedrooms = bedrooms,
                            availableOnly = availableOnly
                        )
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    text = "Apply Filters",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = {
                    county = "Any County"
                    town = "Any Town"
                    propertyType = "Any Type"
                    minRent = ""
                    maxRent = ""
                    bedrooms = "Any"
                    availableOnly = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Reset Filters")
            }

            Spacer(modifier = Modifier.height(15.dp))
        }
    }
}

@Composable
fun FilterSectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 17.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF142B4A)
    )

    Spacer(modifier = Modifier.height(12.dp))
}

@Composable
fun FilterDropdown(
    label: String,
    selectedValue: String,
    options: List<String>,
    onValueChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {

        OutlinedTextField(
            value = selectedValue,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = {
                TextButton(
                    onClick = { expanded = true }
                ) {
                    Text("▼")
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedBorderColor = MaterialTheme.colorScheme.primary
            )
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(end = 48.dp)
        ) {
            Spacer(
                modifier = Modifier
                    .fillMaxSize()
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Color.White)
        ) {
            options.forEach { option ->

                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            color = Color.Black
                        )
                    },
                    onClick = {
                        onValueChange(option)
                        expanded = false
                    }
                )
            }
        }
    }
}