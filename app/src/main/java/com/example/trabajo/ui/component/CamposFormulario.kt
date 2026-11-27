package com.example.trabajo.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CamposFormulario(modifier: Modifier = Modifier) {

    //Para guardar en memoria lo que se escribe
    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(modifier = modifier.fillMaxSize().padding(24.dp)) {

        labelTexto(texto = "Crear Cuenta")
        Spacer(modifier = Modifier.height(24.dp))

        // Un textfield que no se ve mucho para cada campo
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = apellido,
            onValueChange = { apellido = it },
            label = { Text("Apellido") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))


        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo Electrónico") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email) //Para mostrar el teclado adaptado para correo
        )
        Spacer(modifier = Modifier.height(12.dp))


        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation() // Para que no se vea la contraseña al ponerla
        )


        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                //validaciones
                val tieneMayuscula = contrasena.any { it.isUpperCase() }
                val tieneMinuscula = contrasena.any { it.isLowerCase() }
                val tieneEspecial = contrasena.any { !it.isLetterOrDigit() }
                val longitudCorrecta = contrasena.length in 8..20

                if (!tieneMayuscula || !tieneMinuscula || !tieneEspecial || !longitudCorrecta) {
                    mensaje = "La contraseña debe tener entre 8 y 20 caracteres, una mayúscula, una minúscula y un carácter especial."
                } else {
                    mensaje = "¡Registro correcto! Bienvenido $nombre $apellido"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrarse")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = mensaje, fontSize = 14.sp)
    }
}