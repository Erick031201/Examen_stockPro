package com.example.stockpro.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.stockpro.screens.CatalogoScreen
import com.example.stockpro.screens.EditarStockScreen
import com.example.stockpro.screens.LoginScreen
import com.example.stockpro.screens.ReporteScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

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
            CatalogoScreen()
        }

        composable("editar/{id}") {
            EditarStockScreen()
        }

        composable("reporte") {
            ReporteScreen()
        }
    }
}