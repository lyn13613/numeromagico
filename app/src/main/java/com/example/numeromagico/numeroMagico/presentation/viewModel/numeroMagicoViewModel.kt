package com.example.numeromagico.numeroMagico.presentation.viewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class numeroMagicoViewModel : ViewModel() {
        private var numeroSecreto = (1..100).random()
        private val _vidas = MutableStateFlow(5)
        val vidas = _vidas.asStateFlow()
        private val _mensaje = MutableStateFlow("Adivina el número")
        val mensaje = _mensaje.asStateFlow()
        fun ingresarNumero(numeroInput: Int) {
            if (numeroInput == numeroSecreto) {
                _mensaje.value = "¡Ganaste!"
            } else {
                _vidas.value = _vidas.value - 1

                if (_vidas.value <= 0) {
                    _mensaje.value = "Perdiste. Era $numeroSecreto"
                } else {

                    val distancia = if (numeroInput > numeroSecreto) numeroInput - numeroSecreto else numeroSecreto - numeroInput


                    if (distancia <= 5) {
                        _mensaje.value = "Muy cerca"
                    } else if (distancia <= 15) {
                        _mensaje.value = "Cerca"
                    } else if (distancia <= 30) {
                        _mensaje.value = "Lejos"
                    } else {
                        _mensaje.value = "Muy lejos"
                    }
                }
            }
        }

        fun reiniciar() {
            numeroSecreto = (1..100).random()
            _vidas.value = 5
            _mensaje.value = "Adivina el número"
        }
    }
