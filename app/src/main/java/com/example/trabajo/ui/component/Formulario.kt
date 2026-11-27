package com.example.trabajo.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.compose.TrabajoTheme
import com.example.trabajo.R

@Composable
fun Formulario() {

    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        labelTexto(
            texto = stringResource(R.string.crear_cuenta),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 32.dp)
        )


        Spacer(modifier = Modifier.height(24.dp))

        CampoTexto(
            data = CampoTextoData(
                valor = nombre,
                onValorCambiado = { nombre = it },
                etiqueta = stringResource(R.string.nombre)
            )
        )
        CampoTexto(
            data = CampoTextoData(
                valor = apellido,
                onValorCambiado = { apellido = it },
                etiqueta = stringResource(R.string.apellido)
            )
        )

        CampoTexto(

            data = CampoTextoData(
                valor = correo,
                onValorCambiado = { correo = it },
                etiqueta = stringResource(R.string.correo)
            )
        )


        CampoContrasena(valor = contrasena, onValorCambiado = { contrasena = it })

        Spacer(modifier = Modifier.height(24.dp))

        BotonRegistro(
            data = BotonRegistroData(
                texto = stringResource(R.string.registrarse),

                onClick = {
                    val mayus = contrasena.any { it.isUpperCase() }
                    val minus = contrasena.any { it.isLowerCase() }
                    val especial = contrasena.any { !it.isLetterOrDigit() }
                    val longitud = contrasena.length in 8..20


                    mensaje = if (!mayus || !minus || !especial || !longitud) {
                        "La contraseña tiene que tener entre 8 y 20 caracteres, una mayúscula, una minúscula y un carácter especial."
                    } else {
                        "Bienvenido $nombre"
                    }
                }
            )
        )


        Spacer(modifier = Modifier.height(16.dp))

        if (mensaje.isNotEmpty()) {
            Text(text = mensaje)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FormularioPreview() {
    TrabajoTheme {
        Formulario()
    }
}

