package com.example.stockpro.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.stockpro.screens.CatalogoScreen
import com.example.stockpro.screens.EditarStockScreen
import com.example.stockpro.screens.LoginScreen
import com.example.stockpro.screens.ReporteScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val stockViewModel: StockViewModel = viewModel() // Esto crea UN SOLO ViewModel compartido para toda la aplicación.

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                onIngresar = { nombre ->
                    navController.navigate("catalogo/$nombre")
                }
            )
        }

        composable("catalogo/{nombre}") {
            CatalogoScreen(
                viewModel = stockViewModel,
                onReporte = {
                    navController.navigate("reporte")
                },
                onEditar ={
                    navController.navigate("editar/1")
                }
            )
        }

        composable("editar/{id}") {
            EditarStockScreen(
                viewModel = stockViewModel
            )
        }

        composable("reporte") {
            ReporteScreen(
                viewModel = stockViewModel
            )
        }

    }
}