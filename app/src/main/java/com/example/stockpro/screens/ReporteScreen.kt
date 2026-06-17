package com.example.stockpro.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun ReporteScreen(
    viewModel: StockViewModel
) {

    val total = viewModel.calcularValorTotalInventario()

    val sinStock = viewModel.obtenerProductosSinStock()

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text(
            text = "Capital Invertido Total",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "$$total"
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Productos sin stock: $sinStock"
        )
    }
}