package com.example.trabajo.ui.pages

import TarjetaItem
import TarjetaItemData
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.compose.TrabajoTheme
import com.example.trabajo.ui.component.BarraSuperior
import com.example.trabajo.ui.component.BarraSuperiorData
import com.example.trabajo.ui.component.BotonPartida
import com.example.trabajo.ui.component.BotonPartidaData
import com.example.trabajo.ui.component.BotonRegistroPeque
import com.example.trabajo.ui.component.BotonRegistroPequeData
import com.example.trabajo.ui.component.BotonesFiltrado
import com.example.trabajo.ui.component.BotonesFiltradoData
import com.example.trabajo.vm.ListaVM

@Composable
fun MiPrimeraPagina(
    modifier: Modifier = Modifier,
    viewModel: ListaVM = viewModel()
) {
    val estado by viewModel.uiState.collectAsState() //Estas lineas siempre iguales

    LaunchedEffect(Unit) {
        viewModel.cargarPartidas()
    }

    Column(modifier = modifier.fillMaxSize()) {

        BarraSuperior(
            BarraSuperiorData(
                onAyuda = { }
            )
        )

        BotonesFiltrado(
            data = BotonesFiltradoData(
                onFiltroVictoria = { viewModel.onFiltroVictoriaChange(true) }, //llamo a la funcion del viewModel para que funcionen los botones de filtro si es victoria o no
                onFiltroDerrota = { viewModel.onFiltroVictoriaChange(false) }
            )
        )

        Spacer(modifier = Modifier.height(10.dp))


        LazyColumn(
            modifier = Modifier.weight(1f), //Esto es para que ocupe el espacio central
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(estado.partidas) { partida ->
                TarjetaItem(

                    data = TarjetaItemData(
                        imagen = partida.imagen,
                        campeon = partida.campeon,
                        descripcion = partida.notas,
                        onCompartir = { },
                        onClick = { }
                    )
                )
            }
        }



        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BotonRegistroPeque(
                data = BotonRegistroPequeData(
                    onIconoIzq = { }
                )
            )

            BotonPartida(
                data = BotonPartidaData(
                    onIconoAbajo = { }
                )
            )
        }
    }
}



@Preview(showBackground = true)
@Composable
fun MiPrimeraPaginaPreview() {
    TrabajoTheme {
        // Para que el Preview funcione, creamos el ViewModel manualmente
        // y llamamos a MiPrimeraPagina pasándoselo.
        MiPrimeraPagina()
    }
}
