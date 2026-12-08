package com.example.aguaapp.ui
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AguaViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(AguaUIState())
    val uiState: StateFlow<AguaUIState> = _uiState.asStateFlow()


    fun sumarVasos() {
        _uiState.update { it.copy(cantidadVasos = it.cantidadVasos + 1) }
    }

    fun restarVasos() {
        _uiState.update {
            if (it.cantidadVasos > 0) {
                it.copy(cantidadVasos = it.cantidadVasos - 1)
            } else {
                it
            }
        }
    }
}