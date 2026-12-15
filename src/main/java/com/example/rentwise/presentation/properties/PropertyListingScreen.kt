package com.example.rentwise.presentation.properties

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rentwise.domain.model.Property
import com.example.rentwise.ui.components.RentWiseScaffold

private val PrimaryBlue = Color(0xFF2563EB)
private val DarkNavy = Color(0xFF172B4D)
private val BackgroundColor = Color(0xFFF5F7FC)
private val LightBlue = Color(0xFFE8F0FF)
private val MutedText = Color(0xFF7B8798)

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

    val properties = remember {
        listOf(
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
    }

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

        matchesSearch &&
                matchesCategory &&
                matchesMin &&
                matchesMax &&
                matchesBedrooms
    }

    RentWiseScaffold(
        title = "RentWise",
        selectedTab = "Home",
        onTabSelected = { tab ->
            onTabSelected(tab)

            if (tab == "Saved") {
                onSavedPropertiesClick()
            }
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(paddingValues)
        ) {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    horizontal = 18.dp,
                    vertical = 18.dp
                ),
                verticalArrangement = Arrangement.spacedBy(21.dp)
            ) {

                // Welcome heading

                item {

                    Column {

                        Text(
                            text = "Welcome to RentWise 👋",
                            fontSize = 14.sp,
                            color = MutedText
                        )

                        Spacer(modifier = Modifier.height(7.dp))

                        Text(
                            text = "Find Your Perfect Home",
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkNavy
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Discover a place you'll love to call home.",
                            fontSize = 14.sp,
                            color = MutedText
                        )

                        Spacer(modifier = Modifier.height(13.dp))

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = LightBlue
                        ) {

                            Row(
                                modifier = Modifier.padding(
                                    horizontal = 12.dp,
                                    vertical = 9.dp
                                ),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = PrimaryBlue,
                                    modifier = Modifier.size(19.dp)
                                )

                                Spacer(modifier = Modifier.width(6.dp))

                                Text(
                                    text = "Exploring Njoro, Nakuru",
                                    color = DarkNavy,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }

                // Search field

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
                                Text(
                                    "Search homes, locations...",
                                    fontSize = 13.sp
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Search",
                                    tint = PrimaryBlue
                                )
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(15.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PrimaryBlue,
                                unfocusedBorderColor = Color(0xFFE0E5ED),
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedTextColor = DarkNavy,
                                unfocusedTextColor = DarkNavy,
                                cursorColor = PrimaryBlue
                            )
                        )

                        Spacer(modifier = Modifier.width(9.dp))

                        Surface(
                            modifier = Modifier
                                .size(55.dp)
                                .clickable {
                                    showFilters = true
                                },
                            shape = RoundedCornerShape(15.dp),
                            color = PrimaryBlue
                        ) {

                            Box(
                                contentAlignment = Alignment.Center
                            ) {

                                Text(
                                    text = "☷",
                                    color = Color.White,
                                    fontSize = 27.sp
                                )
                            }
                        }
                    }
                }

                // Categories

                item {

                    Column {

                        Text(
                            text = "Explore Categories",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkNavy
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.horizontalScroll(
                                rememberScrollState()
                            ),
                            horizontalArrangement = Arrangement.spacedBy(9.dp)
                        ) {

                            categories.forEach { category ->

                                FilterChip(
                                    selected = selectedCategory == category,
                                    onClick = {
                                        selectedCategory = category
                                    },
                                    label = {
                                        Text(
                                            category,
                                            fontWeight = FontWeight.Medium
                                        )
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = PrimaryBlue,
                                        selectedLabelColor = Color.White,
                                        containerColor = Color.White,
                                        labelColor = DarkNavy
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = selectedCategory == category,
                                        borderColor = Color(0xFFE0E5ED),
                                        selectedBorderColor = PrimaryBlue
                                    )
                                )
                            }
                        }
                    }
                }

                // Featured accommodation

                item {

                    Column {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = "Featured Accommodation",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkNavy
                            )

                            Text(
                                text = "Top pick",
                                color = PrimaryBlue,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Spacer(modifier = Modifier.height(11.dp))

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

                        Column {

                            Text(
                                text = "Available Properties",
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkNavy
                            )

                            Text(
                                text = "Find a space that fits your lifestyle",
                                fontSize = 12.sp,
                                color = MutedText
                            )
                        }

                        Surface(
                            color = LightBlue,
                            shape = RoundedCornerShape(20.dp)
                        ) {

                            Text(
                                text = "${filteredProperties.size} found",
                                modifier = Modifier.padding(
                                    horizontal = 12.dp,
                                    vertical = 7.dp
                                ),
                                color = PrimaryBlue,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Property listings

                if (filteredProperties.isEmpty()) {

                    item {

                        EmptyPropertiesState(
                            onReset = {
                                searchQuery = ""
                                selectedCategory = "All"
                                minRent = ""
                                maxRent = ""
                                selectedBedrooms = "Any"
                            }
                        )
                    }

                } else {

                    items(
                        items = filteredProperties,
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
                    .padding(horizontal = 22.dp)
                    .padding(bottom = 30.dp)
            ) {

                Text(
                    text = "Filter Properties",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkNavy
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Narrow down your search to find the right home.",
                    color = MutedText,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(22.dp))

                Text(
                    text = "Monthly Rent (KSh)",
                    fontWeight = FontWeight.SemiBold,
                    color = DarkNavy
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    OutlinedTextField(
                        value = minRent,
                        onValueChange = {
                            if (it.all(Char::isDigit)) {
                                minRent = it
                            }
                        },
                        modifier = Modifier.weight(1f),
                        label = { Text("Minimum") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            focusedTextColor = DarkNavy,
                            unfocusedTextColor = DarkNavy
                        )
                    )

                    OutlinedTextField(
                        value = maxRent,
                        onValueChange = {
                            if (it.all(Char::isDigit)) {
                                maxRent = it
                            }
                        },
                        modifier = Modifier.weight(1f),
                        label = { Text("Maximum") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PrimaryBlue,
                            focusedTextColor = DarkNavy,
                            unfocusedTextColor = DarkNavy
                        )
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                Text(
                    text = "Number of Bedrooms",
                    fontWeight = FontWeight.SemiBold,
                    color = DarkNavy
                )

                Spacer(modifier = Modifier.height(10.dp))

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
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PrimaryBlue,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))

                Button(
                    onClick = {
                        val minimum = minRent.toDoubleOrNull()
                        val maximum = maxRent.toDoubleOrNull()

                        if (minimum == null ||
                            maximum == null ||
                            minimum <= maximum
                        ) {
                            showFilters = false
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlue
                    )
                ) {

                    Text(
                        text = "Apply Filters",
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(9.dp))

                OutlinedButton(
                    onClick = {
                        minRent = ""
                        maxRent = ""
                        selectedBedrooms = "Any"
                        selectedCategory = "All"
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {

                    Text("Reset Filters")
                }
            }
        }
    }
}


// FEATURED PROPERTY CARD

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
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(155.dp)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF2563EB),
                                Color(0xFF78A7FF)
                            )
                        ),
                        RoundedCornerShape(
                            topStart = 22.dp,
                            topEnd = 22.dp
                        )
                    )
            ) {

                Icon(
                    imageVector = Icons.Default.Apartment,
                    contentDescription = "Featured property",
                    tint = Color.White.copy(alpha = 0.95f),
                    modifier = Modifier
                        .size(85.dp)
                        .align(Alignment.Center)
                )

                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(13.dp),
                    color = Color.White,
                    shape = RoundedCornerShape(7.dp)
                ) {

                    Text(
                        text = "FEATURED",
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        ),
                        color = PrimaryBlue,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(11.dp)
                        .clickable { onSave() },
                    shape = CircleShape,
                    color = Color.White
                ) {

                    Text(
                        text = if (isSaved) "♥" else "♡",
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        ),
                        color = Color(0xFFEF4444),
                        fontSize = 23.sp
                    )
                }
            }

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = property.title,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkNavy
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(17.dp)
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        text = "${property.location}, ${property.town}",
                        color = MutedText,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(13.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column {

                        Text(
                            text = "Monthly rent",
                            fontSize = 11.sp,
                            color = MutedText
                        )

                        Text(
                            text = "KSh ${property.rentAmount.toInt()}",
                            fontSize = 20.sp,
                            color = PrimaryBlue,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Text(
                        text = "View property  →",
                        color = PrimaryBlue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}


// NORMAL PROPERTY CARD

@Composable
fun PropertyCard(
    property: Property,
    isSaved: Boolean = false,
    onSave: () -> Unit = {},
    onViewDetails: () -> Unit = {}
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onViewDetails() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(155.dp)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFFE4EDFF),
                                Color(0xFFC9DBFF)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Apartment,
                    contentDescription = "Property",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(75.dp)
                )

                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    color = Color.White,
                    shape = RoundedCornerShape(8.dp)
                ) {

                    Text(
                        text = property.propertyType,
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        ),
                        color = DarkNavy,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(11.dp)
                        .clickable { onSave() },
                    color = Color.White,
                    shape = CircleShape
                ) {

                    Text(
                        text = if (isSaved) "♥" else "♡",
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        ),
                        color = Color(0xFFEF4444),
                        fontSize = 23.sp
                    )
                }
            }

            Column(
                modifier = Modifier.padding(15.dp)
            ) {

                Text(
                    text = property.title,
                    fontSize = 18.sp,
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
                        modifier = Modifier.size(17.dp)
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    Text(
                        text = "${property.location}, ${property.town}",
                        fontSize = 12.sp,
                        color = MutedText
                    )
                }

                Spacer(modifier = Modifier.height(13.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.Bed,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(5.dp))

                    Text(
                        text = "${property.bedrooms} Bedroom(s)",
                        fontSize = 12.sp,
                        color = DarkNavy
                    )

                    Spacer(modifier = Modifier.width(17.dp))

                    Icon(
                        imageVector = Icons.Default.Bathtub,
                        contentDescription = null,
                        tint = PrimaryBlue,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(5.dp))

                    Text(
                        text = "${property.bathrooms} Bathroom(s)",
                        fontSize = 12.sp,
                        color = DarkNavy
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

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
                            text = "Monthly rent",
                            fontSize = 11.sp,
                            color = MutedText
                        )

                        Text(
                            text = "KSh ${property.rentAmount.toInt()}",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = PrimaryBlue
                        )
                    }

                    Button(
                        onClick = onViewDetails,
                        shape = RoundedCornerShape(11.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PrimaryBlue
                        )
                    ) {

                        Text(
                            text = "View Details",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}


// EMPTY SEARCH RESULTS

@Composable
fun EmptyPropertiesState(
    onReset: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 35.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Surface(
            shape = CircleShape,
            color = LightBlue,
            modifier = Modifier.size(85.dp)
        ) {

            Box(
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Apartment,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(43.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(17.dp))

        Text(
            text = "No properties found",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = DarkNavy
        )

        Spacer(modifier = Modifier.height(7.dp))

        Text(
            text = "Try changing your search or filters.",
            fontSize = 13.sp,
            color = MutedText
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedButton(
            onClick = onReset,
            shape = RoundedCornerShape(12.dp)
        ) {

            Text(
                text = "Clear Search & Filters",
                color = PrimaryBlue
            )
        }
    }
}
