package com.example.busquedadeproductos.ui.product.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.busquedadeproductos.domain.model.ProductSort

@Composable
fun ProductTopBar(
    onBackClick: () -> Unit,
    onSortSelected: (ProductSort) -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(36.dp)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "< Atrás",
            color = Color(0xFF3D8BFF),
            fontSize = 16.sp,
            modifier = Modifier.clickable { onBackClick() }
        )

        Text(
            text = "PRODUCTOS",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f)
        )

        Box {
            Text(
                text = "Ordenar",
                color = Color(0xFF3D8BFF),
                fontSize = 16.sp,
                modifier = Modifier.clickable { showMenu = true }
            )

            DropdownMenu(
                expanded = showMenu,
                onDismissRequest = { showMenu = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Predefinido") },
                    onClick = {
                        showMenu = false
                        onSortSelected(ProductSort.DEFAULT)
                    }
                )

                DropdownMenuItem(
                    text = { Text("Menor precio") },
                    onClick = {
                        showMenu = false
                        onSortSelected(ProductSort.LOW_PRICE)
                    }
                )

                DropdownMenuItem(
                    text = { Text("Mayor precio") },
                    onClick = {
                        showMenu = false
                        onSortSelected(ProductSort.HIGH_PRICE)
                    }
                )
            }
        }
    }
}