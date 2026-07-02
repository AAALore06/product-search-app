package com.example.busquedadeproductos.data.remote.response

import com.example.busquedadeproductos.data.remote.dto.ProductDto
import com.google.gson.annotations.SerializedName

data class ProductResponse(
    @SerializedName("plpResults")
    val plpResults: PlpResultDto?
)

data class PlpResultDto(
    @SerializedName ("records")
    val records: List<ProductDto>?
)