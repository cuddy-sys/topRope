package com.example.trabajo.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.compose.TrabajoTheme


data class TarjetaDatosData(
    val fecha: String,
    val score: String,
    val notas: String
)

@Composable
fun TarjetaDatos(data: TarjetaDatosData, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            DataTexto(label = "Fecha:", value = data.fecha) //Aqui llamamos a las funciones que creamos de datatexto y labeltexto
            DataTexto(label = "Score:", value = data.score)

            Spacer(modifier = Modifier.height(16.dp))

            labelTexto(texto = "Notas:")
            Text(
                text = data.notas,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun TarjetaDatosPreview() {
    TrabajoTheme {
        TarjetaDatos(
            data = TarjetaDatosData(
                fecha = "07/11/2026",
                score = "10/2/5",
                notas = "Buena partida en top."
            )
        )
    }
}