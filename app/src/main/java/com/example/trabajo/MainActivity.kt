package com.example.trabajo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.compose.TrabajoTheme
import com.example.trabajo.ui.pages.MiPrimeraPagina
import com.example.trabajo.ui.pages.PaginaDetalle
import com.example.trabajo.ui.pages.PaginaFormulario


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TrabajoTheme {
                //Al no tener nav he ido probando cada pantalla una por una
                PaginaDetalle(2)
            }
        }
    }
}


