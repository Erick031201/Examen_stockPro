package com.example.stockpro.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.stockpro.model.Producto

class StockViewModel : ViewModel() {

    val productos = mutableStateListOf(
        Producto(
            1,
            "Laptop",
            "Laptop Dell Core i5",
            1200.0,
            5
        ),
        Producto(
            2,
            "Mouse",
            "Mouse Inalámbrico",
            25.0,
            30
        ),
        Producto(
            3,
            "Teclado",
            "Teclado Mecánico",
            40.0,
            10
        ),
        Producto(
            4,
            "Monitor",
            "Monitor 24 pulgadas",
            300.0,
            3
        ),
        Producto(
            5,
            "Impresora",
            "Impresora Multifunción",
            250.0,
            2
        ),
        Producto(
            6,
            "Disco SSD",
            "SSD 1TB",
            100.0,
            8
        )
    )

    fun obtenerProducto(id: Int): Producto? {
        return productos.find { it.id == id }
    }

    fun actualizarStock(id: Int, nuevaCantidad: Int) {
        val producto = obtenerProducto(id)

        producto?.let {
            it.stockActual = nuevaCantidad

            val index = productos.indexOf(it)
            productos[index] = it.copy()
        }
    }

    fun calcularValorTotalInventario(): Double {
        return productos.sumOf {
            it.precio * it.stockActual
        }
    }

    fun obtenerProductosEnRiesgo(): List<Producto> {
        return productos.filter {
            it.stockActual < 5
        }
    }

    fun obtenerProductosSinStock(): Int {
        return productos.count {
            it.stockActual == 0
        }
    }
}