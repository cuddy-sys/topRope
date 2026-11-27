package com.example.trabajo.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.compose.TrabajoTheme

data class BotonRegistroData(
    val texto: String,
    val onClick: () -> Unit
)

@Composable
fun BotonRegistro(data: BotonRegistroData) {
    Button(
        onClick = data.onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = data.texto)
    }
}


@Preview(showBackground = true)
@Composable
fun BotonRegistroPreview() {
    TrabajoTheme() {
        BotonRegistro(
            data = BotonRegistroData(
            texto = "Registrarse",
            onClick = {}
            )
        )
    }
}