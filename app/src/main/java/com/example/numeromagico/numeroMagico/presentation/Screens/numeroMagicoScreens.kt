package com.example.numeromagico.numeroMagico.presentation.Screens

import com.example.numeromagico.numeroMagico.presentation.viewModel.numeroMagicoViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun NumeroMagicoScreen(miViewModel: numeroMagicoViewModel = viewModel()) {

    val mensajeActual by miViewModel.mensaje.collectAsState()
    val vidasActuales by miViewModel.vidas.collectAsState()
    var textoEscrito by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD6C1A6)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Vidas: $vidasActuales", fontSize = 25.sp)
        Text(text = mensajeActual, fontSize = 20.sp)

        Spacer(modifier = Modifier.height(15.dp))

        TextField(
            value = textoEscrito,
            onValueChange = { textoEscrito = it },
            label = { Text("Número") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            val numeroEntero = textoEscrito.toIntOrNull()
            if (numeroEntero != null) {
                miViewModel.ingresarNumero(numeroEntero)
                textoEscrito = ""
            }
        }) {
            Text("PROBAR")
        }

        Button(onClick = { miViewModel.reiniciar() }) {
            Text("REINICIAR")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NumeroMagicoPreview() {
    NumeroMagicoScreen()
}