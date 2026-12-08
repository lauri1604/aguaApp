package com.example.aguaapp.ui.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
fun ResumenScreen(modifier: Modifier = Modifier,
    cantidadVasos: Int, onVolver: () -> Unit
) {
    Column(modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)  {
        Text(stringResource(R.string.resumen))
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "${stringResource(R.string.vasos_consumidos)} $cantidadVasos")
        Spacer(modifier = Modifier.height(16.dp))
        if (cantidadVasos >= 8) {
            Text(stringResource(R.string.objetivo_alcanzado))
        } else {
            Text(stringResource(R.string.te_faltan_vasos))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onVolver
        ) {
            Text(stringResource(R.string.volver))
        }
    }
    }

@Preview(name = "ResumenScreen", showBackground = true)
@Composable
private fun ResumenScreenPreview() {
    AguaAppTheme {
        ResumenScreen(
            cantidadVasos = 0
        ) {}
    }
}
