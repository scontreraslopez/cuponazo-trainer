package net.iessochoa.sergiocontreras.cuponazotrainer.model

/**
 * Una partida jugada. Pensada para convertirse en entidad de Room
 * (id autogenerado, timestamp en milisegundos desde epoch).
 */
data class Partida(
    val id: Long,
    /** Momento en que empezó la partida (epoch millis). */
    val fechaInicio: Long,
    val aciertos: Int,
    val fallos: Int
) {
    init {
        require(aciertos >= 0 && fallos >= 0) { "Aciertos y fallos no pueden ser negativos" }
    }

    val total: Int
        get() = aciertos + fallos

    /** Porcentaje de aciertos (0..100); 0 si la partida no tiene respuestas. */
    val porcentaje: Int
        get() = if (total == 0) 0 else (aciertos * 100f / total).toInt()
}
