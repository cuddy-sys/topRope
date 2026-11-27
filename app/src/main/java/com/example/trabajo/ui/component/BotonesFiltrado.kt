package com.example.trabajo.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.trabajo.R

data class BotonesFiltradoData(
    val onFiltroVictoria: () -> Unit,  // Filtro por victoria
    val onFiltroDerrota: () -> Unit    // Filtro por derrota
)

@Composable
fun BotonesFiltrado(data: BotonesFiltradoData) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        // Botón: Victoria
        AssistChip(
            onClick = data.onFiltroVictoria,
            label = { Text("Victoria") },
            leadingIcon = {
                Icon(
                    painter = painterResource(R.drawable.ic_victoria),
                    contentDescription = null
                )
            },
            colors = AssistChipDefaults.assistChipColors(
                containerColor = Color.Green.copy(alpha = 0.2f)
            )
        )

        // Botón: Derrota
        AssistChip(
            onClick = data.onFiltroDerrota,
            label = { Text("Derrota") },
            leadingIcon = {
                Icon(
                    painter = painterResource(R.drawable.ic_derrota),
                    contentDescription = null
                )
            },
            colors = AssistChipDefaults.assistChipColors(
                containerColor = Color.Red.copy(alpha = 0.2f)
            )
        )
    }
}