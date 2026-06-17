package com.example.stockpro.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun CatalogoScreen(
    viewModel: StockViewModel,
    onReporte: () -> Unit,
    onEditar: () -> Unit
){


    var soloCriticos by remember {
        mutableStateOf(false)
    }

    val productos = if (soloCriticos) {
        viewModel.obtenerProductosEnRiesgo()
    } else {
        viewModel.productos
    }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        Text(
            text = "Catálogo de Inventario",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row {

            Button(
                onClick = {
                    soloCriticos = false
                }
            ) {
                Text("Ver Todo")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    soloCriticos = true
                }
            ) {
                Text("Stock Crítico")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    onReporte()
                }
            ) {
                Text("Ver Reporte")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(productos) { producto ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                                    onEditar()
                        }
                ){

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Text(producto.nombre)

                        Text(
                            text = "Precio: $${producto.precio}"
                        )

                        Text(
                            text = "Stock: ${producto.stockActual}",
                            color = if (producto.stockActual < 5)
                                Color.Red
                            else
                                Color.Black
                        )
                    }
                }
            }
        }
    }
}