package com.example.busquedadeproductos.ui.product

import com.example.busquedadeproductos.domain.model.Product
import com.example.busquedadeproductos.domain.model.ProductSort

data class ProductListState(
    val searchQuery: String = "",
    val products: List<Product> = emptyList(),
    val page: Int = 1,
    val sortType: ProductSort = ProductSort.DEFAULT,
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val errorMessage: String? = null,
    val isEmpty: Boolean = false
)