package com.example.rentwise.presentation.properties

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.Bed
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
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
fun SavedPropertiesScreen(
    onPropertyClick: (Property) -> Unit = {},
    onRemoveSaved: (Property) -> Unit = {},
    onTabSelected: (String) -> Unit = {}
) {
    val savedProperties = remember {
        mutableStateListOf(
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

    RentWiseScaffold(
        title = "Saved Properties",
        selectedTab = "Saved",
        onTabSelected = {}
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .padding(horizontal = 18.dp)
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Your Favourite Homes",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF142B4A)
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "Keep track of properties you are interested in.",
                fontSize = 14.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Saved Properties",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF142B4A)
                )

                Surface(
                    color = Color(0xFFEAF2FF),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = "${savedProperties.size} Saved",
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 6.dp
                        ),
                        color = Color(0xFF2563EB),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            if (savedProperties.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = null,
                            tint = Color.LightGray,
                            modifier = Modifier.size(65.dp)
                        )

                        Spacer(modifier = Modifier.height(15.dp))

                        Text(
                            text = "No Saved Properties Yet",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF142B4A)
                        )

                        Spacer(modifier = Modifier.height(7.dp))

                        Text(
                            text = "Properties you save will appear here.",
                            color = Color.Gray,
                            fontSize = 13.sp
                        )
                    }
                }

            } else {

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(15.dp),
                    contentPadding = PaddingValues(bottom = 20.dp)
                ) {

                    items(
                        items = savedProperties,
                        key = { it.id }
                    ) { property ->

                        SavedPropertyCard(
                            property = property,
                            onViewDetails = {
                                onPropertyClick(property)
                            },
                            onRemove = {
                                savedProperties.remove(property)
                                onRemoveSaved(property)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SavedPropertyCard(
    property: Property,
    onViewDetails: () -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(14.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(125.dp)
                        .background(
                            Color(0xFFEAF2FF),
                            RoundedCornerShape(13.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Apartment,
                        contentDescription = "Property",
                        tint = Color(0xFF2563EB),
                        modifier = Modifier.size(55.dp)
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                IconButton(
                    onClick = onRemove
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Remove from saved properties",
                        tint = Color(0xFFE53935)
                    )
                }
            }

            Spacer(modifier = Modifier.height(13.dp))

            Text(
                text = property.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF142B4A)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = Color(0xFF2563EB),
                    modifier = Modifier.size(17.dp)
                )

                Spacer(modifier = Modifier.width(4.dp))

                Text(
                    text = "${property.location}, ${property.town}",
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Bed,
                    contentDescription = null,
                    tint = Color(0xFF2563EB),
                    modifier = Modifier.size(18.dp)
                )

                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = "${property.bedrooms} Bedroom(s)",
                    color = Color.DarkGray,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.width(15.dp))

                Text(
                    text = property.propertyType,
                    color = Color.DarkGray,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(13.dp))

            HorizontalDivider(color = Color(0xFFEEEEEE))

            Spacer(modifier = Modifier.height(12.dp))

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
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2563EB)
                    )
                }

                Button(
                    onClick = onViewDetails,
                    shape = RoundedCornerShape(11.dp)
                ) {
                    Text("View Details")
                }
            }
        }
    }
}