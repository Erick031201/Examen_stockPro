package com.example.stockpro.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun EditarStockScreen(
    viewModel: StockViewModel
) {

    val producto = viewModel.productos.first()

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text(
            text = producto.nombre,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = producto.descripcion
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Stock: ${producto.stockActual}"
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row {

            Button(
                onClick = {
                    viewModel.actualizarStock(
                        producto.id,
                        producto.stockActual + 1
                    )
                }
            ) {
                Text("+1")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    viewModel.actualizarStock(
                        producto.id,
                        producto.stockActual - 1
                    )
                },
                enabled = producto.stockActual > 0
            ) {
                Text("-1")
            }
        }
    }
}