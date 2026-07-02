package com.example.busquedadeproductos.domain.usecase

import com.example.busquedadeproductos.domain.model.Product
import com.example.busquedadeproductos.domain.model.ProductSort
import com.example.busquedadeproductos.domain.repository.ProductRepository

class SearchProductUseCase(
    private val repository: ProductRepository
){
    suspend operator fun invoke(
        query: String,
        page: Int,
        sortType: ProductSort
    ): List<Product>{
        return repository.searchProduct(
            query = query,
            page = page,
            sortType = sortType
        )
    }
}