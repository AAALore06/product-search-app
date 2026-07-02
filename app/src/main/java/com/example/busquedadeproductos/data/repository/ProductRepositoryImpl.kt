package com.example.busquedadeproductos.data.repository

import com.example.busquedadeproductos.data.mapper.toDomain
import com.example.busquedadeproductos.data.remote.api.ApiService
import com.example.busquedadeproductos.domain.model.Product
import com.example.busquedadeproductos.domain.model.ProductSort
import com.example.busquedadeproductos.domain.repository.ProductRepository
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ApiService
): ProductRepository {
    override suspend fun searchProduct(
        query: String,
        page: Int,
        sortType: ProductSort
    ): List<Product> {
        val url = buildUrl(query,page,sortType)
        return api.getProducts(url) .plpResults
            ?.records
            .orEmpty()
            .map { it.toDomain() }
    }

    private fun buildUrl(
        query: String,
        page: Int,
        sortType: ProductSort
    ): String{
        val baseUrl = "https://shoppapp.liverpool.com.mx/appclienteservices/services/v3/plp"
        val url = "$baseUrl?search-string=$query&page-number=$page"

        // Se respeta el formato de ordenamiento indicado en el ejercicio.
        return when (sortType){
            ProductSort.DEFAULT -> url
            ProductSort.LOW_PRICE -> "$url&minSortPrice|0"
            ProductSort.HIGH_PRICE -> "$url&minSortPrice|1"
        }
    }
}