package net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.statscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import net.iessochoa.sergiocontreras.cuponazotrainer.data.PartidasRepository

/**
 * Expone las partidas del repositorio como [StatsScreenUiState]. Al ser un
 * Flow, con Room la tabla se actualiza sola cuando se guarde una partida.
 */
class StatsScreenViewModel(
    repository: PartidasRepository
) : ViewModel() {

    val uiState: StateFlow<StatsScreenUiState> = repository.getPartidas()
        .map { StatsScreenUiState(partidas = it) }
        .stateIn(
            scope = viewModelScope,
            // Deja de recolectar 5 s después de que la UI desaparezca (sobrevive a rotaciones).
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = StatsScreenUiState()
        )

    companion object {
        /** Factory con lambda: la dependencia se inyecta desde la raíz de composición. */
        fun factory(repository: PartidasRepository): ViewModelProvider.Factory =
            viewModelFactory {
                initializer { StatsScreenViewModel(repository) }
            }
    }
}
