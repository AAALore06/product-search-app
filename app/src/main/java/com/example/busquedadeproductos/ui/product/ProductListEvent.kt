package com.example.busquedadeproductos.ui.product

import com.example.busquedadeproductos.domain.model.ProductSort

sealed interface ProductListEvent{
    data class SearchQueryChange(val query: String): ProductListEvent
    data object SearchClicked: ProductListEvent
    data object LoadMore: ProductListEvent
    data class SortChange(val sortType: ProductSort) : ProductListEvent

    data object BackClicked : ProductListEvent

}