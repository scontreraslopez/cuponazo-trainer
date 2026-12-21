package net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.playscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import net.iessochoa.sergiocontreras.cuponazotrainer.data.NumerosRepository

/**
 * Lógica del juego: genera preguntas, registra la respuesta y lleva la puntuación.
 * La UI solo observa [uiState] y llama a [onOpcionClick] / [onSiguiente].
 */
class PlayScreenViewModel(
    private val repository: NumerosRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlayScreenUiState(pregunta = repository.generarPregunta()))
    val uiState: StateFlow<PlayScreenUiState> = _uiState.asStateFlow()

    /** El usuario pulsa una opción. Se ignora si la pregunta ya estaba respondida. */
    fun onOpcionClick(numero: Int) {
        _uiState.update { estado ->
            if (estado.respondida) return@update estado
            val acierto = numero == estado.pregunta.correcta.numero
            estado.copy(
                elegida = numero,
                respondidas = estado.respondidas + 1,
                aciertos = estado.aciertos + if (acierto) 1 else 0
            )
        }
    }

    /** Pasa a una pregunta nueva conservando la puntuación. */
    fun onSiguiente() {
        _uiState.update { estado ->
            estado.copy(pregunta = repository.generarPregunta(), elegida = null)
        }
    }

    companion object {
        /**
         * Factory con lambda: la dependencia se inyecta a mano desde quien
         * compone la app, sin Application propia ni cambios en el manifest.
         */
        fun factory(repository: NumerosRepository): ViewModelProvider.Factory =
            viewModelFactory {
                initializer { PlayScreenViewModel(repository) }
            }
    }
}
