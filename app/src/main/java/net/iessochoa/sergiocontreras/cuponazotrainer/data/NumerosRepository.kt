package net.iessochoa.sergiocontreras.cuponazotrainer.data

import net.iessochoa.sergiocontreras.cuponazotrainer.model.Pregunta
import net.iessochoa.sergiocontreras.cuponazotrainer.model.Terminacion
import kotlin.random.Random

/**
 * Origen de las terminaciones y de las preguntas del test.
 * Los ViewModels dependen de esta interfaz, no de una implementación concreta,
 * para poder sustituirla (Room, fake en tests...).
 */
interface NumerosRepository {
    val TERMINACIONES: List<Terminacion>

    fun generarPregunta(numOpciones: Int = 4, random: Random = Random.Default): Pregunta
}
