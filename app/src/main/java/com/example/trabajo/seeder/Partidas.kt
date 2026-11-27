package com.example.trabajo.seeder

import com.example.trabajo.R

//un seeder con los datos que queremos que aparezcan
var Partidas = listOf(
    PartidaModel(
        id = 1,
        campeon = "Yasuo",
        imagen = R.drawable.yasuo,
        fecha = "07/11/2026",
        score = "10/2/5",
        notas = "Esta vez no fedeé con yasuo",
        esVictoria = true
    ),
    PartidaModel(
        id = 2,
        campeon = "Ahri",
        imagen = R.drawable.ahri,
        fecha = "06/11/2026",
        score = "15/3/8",
        notas = "Reventé la midlane",
        esVictoria = true
    ),
    PartidaModel(
        id = 3,
        campeon = "Garen",
        imagen = R.drawable.garen,
        fecha = "05/11/2026",
        score = "2/8/1",
        notas = "Hice entre menos y nada en esta partida",
        esVictoria = false
    )
)

// Obtener una partida por ID
fun getPartida(id: Int): PartidaModel? {
    return Partidas.find { it.id == id }
}

//Puse el filtro de búsqueda, no me acordé de ello y no hice el buscador....
fun getPartidasFiltradas(filtro: String): List<PartidaModel> {
    return Partidas.filter { it.campeon.contains(filtro, ignoreCase = true) }
}

// Hice la función para añadir una partida pero me faltó meterle la función al botón de guardado asi que lo dejé asi
fun postPartida(partida: PartidaModel) {
    val nuevoId = if (partida.id == 0) Partidas.size + 1 else partida.id
    Partidas = Partidas + partida.copy(id = nuevoId)
}