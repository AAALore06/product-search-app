package com.example.busquedadeproductos.data.mapper

import com.example.busquedadeproductos.data.remote.dto.ProductDto
import com.example.busquedadeproductos.domain.model.Product

fun ProductDto.toDomain(): Product {
    return Product(
        id = productId.orEmpty(),
        name = productDisplayName.orEmpty(),
        imageUrl = smImage.orEmpty(),
        originalPrice = listPrice ?: 0.0,
        discountPrice = promoPrice ?: listPrice ?: 0.0,
        colors = emptyList()
    )
}