package com.example.trabajo.vm

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FormularioUiState(
    val nombre: String = "",
    val apellido: String = "",
    val correo: String = "",
    val contrasena: String = "",
    val mensaje: String = ""
)

class FormularioVM : ViewModel() {
    private val _uiState = MutableStateFlow(FormularioUiState())
    val uiState: StateFlow<FormularioUiState> = _uiState.asStateFlow()

    fun nombreCambio(nombre: String) {
        _uiState.update { it.copy(nombre = nombre) }
    }

    fun apellidoCambio(apellido: String) {
        _uiState.update { it.copy(apellido = apellido) }
    }

    fun correoCambio(correo: String) {
        _uiState.update { it.copy(correo = correo) }
    }

    fun passCambio(contrasena: String) {
        _uiState.update { it.copy(contrasena = contrasena) }
    }


    //Validaciones de registro, las que son mas comunes
    fun registrar() {
        val estado = _uiState.value
        val mayus = estado.contrasena.any { it.isUpperCase() }
        val minus = estado.contrasena.any { it.isLowerCase() }
        val especial = estado.contrasena.any { !it.isLetterOrDigit() }
        val longitud = estado.contrasena.length in 8..20

        val mensaje = if (!mayus || !minus || !especial || !longitud) {
            "La contraseña tiene que tener entre 8 y 20 caracteres, una mayúscula, una minúscula y un carácter especial."
        } else {
            "Bienvenido ${estado.nombre}"
        }
        _uiState.update { it.copy(mensaje = mensaje) }
    }
}