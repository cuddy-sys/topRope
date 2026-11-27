package com.example.trabajo.ui.component


import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.compose.TrabajoTheme
import com.example.trabajo.R

data class CampoTextoData(
    val valor: String,
    val onValorCambiado: (String) -> Unit,
    val etiqueta: String
)
@Composable
fun CampoTexto(data: CampoTextoData) {
    OutlinedTextField(
        value = data.valor,
        onValueChange = data.onValorCambiado,
        label = { Text(data.etiqueta) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    )
}
@Composable
fun CampoContrasena(valor: String, onValorCambiado: (String) -> Unit) {
    OutlinedTextField(
        value = valor,
        onValueChange = onValorCambiado,
        label = { Text (text = stringResource(R.string.contrase_a)) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        visualTransformation = PasswordVisualTransformation()
    )
}

@Preview(showBackground = true)
@Composable
fun CampoTextoPreview() {
    TrabajoTheme {
        CampoTexto(
            CampoTextoData(
                valor = "Yasuo",
                onValorCambiado = {},
                etiqueta = "Nombre"
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CampoContrasenaPreview() {
    TrabajoTheme {
        CampoContrasena(
            valor = "1234",
            onValorCambiado = {}
        )
    }
}