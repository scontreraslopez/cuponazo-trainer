package net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.statscreen

import net.iessochoa.sergiocontreras.cuponazotrainer.model.Partida

/**
 * Estado de la pantalla de estadísticas.
 *
 * @property partidas partidas jugadas, la más reciente primero.
 */
data class StatsScreenUiState(
    val partidas: List<Partida> = emptyList()
)
