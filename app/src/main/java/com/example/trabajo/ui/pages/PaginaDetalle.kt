package com.example.trabajo.ui.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.trabajo.R
import com.example.trabajo.ui.component.*
import com.example.trabajo.vm.DetalleViewModel



@Composable
fun PaginaDetalle(
    idPartida: Int,
    modifier: Modifier = Modifier,
    viewModel: DetalleViewModel = viewModel()
) {
    val estado by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarPartida(idPartida)
    }

    if (estado.noEncontrada) {
        Text("Partida no encontrada")
        return
    }

    val partida = estado.partida!!

    var verFoto by remember { mutableStateOf(false) }


        Column(modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)) {
            BarraSuperior(BarraSuperiorData(onAyuda = { }))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BotonAtras(onClick = { })
                BotonEditar(onClick = { })
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    labelTexto(texto = partida.campeon)
                    Spacer(modifier = Modifier.height(16.dp))
                }

                item {
                    Image(
                        painter = painterResource(partida.imagen),
                        contentDescription = "Campeón",
                        modifier = Modifier.height(150.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }

                item {
                    TarjetaDatos(
                        TarjetaDatosData(
                        fecha = partida.fecha,
                        score = partida.score,
                        notas = partida.notas
                        )
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }

                item {
                    Galeria(imagen = partida.imagen) { verFoto = true }
                    Spacer(modifier = Modifier.height(24.dp))
                }

                item {
                    IconButton(onClick = { }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_share),
                            contentDescription = "Compartir"
                        )
                    }
                }
            }
        }

        // Aquí hacemos que la imagen se ponga en grande
        if (verFoto) {
            Box(modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)) {
                Image(
                    painter = painterResource(partida.imagen),
                    contentDescription = stringResource(R.string.foto_grande),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .align(Alignment.Center)
                )
                IconButton(
                    onClick = { verFoto = false },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 40.dp, end = 16.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_cancel),
                        contentDescription = (stringResource(R.string.cerrar)),
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
    }
