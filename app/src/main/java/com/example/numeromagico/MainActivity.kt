package com.example.numeromagico

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.numeromagico.ui.theme.NumeromagicoTheme
import com.example.numeromagico.numeroMagico.presentation.Screens.NumeroMagicoScreen
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NumeromagicoTheme {

                NumeroMagicoScreen()
            }
        }
    }
}