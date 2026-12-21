package net.iessochoa.sergiocontreras.cuponazotrainer.ui.screens.playscreen

import net.iessochoa.sergiocontreras.cuponazotrainer.model.Pregunta

/**
 * Estado completo de la pantalla de juego.
 *
 * @property pregunta pregunta actual (terminación correcta y sus 4 opciones).
 * @property elegida número de la terminación pulsada, o null si aún no se ha respondido.
 * @property aciertos respuestas correctas acumuladas.
 * @property respondidas preguntas contestadas (aciertos + fallos).
 */
data class PlayScreenUiState(
    val pregunta: Pregunta,
    val elegida: Int? = null,
    val aciertos: Int = 0,
    val respondidas: Int = 0
) {
    /** La pregunta actual ya tiene respuesta (se revela el mote y aparece "Siguiente"). */
    val respondida: Boolean
        get() = elegida != null

    val fallos: Int
        get() = respondidas - aciertos
}
