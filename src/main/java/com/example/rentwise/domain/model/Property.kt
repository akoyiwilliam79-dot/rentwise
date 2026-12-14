package com.example.rentwise.domain.model

data class Property(
    val id: String,
    val landlordId: String,
    val title: String,
    val description: String,
    val propertyType: String,
    val county: String,
    val town: String,
    val location: String,
    val rentAmount: Double,
    val bedrooms: Int,
    val bathrooms: Int,
    val imageUrls: List<String> = emptyList(),
    val isAvailable: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)