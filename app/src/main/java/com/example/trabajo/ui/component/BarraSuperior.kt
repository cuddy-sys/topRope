package com.example.trabajo.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.TrabajoTheme
import com.example.trabajo.R

data class BarraSuperiorData(
    val onAyuda: () -> Unit
)

@Composable
fun BarraSuperior(data: BarraSuperiorData, modifier: Modifier = Modifier) {

    var menuExpandido by remember { mutableStateOf(false) }

    Row(
        modifier = modifier.fillMaxWidth().background(MaterialTheme.colorScheme.primary)
            .padding(top = 30.dp, start = 16.dp, end = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.lolmaster),
            modifier = Modifier.padding(vertical = 16.dp),
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
        )

        Box {
            Text(
                text = stringResource(R.string.men),
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .clickable { menuExpandido = true },
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            DropdownMenu(
                expanded = menuExpandido,
                onDismissRequest = { menuExpandido = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Ayuda") },
                    onClick = {
                        menuExpandido = false
                        data.onAyuda()
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BarraSuperiorPreview() {
    TrabajoTheme {
        BarraSuperior(
            data = BarraSuperiorData(onAyuda = {})
        )
    }
}