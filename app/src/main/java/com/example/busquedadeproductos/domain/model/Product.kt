package com.example.busquedadeproductos.domain.model

data class Product(
    val id: String,
    val name: String,
    val imageUrl: String,
    val originalPrice: Double,
    val discountPrice: Double,
    val colors: List<String>
)