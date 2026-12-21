package net.iessochoa.sergiocontreras.cuponazotrainer.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import net.iessochoa.sergiocontreras.cuponazotrainer.model.Partida
import java.time.LocalDateTime
import java.time.ZoneId

/** Datos de prueba fijos hasta que se implemente Room. Más reciente primero. */
object PartidasDummyRepository : PartidasRepository {

    private fun millis(anno: Int, mes: Int, dia: Int, hora: Int, minuto: Int): Long =
        LocalDateTime.of(anno, mes, dia, hora, minuto)
            .atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

    private val PARTIDAS = listOf(
        Partida(8, millis(2026, 12, 20, 21, 5), aciertos = 9, fallos = 1),
        Partida(7, millis(2026, 12, 19, 18, 42), aciertos = 6, fallos = 4),
        Partida(6, millis(2026, 12, 18, 9, 15), aciertos = 10, fallos = 0),
        Partida(5, millis(2026, 12, 15, 22, 30), aciertos = 3, fallos = 7),
        Partida(4, millis(2026, 12, 12, 13, 0), aciertos = 5, fallos = 5),
        Partida(3, millis(2026, 12, 10, 8, 50), aciertos = 7, fallos = 3),
        Partida(2, millis(2026, 12, 7, 20, 20), aciertos = 4, fallos = 6),
        Partida(1, millis(2026, 12, 1, 17, 45), aciertos = 2, fallos = 8),
    )

    override fun getPartidas(): Flow<List<Partida>> = flowOf(PARTIDAS)
}
