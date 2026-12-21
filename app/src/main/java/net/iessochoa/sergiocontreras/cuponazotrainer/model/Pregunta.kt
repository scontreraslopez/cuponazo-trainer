package net.iessochoa.sergiocontreras.cuponazotrainer.model

/**
 * Una pregunta del test: ¿cómo se llama [correcta]?
 * [opciones] incluye la correcta y los distractores, ya mezclados.
 */
data class Pregunta(
    val correcta: Terminacion,
    val opciones: List<Terminacion>
) {
    init {
        require(correcta in opciones) { "La opción correcta debe estar entre las opciones" }
    }
}
