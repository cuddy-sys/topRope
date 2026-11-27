package com.example.trabajo.ui.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ContenidoData(
    val Campeon: String,
    @DrawableRes val Imagen : Int,
    val fecha: String,
    val score: String,
    val notas: String,
    val onAtras: () -> Unit,
    val onEditar: () -> Unit,
    val onCompartir: ()-> Unit
)

// Funcion para poner el texto en negrita
@Composable
fun labelTexto(texto: String, modifier: Modifier = Modifier) {
    Text(text = texto, modifier = modifier, fontWeight = FontWeight.Bold)
}

//Funcion para poner etiqueta + valor en una fila
@Composable
fun DataTexto(label: String, value: String, modifier: Modifier = Modifier) {
    Row(modifier = modifier) {
        labelTexto(texto = label)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = value, fontSize = 14.sp)
    }
}




