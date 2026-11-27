package com.example.trabajo.vm

import androidx.lifecycle.ViewModel
import com.example.trabajo.seeder.PartidaModel
import com.example.trabajo.seeder.getPartidasFiltradas
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ListaUiState(
    val partidas: List<PartidaModel> = getPartidasFiltradas(""), //Al principio lo puse como emptyList pero sino no me cargaba ninguna tarjeta
    val filtro: String = "",
    val filtroVictoria: Boolean? = null
)

//Esto es siempre igual
class ListaVM : ViewModel() {
    private val _uiState = MutableStateFlow(ListaUiState())
    val uiState: StateFlow<ListaUiState> = _uiState.asStateFlow()


    //Cargamos todas las partidas con los filtros que tengamos
    fun cargarPartidas() {
        _uiState.update {
            it.copy(partidas = aplicarFiltros(it.filtro, it.filtroVictoria))
        }
    }


    //La barra de busqueda si la hubiese implementado
    fun onFiltroChange(nuevoFiltro: String) {
        _uiState.update {
            it.copy(
                filtro = nuevoFiltro,
                partidas = aplicarFiltros(nuevoFiltro, it.filtroVictoria)
            )
        }
    }

    // Filtrar por victoria o derrota
    fun onFiltroVictoriaChange(esVictoria: Boolean?) {
        _uiState.update {
            it.copy(
                filtroVictoria = esVictoria,
                partidas = aplicarFiltros(it.filtro, esVictoria)
            )
        }
    }

    // Funcion que tendriamos si hubiese implementado la barra de búsqueda para poder utilizar los dos filtros
    private fun aplicarFiltros(filtro: String, filtroVictoria: Boolean?): List<PartidaModel> {
        //Aqui se filtra por nombre de campeón
        var lista = getPartidasFiltradas(filtro)

        // Aquí por victoria o derrota usando forEach y filter
        if (filtroVictoria != null) {
            lista = lista.filter { partida -> partida.esVictoria == filtroVictoria }
        }

        return lista
    }



}
