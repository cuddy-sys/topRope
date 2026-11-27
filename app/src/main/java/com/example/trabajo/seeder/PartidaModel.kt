package com.example.trabajo.seeder

import androidx.annotation.DrawableRes

//Los datos que necesitamos para una partida
data class PartidaModel(
    val id: Int,
    val campeon: String,
    @DrawableRes val imagen: Int,
    val fecha: String,
    val score: String,
    val notas: String,
    val esVictoria: Boolean
)