package com.example.trabajo.ui.component

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.trabajo.R



data class BotonRegistroPequeData (
    val onIconoIzq: () -> Unit
)

@Composable
fun BotonRegistroPeque(data: BotonRegistroPequeData, modifier: Modifier = Modifier){

        IconButton(
            onClick = data.onIconoIzq,
            modifier = Modifier
                .padding(20.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_perfil),
                contentDescription = stringResource(R.string.registrarse),
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
