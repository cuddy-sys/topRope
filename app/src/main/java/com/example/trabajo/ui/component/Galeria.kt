package com.example.trabajo.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.trabajo.R

@Composable
fun Galeria(imagen: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(18.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Box(modifier = Modifier
            .size(100.dp)
            .clickable { onClick() }){ //Para que se haga la imagen en grande cuando le clickas

            Image(
                painter = painterResource(imagen),
                contentDescription = stringResource(R.string.fotos),
                modifier = Modifier.fillMaxSize()
            )

            Icon(
                painter = painterResource(R.drawable.agrandar),
                contentDescription = stringResource(R.string.agrandar_imagen),
                modifier = Modifier.align(Alignment.Center),
                tint = Color.White
            )
        }


        Box(modifier = Modifier
            .size(100.dp)
            .clickable { onClick() }){

            Image(
                painter = painterResource(imagen),
                contentDescription = stringResource(R.string.fotos),
                modifier = Modifier.fillMaxSize()
            )

            Icon(
                painter = painterResource(R.drawable.agrandar),
                contentDescription = stringResource(R.string.agrandar_imagen),
                modifier = Modifier.align(Alignment.Center),
                tint = Color.White
            )
        }


        Box(modifier = Modifier
            .size(100.dp)
            .clickable { onClick() }){

            Image(
                painter = painterResource(imagen),
                contentDescription = stringResource(R.string.fotos),
                modifier = Modifier.fillMaxSize()
            )

            Icon(
                painter = painterResource(R.drawable.agrandar),
                contentDescription = stringResource(R.string.agrandar_imagen),
                modifier = Modifier.align(Alignment.Center),
                tint = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GaleriaPreview() {
    MaterialTheme {
        Galeria(
            imagen = R.drawable.yasuo,
            onClick = { }
        )
    }
}