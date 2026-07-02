package com.example.busquedadeproductos.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ProductDto(
    @SerializedName("productId")
    val productId: String?,

    @SerializedName("productDisplayName")
    val productDisplayName: String?,

    @SerializedName("smImage")
    val smImage: String?,

    @SerializedName("listPrice")
    val listPrice: Double?,

    @SerializedName("promoPrice")
    val promoPrice: Double?
)