import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable // Import correcto
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults.cardElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.compose.TrabajoTheme
import com.example.trabajo.R

data class TarjetaItemData(
    @DrawableRes val imagen: Int,
    val campeon: String,
    val descripcion: String,
    val onCompartir: () -> Unit,
    val onClick: () -> Unit
)

@Composable
fun TarjetaItem(data: TarjetaItemData, modifier: Modifier = Modifier) {

    Card(
        modifier = Modifier.fillMaxWidth().padding(10.dp).clickable { data.onClick() },
        elevation = cardElevation(defaultElevation = 4.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(data.imagen),
                contentDescription = stringResource(R.string.imagen_campeon),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .padding(5.dp)
                    .size(150.dp)
            )


            Column(modifier = Modifier.padding(16.dp)) {

                Text(text = data.campeon, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = data.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = data.onCompartir,
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_share),
                            contentDescription = stringResource(R.string.compartir),
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
        }
    }
}


@Preview
@Composable
fun TarjetaItemPreview() {
    TrabajoTheme {
        TarjetaItem(
            data = TarjetaItemData(
                imagen = R.drawable.yasuo,
                campeon = "Yasuo",
                descripcion = "Campeon",
                onCompartir = {},
                onClick = {}
            )
        )
    }
}