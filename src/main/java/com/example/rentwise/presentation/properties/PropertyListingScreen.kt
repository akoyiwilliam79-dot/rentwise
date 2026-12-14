package com.example.rentwise.presentation.properties

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.Bathtub
import androidx.compose.material.icons.filled.Bed
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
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

private val PrimaryBlue = Color(0xFF2563EB)
private val DarkNavy = Color(0xFF142B4A)
private val LightBlue = Color(0xFFEAF2FF)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropertyListingsScreen(
    onPropertyClick: (Property) -> Unit = {},
    onSavedPropertiesClick: () -> Unit = {},
    onTabSelected: (String) -> Unit = {}

) {

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    var showFilters by remember { mutableStateOf(false) }

    var minRent by remember { mutableStateOf("") }
    var maxRent by remember { mutableStateOf("") }
    var selectedBedrooms by remember { mutableStateOf("Any") }

    val savedIds = remember {
        mutableStateListOf<String>()
    }

    val categories = listOf(
        "All",
        "Bedsitter",
        "Single Room",
        "Studio",
        "Apartment",
        "House"
    )

    val properties = listOf(

        Property(
            id = "1",
            landlordId = "L001",
            title = "Modern Bedsitter",
            description = "A comfortable bedsitter with water and electricity.",
            propertyType = "Bedsitter",
            county = "Nakuru",
            town = "Njoro",
            location = "Near Egerton University",
            rentAmount = 5000.0,
            bedrooms = 1,
            bathrooms = 1
        ),

        Property(
            id = "2",
            landlordId = "L002",
            title = "Spacious One Bedroom",
            description = "Secure apartment with ample parking and reliable water.",
            propertyType = "Apartment",
            county = "Nakuru",
            town = "Njoro",
            location = "Njoro Town",
            rentAmount = 8500.0,
            bedrooms = 1,
            bathrooms = 1
        ),

        Property(
            id = "3",
            landlordId = "L003",
            title = "Two Bedroom House",
            description = "Ideal for a small family in a quiet neighbourhood.",
            propertyType = "House",
            county = "Nakuru",
            town = "Nakuru",
            location = "Nakuru CBD",
            rentAmount = 15000.0,
            bedrooms = 2,
            bathrooms = 1
        )
    )

    val filteredProperties = properties.filter { property ->

        val matchesSearch =
            property.title.contains(searchQuery, ignoreCase = true) ||
                    property.town.contains(searchQuery, ignoreCase = true) ||
                    property.location.contains(searchQuery, ignoreCase = true) ||
                    property.propertyType.contains(searchQuery, ignoreCase = true)

        val matchesCategory =
            selectedCategory == "All" ||
                    property.propertyType.equals(selectedCategory, ignoreCase = true)

        val minimum = minRent.toDoubleOrNull()
        val maximum = maxRent.toDoubleOrNull()

        val matchesMin = minimum == null || property.rentAmount >= minimum
        val matchesMax = maximum == null || property.rentAmount <= maximum

        val matchesBedrooms =
            selectedBedrooms == "Any" ||
                    if (selectedBedrooms == "3+") {
                        property.bedrooms >= 3
                    } else {
                        property.bedrooms == selectedBedrooms.toIntOrNull()
                    }

        matchesSearch && matchesCategory &&
                matchesMin && matchesMax && matchesBedrooms
    }

    RentWiseScaffold(
        title = "RentWise",
        selectedTab = "Home",
        onTabSelected = { tab ->

            // Notify MainActivity about the selected tab
            onTabSelected(tab)

            // Preserve the existing Saved callback
            if (tab == "Saved") {
                onSavedPropertiesClick()
            }
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
        ) {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 18.dp,
                    end = 18.dp,
                    top = 18.dp,
                    bottom = 25.dp
                ),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                item {

                    Text(
                        text = "Find Your Perfect Home",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavy
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "Discover a place you'll love to call home.",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }

                // Search and filter

                item {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier.weight(1f),
                            placeholder = {
                                Text("Search location or property...")
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Search",
                                    tint = PrimaryBlue
                                )
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PrimaryBlue,
                                unfocusedBorderColor = Color.LightGray,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedTextColor = Color.Black,
                                unfocusedTextColor = Color.Black,
                                cursorColor = PrimaryBlue
                            )
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Surface(
                            modifier = Modifier
                                .size(52.dp)
                                .clickable { showFilters = true },
                            shape = RoundedCornerShape(13.dp),
                            color = PrimaryBlue
                        ) {
                            Box(
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "☷",
                                    fontSize = 25.sp,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                // Categories

                item {

                    Text(
                        text = "Property Categories",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavy
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.horizontalScroll(
                            rememberScrollState()
                        ),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        categories.forEach { category ->

                            FilterChip(
                                selected = selectedCategory == category,
                                onClick = {
                                    selectedCategory = category
                                },
                                label = {
                                    Text(category)
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PrimaryBlue,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }

                // Featured property

                item {

                    Text(
                        text = "Featured Accommodation",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkNavy
                    )

                    if (properties.isNotEmpty()) {

                        FeaturedPropertyCard(
                            property = properties.first(),
                            isSaved = savedIds.contains(properties.first().id),
                            onSave = {
                                val id = properties.first().id

                                if (savedIds.contains(id)) {
                                    savedIds.remove(id)
                                } else {
                                    savedIds.add(id)
                                }
                            },
                            onClick = {
                                onPropertyClick(properties.first())
                            }
                        )
                    }
                }

                // Available properties heading

                item {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = "Available Properties",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkNavy
                        )

                        Text(
                            text = "${filteredProperties.size} found",
                            fontSize = 13.sp,
                            color = PrimaryBlue,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Property cards

                if (filteredProperties.isEmpty()) {

                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 35.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No properties found.",
                                color = Color.Gray
                            )
                        }
                    }

                } else {

                    items(
                        filteredProperties,
                        key = { it.id }
                    ) { property ->

                        PropertyCard(
                            property = property,
                            isSaved = savedIds.contains(property.id),
                            onSave = {
                                if (savedIds.contains(property.id)) {
                                    savedIds.remove(property.id)
                                } else {
                                    savedIds.add(property.id)
                                }
                            },
                            onViewDetails = {
                                onPropertyClick(property)
                            }
                        )
                    }
                }
            }
        }
    }

    // Filter bottom sheet

    if (showFilters) {

        ModalBottomSheet(
            onDismissRequest = {
                showFilters = false
            },
            sheetState = rememberModalBottomSheetState(
                skipPartiallyExpanded = true
            ),
            containerColor = Color.White
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 30.dp)
            ) {

                Text(
                    text = "Filter Properties",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkNavy
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "Monthly Rent (KSh)",
                    fontWeight = FontWeight.SemiBold,
                    color = DarkNavy
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    OutlinedTextField(
                        value = minRent,
                        onValueChange = {
                            if (it.all(Char::isDigit)) minRent = it
                        },
                        modifier = Modifier.weight(1f),
                        label = { Text("Minimum") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black
                        )
                    )

                    OutlinedTextField(
                        value = maxRent,
                        onValueChange = {
                            if (it.all(Char::isDigit)) maxRent = it
                        },
                        modifier = Modifier.weight(1f),
                        label = { Text("Maximum") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black
                        )
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "Bedrooms",
                    fontWeight = FontWeight.SemiBold,
                    color = DarkNavy
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    listOf("Any", "1", "2", "3+").forEach { bedroom ->

                        FilterChip(
                            selected = selectedBedrooms == bedroom,
                            onClick = {
                                selectedBedrooms = bedroom
                            },
                            label = {
                                Text(bedroom)
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                Button(
                    onClick = {
                        val minimum = minRent.toDoubleOrNull()
                        val maximum = maxRent.toDoubleOrNull()

                        if (minimum == null || maximum == null || minimum <= maximum) {
                            showFilters = false
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text("Apply Filters")
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = {
                        minRent = ""
                        maxRent = ""
                        selectedBedrooms = "Any"
                        selectedCategory = "All"
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Reset Filters")
                }
            }
        }
    }
}

@Composable
fun FeaturedPropertyCard(
    property: Property,
    isSaved: Boolean,
    onSave: () -> Unit,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = LightBlue
        )
    ) {

        Column(
            modifier = Modifier.padding(15.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "RECOMMENDED",
                    color = PrimaryBlue,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = if (isSaved) "♥" else "♡",
                    modifier = Modifier.clickable { onSave() },
                    color = Color.Red,
                    fontSize = 25.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Icon(
                imageVector = Icons.Default.Apartment,
                contentDescription = "Featured property",
                tint = PrimaryBlue,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .size(65.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = property.title,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = DarkNavy
            )

            Text(
                text = "${property.location}, ${property.town}",
                color = Color.DarkGray,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "KSh ${property.rentAmount.toInt()} / month",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBlue
            )
        }
    }
}

@Composable
fun PropertyCard(
    property: Property,
    isSaved: Boolean = false,
    onSave: () -> Unit = {},
    onViewDetails: () -> Unit = {}
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(15.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp)
                    .background(
                        LightBlue,
                        RoundedCornerShape(15.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Apartment,
                    contentDescription = "Property",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(65.dp)
                )

                Text(
                    text = if (isSaved) "♥" else "♡",
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .clickable { onSave() },
                    fontSize = 26.sp,
                    color = Color.Red
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = property.title,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = DarkNavy
            )

            Spacer(modifier = Modifier.height(7.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(18.dp)
                )

                Spacer(modifier = Modifier.width(4.dp))

                Text(
                    text = "${property.location}, ${property.town}",
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.Bed,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(19.dp)
                )

                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = "${property.bedrooms} Bedroom(s)",
                    fontSize = 13.sp,
                    color = DarkNavy
                )

                Spacer(modifier = Modifier.width(18.dp))

                Icon(
                    imageVector = Icons.Default.Bathtub,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(19.dp)
                )

                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = "${property.bathrooms} Bathroom(s)",
                    fontSize = 13.sp,
                    color = DarkNavy
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            HorizontalDivider(
                color = Color(0xFFEDF0F5)
            )

            Spacer(modifier = Modifier.height(13.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {

                    Text(
                        text = "Monthly Rent",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )

                    Text(
                        text = "KSh ${property.rentAmount.toInt()}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryBlue
                    )
                }

                Button(
                    onClick = onViewDetails,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlue
                    )
                ) {
                    Text("View Details")
                }
            }
        }
    }
}
