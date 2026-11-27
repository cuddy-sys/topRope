package com.example.trabajo.vm

import androidx.lifecycle.ViewModel
import com.example.trabajo.seeder.PartidaModel
import com.example.trabajo.seeder.getPartida
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// 1. El estado de la pantalla de detalle
data class DetalleUiState(
    val partida: PartidaModel? = null,
    val noEncontrada: Boolean = false
)

class DetalleViewModel : ViewModel() {
    // 2. El estado mutable (privado)
    private val _uiState = MutableStateFlow(DetalleUiState())

    // 3. El estado público (solo lectura)
    val uiState: StateFlow<DetalleUiState> = _uiState.asStateFlow()

    // 4. Función que llama al Seeder para cargar la partida
    fun cargarPartida(id: Int) {
        val partida = getPartida(id) // Llama a la función del Seeder
        _uiState.update {
            it.copy(
                partida = partida,
                noEncontrada = partida == null
            )
        }
    }
}