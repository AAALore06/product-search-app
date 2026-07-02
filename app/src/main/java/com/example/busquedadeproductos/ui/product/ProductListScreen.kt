package com.example.busquedadeproductos.ui.product

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.busquedadeproductos.ui.product.components.ProductItem
import com.example.busquedadeproductos.ui.product.components.ProductSearchBar
import com.example.busquedadeproductos.ui.product.components.ProductTopBar

@Composable
fun ProductListRoute(
    viewModel: ProductListViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    ProductListScreen(
        state = state,
        onEvent = viewModel::onEvent
    )
}

@Composable
fun ProductListScreen(
    state: ProductListState,
    onEvent: (ProductListEvent) -> Unit
) {

    Scaffold(
        topBar = {
            ProductTopBar(
                onBackClick = {
                    onEvent(ProductListEvent.BackClicked)
                },
                onSortSelected = {
                    onEvent(ProductListEvent.SortChange(it))
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            ProductSearchBar(
                query = state.searchQuery,
                onQueryChange = {
                    onEvent(ProductListEvent.SearchQueryChange(it))
                },
                onSearchClick = {
                    onEvent(ProductListEvent.SearchClicked)
                }
            )

            when {
                state.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(text = "Cargando Productos")
                    }
                }

                state.errorMessage != null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = state.errorMessage,
                            modifier = Modifier.padding(horizontal = 24.dp)
                        )
                    }
                }

                state.isEmpty -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No se encontraron productos",
                            modifier = Modifier.padding(24.dp)
                        )
                    }
                }

                state.products.isEmpty() && state.searchQuery.isBlank() -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Busca productos para comenzar",
                            modifier = Modifier.padding(horizontal = 24.dp)
                        )
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {

                        itemsIndexed(state.products) { index, product ->

                            ProductItem(product = product)

                            if (index == state.products.lastIndex) {
                                onEvent(ProductListEvent.LoadMore)
                            }
                        }

                        if (state.isLoadingMore) {
                            item {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    CircularProgressIndicator()
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}