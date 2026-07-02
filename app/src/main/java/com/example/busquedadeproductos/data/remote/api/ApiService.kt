package com.example.busquedadeproductos.data.remote.api

import com.example.busquedadeproductos.data.remote.response.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Url

interface ApiService {
    @GET
    suspend fun getProducts(
        @Url url: String
    ): ProductResponse
}