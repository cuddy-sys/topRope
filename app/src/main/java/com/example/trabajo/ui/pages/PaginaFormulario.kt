package com.example.trabajo.ui.pages

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.compose.TrabajoTheme
import com.example.trabajo.R
import com.example.trabajo.ui.component.BarraSuperior
import com.example.trabajo.ui.component.BarraSuperiorData
import com.example.trabajo.ui.component.BotonAtras
import com.example.trabajo.ui.component.BotonRegistro
import com.example.trabajo.ui.component.BotonRegistroData
import com.example.trabajo.ui.component.CampoContrasena
import com.example.trabajo.ui.component.CampoTexto
import com.example.trabajo.ui.component.CampoTextoData
import com.example.trabajo.ui.component.labelTexto
import com.example.trabajo.vm.FormularioVM // <-- Importamos tu VM

@Composable
fun PaginaFormulario(
    modifier: Modifier = Modifier,
    vm: FormularioVM = viewModel()
) {

    val estado by vm.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        BarraSuperior(
            BarraSuperiorData(
                onAyuda = { }
            )
        )
        BotonAtras(onClick = {})


        labelTexto(
            texto = stringResource(R.string.crear_cuenta),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 32.dp, bottom = 16.dp)
        )



        CampoTexto(
            data = CampoTextoData(
                valor = estado.nombre,
                onValorCambiado = { vm.nombreCambio(it) },
                etiqueta = stringResource(R.string.nombre)
            )
        )

        CampoTexto(
            data = CampoTextoData(
                valor = estado.apellido,
                onValorCambiado = { vm.apellidoCambio(it) },
                etiqueta = stringResource(R.string.apellido)
            )
        )
        CampoTexto(
            data = CampoTextoData(
                valor = estado.correo,
                onValorCambiado = { vm.correoCambio(it) },
                etiqueta = stringResource(R.string.correo)
            )
        )
        CampoContrasena(
            valor = estado.contrasena,
            onValorCambiado = { vm.passCambio(it) }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // El botón llama al viewmodel
        BotonRegistro(
            data = BotonRegistroData(
                texto = stringResource(R.string.registrarse),
                onClick = { vm.registrar() }
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Mostramos el mensaje del vm
        if (estado.mensaje.isNotEmpty()) {
            Text(text = estado.mensaje)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PaginaFormularioPreview() {
    TrabajoTheme(){
        PaginaFormulario()
    }
}