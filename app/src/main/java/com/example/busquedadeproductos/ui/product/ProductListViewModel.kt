package com.example.busquedadeproductos.ui.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.busquedadeproductos.domain.usecase.SearchProductUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductListViewModel @Inject constructor(
    private val searchProductUseCase: SearchProductUseCase
): ViewModel(){
    private val _state = MutableStateFlow(ProductListState())
    val state: StateFlow<ProductListState> = _state.asStateFlow()

    fun onEvent(event: ProductListEvent){
        when(event){
            is ProductListEvent.SearchQueryChange -> {
                _state.value = _state.value.copy(searchQuery = event.query)
            }

            ProductListEvent.SearchClicked -> {
                searchProducts()
            }

            ProductListEvent.LoadMore ->{
                nextPage()
            }

            is ProductListEvent.SortChange -> {
                _state.value = _state.value.copy(sortType = event.sortType)
                searchProducts()
            }

            ProductListEvent.BackClicked -> {
                _state.value = ProductListState(
                    searchQuery = ""
                )
            }
        }
    }

    private fun searchProducts(){
        val currentQuery = _state.value.searchQuery.trim()

        if (currentQuery.isEmpty()) return

        viewModelScope.launch {
            _state.value = _state.value.copy(
                isLoading = true,
                isLoadingMore = false,
                errorMessage = null,
                isEmpty = false,
                page = 1,
                products = emptyList()
            )
            try {
                val products = searchProductUseCase(
                    query = currentQuery,
                    page = 1,
                    sortType = _state.value.sortType
                )

                _state.value = _state.value.copy(
                    products = products,
                    isLoading = false,
                    isEmpty = products.isEmpty(),
                    page = 1
                )
            } catch (e: Exception){
                _state.value = _state.value.copy(
                    isLoading = false,
                    errorMessage = "No fue posible obtener los productos, intenta nuevamente"
                )
            }
        }
    }

    private fun nextPage(){
        val currentState = _state.value

        if (currentState.isLoading || currentState.isLoadingMore || currentState.products.isEmpty()) return

        val nextPage = currentState.page + 1

        viewModelScope.launch {
            _state.value = currentState.copy(isLoadingMore =  true )

            try {
                val newProducts = searchProductUseCase(
                    query = currentState.searchQuery,
                    page = nextPage,
                    sortType = currentState.sortType
                )

                _state.value = _state.value.copy(
                    products = _state.value.products + newProducts,
                    page = nextPage,
                    isLoadingMore = false
                )
            } catch (e: Exception){
                _state.value = _state.value.copy(
                    isLoadingMore = false,
                    errorMessage = "No fue posible cargar más productos intenta nuevamente"
                )
            }
        }
    }
}