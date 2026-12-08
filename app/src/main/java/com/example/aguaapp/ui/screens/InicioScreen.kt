package com.example.aguaapp.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aguaapp.R
import com.example.aguaapp.theme.AguaAppTheme


@Composable
fun InicioScreen(modifier: Modifier = Modifier,
    cantidadVasos: Int, onSumar: () -> Unit, onRestar: () -> Unit,
    onResumen: () -> Unit
) {
    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(R.string.control_de_agua))
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "${stringResource(R.string.vasos_bebidos)} $cantidadVasos")
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onSumar
        ) {
            Text(stringResource(R.string.añadir_vaso))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onRestar
        ) {
            Text(stringResource(R.string.quitar_vaso))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onResumen
        ) {
            Text(stringResource(R.string.ver_resumen))
        }
    }
}

@Preview(name = "InicioScreen", showBackground = true)
@Composable
private fun InocioScreenPreview() {
    AguaAppTheme {
        InicioScreen(
            cantidadVasos = 0, onSumar = {},
            onRestar = {}
        ) {}
    }
}


