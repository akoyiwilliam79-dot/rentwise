package com.example.rentwise.presentation.properties

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bathtub
import androidx.compose.material.icons.filled.Bed
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.rentwise.domain.model.Property
import com.example.rentwise.ui.components.RentWiseScaffold

@Composable
fun PropertyDetailsScreen(
    property: Property,
    onBackClick: () -> Unit,
    onContactLandlord: () -> Unit,
    onRequestViewing: () -> Unit
) {

    val colors = MaterialTheme.colorScheme

    RentWiseScaffold(
        title = "Property Details",
        selectedTab = "Home"
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.background)
                .padding(paddingValues)
                .padding(horizontal = 18.dp)
        ) {

            Spacer(modifier = Modifier.height(12.dp))

            TextButton(onClick = onBackClick) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Back"
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text("Back to properties")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(
                        colors.surfaceVariant,
                        RoundedCornerShape(18.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Apartment,
                    contentDescription = "Property image",
                    tint = colors.primary,
                    modifier = Modifier.size(85.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = property.title,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = colors.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {

                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = "Location",
                    tint = colors.primary
                )

                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = "${property.location}, ${property.town}, ${property.county}",
                    color = colors.onSurfaceVariant,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "KSh ${property.rentAmount.toInt()} / month",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = colors.primary
            )

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Property Information",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colors.onBackground
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                PropertyInfoCard(
                    icon = {
                        Icon(
                            Icons.Default.Bed,
                            contentDescription = null,
                            tint = colors.primary
                        )
                    },
                    label = "Bedrooms",
                    value = property.bedrooms.toString(),
                    modifier = Modifier.weight(1f)
                )

                PropertyInfoCard(
                    icon = {
                        Icon(
                            Icons.Default.Bathtub,
                            contentDescription = null,
                            tint = colors.primary
                        )
                    },
                    label = "Bathrooms",
                    value = property.bathrooms.toString(),
                    modifier = Modifier.weight(1f)
                )

                PropertyInfoCard(
                    icon = {
                        Icon(
                            Icons.Default.Apartment,
                            contentDescription = null,
                            tint = colors.primary
                        )
                    },
                    label = "Type",
                    value = property.propertyType,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Description",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = colors.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = property.description,
                fontSize = 14.sp,
                color = colors.onSurfaceVariant,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = onContactLandlord,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Contact Landlord")
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(
                onClick = onRequestViewing,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("Request Viewing")
            }

            Spacer(modifier = Modifier.height(15.dp))
        }
    }
}

@Composable
private fun PropertyInfoCard(
    icon: @Composable () -> Unit,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            icon()

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 14.sp
            )

            Text(
                text = label,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp
            )
        }
    }
}
