package net.iessochoa.sergiocontreras.cuponazotrainer.data

import kotlinx.coroutines.flow.Flow
import net.iessochoa.sergiocontreras.cuponazotrainer.model.Partida

/**
 * Origen de las partidas. Hoy lo implementa [PartidasDummyRepository];
 * cuando llegue Room bastará con otra implementación: el DAO ya devuelve
 * Flow<List<Partida>>, que se emite de nuevo cada vez que cambia la tabla.
 */
interface PartidasRepository {
    fun getPartidas(): Flow<List<Partida>>
}
