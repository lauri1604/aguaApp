package com.example.aguaapp.ui
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aguaapp.ui.screens.InicioScreen
import com.example.aguaapp.ui.screens.ResumenScreen

private object AguaRoute {
    const val Inicio = "inicio"
    const val Resumen = "resumen"
}
@Composable
fun AguaApp() {
    val aguaController = rememberNavController()
    val aguaViewModel: AguaViewModel = viewModel()
    val uiState by aguaViewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        NavHost(
            navController = aguaController,
            startDestination = AguaRoute.Inicio,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(AguaRoute.Inicio) {
                InicioScreen(
                    cantidadVasos = uiState.cantidadVasos,
                    onSumar = { aguaViewModel.sumarVasos() },
                    onRestar = { aguaViewModel.restarVasos() },
                    onResumen = { aguaController.navigate(AguaRoute.Resumen) }
                )
            }

            composable(AguaRoute.Resumen) {
                ResumenScreen(
                    cantidadVasos = uiState.cantidadVasos,
                    onVolver = { aguaController.popBackStack() }
                )
            }
        }
    }
}
