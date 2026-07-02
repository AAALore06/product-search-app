package com.example.busquedadeproductos.domain.repository

import com.example.busquedadeproductos.domain.model.Product
import com.example.busquedadeproductos.domain.model.ProductSort

interface ProductRepository{
    suspend fun searchProduct(
        query: String,
        page: Int,
        sortType: ProductSort
    ): List<Product>
}